package com.example.profildeveloppeur.ui.profil

import androidx.lifecycle.ViewModel
import com.example.profildeveloppeur.data.profilFabien
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Gère l'état principal de l'écran de profil.
 *
 * - _uiState (privé, modifiable) : seul le ViewModel peut changer l'état.
 * - uiState (public, lecture seule) : l'interface l'observe.
 *
 * Chaque action de l'utilisateur appelle une fonction ci-dessous, qui publie
 * un nouvel état. Le ViewModel ne connaît aucun composable : il ne manipule
 * que des données.
 */
class ProfilViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfilUiState(profil = profilFabien))
    val uiState: StateFlow<ProfilUiState> = _uiState.asStateFlow()

    fun onRechercheChange(texte: String) {
        _uiState.update { etat ->
            etat.copy(recherche = texte).avecProjetsAJour()
        }
    }

    fun onFiltreFavorisClick() {
        _uiState.update { etat ->
            etat.copy(favorisUniquement = !etat.favorisUniquement).avecProjetsAJour()
        }
    }

    /** Ajoute le projet aux favoris, ou le retire s'il y est déjà. */
    fun onFavoriClick(idProjet: Int) {
        _uiState.update { etat ->
            val favoris = if (idProjet in etat.idsFavoris) {
                etat.idsFavoris - idProjet
            } else {
                etat.idsFavoris + idProjet
            }
            etat.copy(idsFavoris = favoris).avecProjetsAJour()
        }
    }

    /**
     * Recalcule la liste affichée à partir de la recherche, du filtre et des
     * favoris. Appelée après chaque changement pour que tout reste cohérent :
     * retirer un favori avec le filtre actif le fait disparaître de la liste.
     */
    private fun ProfilUiState.avecProjetsAJour(): ProfilUiState =
        copy(
            projetsAffiches = filtrerProjets(
                projets = profil.projets,
                recherche = recherche,
                favorisUniquement = favorisUniquement,
                idsFavoris = idsFavoris
            )
        )
}
