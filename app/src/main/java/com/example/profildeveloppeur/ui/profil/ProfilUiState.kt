package com.example.profildeveloppeur.ui.profil

import com.example.profildeveloppeur.data.Profil
import com.example.profildeveloppeur.data.Projet
import java.text.Normalizer

/**
 * État principal de l'écran, regroupé dans un seul objet.
 *
 * La classe est immuable (que des val) : pour changer l'état, le ViewModel
 * crée une copie avec copy(). Compose voit alors un nouvel objet et
 * met l'interface à jour.
 */
data class ProfilUiState(
    val profil: Profil,
    /** Texte tapé dans le champ de recherche. */
    val recherche: String = "",
    /** true quand le filtre « Favoris uniquement » est activé. */
    val favorisUniquement: Boolean = false,
    /** Identifiants des projets marqués comme favoris. */
    val idsFavoris: Set<Int> = emptySet(),
    /** Projets réellement affichés après recherche + filtre. */
    val projetsAffiches: List<Projet> = profil.projets
)

/**
 * Calcule la liste des projets à afficher.
 *
 * Fonction pure : même entrée = même sortie, sans dépendre de Compose ni du
 * ViewModel. Elle est utilisée par le ViewModel et par les previews.
 */
fun filtrerProjets(
    projets: List<Projet>,
    recherche: String,
    favorisUniquement: Boolean,
    idsFavoris: Set<Int>
): List<Projet> {
    val motCle = recherche.normaliser()
    return projets.filter { projet ->
        val correspondALaRecherche = motCle.isEmpty() || projet.texteRecherchable().contains(motCle)
        val passeLeFiltre = !favorisUniquement || projet.id in idsFavoris
        correspondALaRecherche && passeLeFiltre
    }
}

/** Tout le texte sur lequel porte la recherche : titre, contexte, description, technos. */
private fun Projet.texteRecherchable(): String =
    listOf(titre, contexte, description, technologies.joinToString(" "))
        .joinToString(" ")
        .normaliser()

/** Minuscules et sans accents : « fév » trouve « Fév. », « experience » trouve « expérience ». */
private fun String.normaliser(): String =
    Normalizer.normalize(trim(), Normalizer.Form.NFD)
        .replace(Regex("\\p{Mn}+"), "")
        .lowercase()
