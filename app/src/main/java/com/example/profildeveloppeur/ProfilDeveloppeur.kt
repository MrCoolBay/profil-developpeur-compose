package com.example.profildeveloppeur

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.data.Profil
import com.example.profildeveloppeur.data.Projet
import com.example.profildeveloppeur.data.profilCamille
import com.example.profildeveloppeur.data.profilFabien
import com.example.profildeveloppeur.ui.components.BarreRecherche
import com.example.profildeveloppeur.ui.components.CarteContact
import com.example.profildeveloppeur.ui.components.EnTeteProfil
import com.example.profildeveloppeur.ui.components.FiltreEtCompteur
import com.example.profildeveloppeur.ui.components.ListeCompetences
import com.example.profildeveloppeur.ui.components.MessageAucunProjet
import com.example.profildeveloppeur.ui.components.ProjectCard
import com.example.profildeveloppeur.ui.components.TitreSection
import com.example.profildeveloppeur.ui.profil.filtrerProjets
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

private val margeHorizontale = 16.dp

/**
 * Écran principal, STATELESS : il ne stocke pas l'état de l'application.
 * - les valeurs à afficher arrivent en paramètres (recherche, filtre, favoris, projets) ;
 * - les actions de l'utilisateur remontent par des callbacks (onRechercheChange…).
 * Il ne sait pas que l'état vient d'un ViewModel : c'est ProfilContainer qui fait le lien.
 *
 * Toute la page est une LazyColumn ; les projets sont ajoutés avec items(...).
 */
@Composable
fun EcranProfil(
    profil: Profil,
    recherche: String,
    favorisUniquement: Boolean,
    idsFavoris: Set<Int>,
    projetsAffiches: List<Projet>,
    onRechercheChange: (String) -> Unit,
    onFiltreFavorisClick: () -> Unit,
    onFavoriClick: (idProjet: Int) -> Unit,
    onContacterClick: () -> Unit,
    onPortfolioClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            EnTeteProfil(
                nom = profil.nom,
                role = profil.role,
                description = profil.description,
                disponible = profil.disponible,
                onContacterClick = onContacterClick,
                onPortfolioClick = onPortfolioClick,
                modifier = Modifier.padding(horizontal = margeHorizontale)
            )
        }

        item {
            Column {
                TitreSection(
                    titre = "Compétences",
                    icone = Icons.Default.Star,
                    modifier = Modifier.padding(horizontal = margeHorizontale)
                )
                Spacer(modifier = Modifier.height(12.dp))
                ListeCompetences(competences = profil.competences)
            }
        }

        item {
            Column(modifier = Modifier.padding(horizontal = margeHorizontale)) {
                TitreSection(
                    titre = "Projets & expériences",
                    icone = Icons.Default.Build
                )
                Spacer(modifier = Modifier.height(12.dp))
                BarreRecherche(
                    recherche = recherche,
                    onRechercheChange = onRechercheChange
                )
                Spacer(modifier = Modifier.height(8.dp))
                FiltreEtCompteur(
                    favorisUniquement = favorisUniquement,
                    nombreProjets = projetsAffiches.size,
                    onFiltreFavorisClick = onFiltreFavorisClick
                )
            }
        }

        items(projetsAffiches, key = { projet -> projet.id }) { projet ->
            ProjectCard(
                projet = projet,
                estFavori = projet.id in idsFavoris,
                onFavoriClick = { onFavoriClick(projet.id) },
                modifier = Modifier
                    .padding(horizontal = margeHorizontale)
                    .animateItem()
            )
        }

        if (projetsAffiches.isEmpty()) {
            item {
                MessageAucunProjet(
                    recherche = recherche,
                    favorisUniquement = favorisUniquement,
                    modifier = Modifier.padding(horizontal = margeHorizontale)
                )
            }
        }

        item {
            TitreSection(
                titre = "Contact",
                icone = Icons.Default.Email,
                modifier = Modifier.padding(horizontal = margeHorizontale)
            )
        }

        item {
            CarteContact(
                email = profil.email,
                localisation = profil.localisation,
                disponibilite = profil.disponibilite,
                modifier = Modifier.padding(horizontal = margeHorizontale)
            )
        }
    }
}

// Les previews appellent directement l'écran stateless avec des valeurs écrites
// à la main : elles ne dépendent pas du ViewModel.

@Preview(name = "1 - Recherche vide, aucun favori", showBackground = true, heightDp = 1900)
@Composable
fun EcranProfilEtatInitialPreview() {
    ProfilDeveloppeurTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            EcranProfil(
                profil = profilFabien,
                recherche = "",
                favorisUniquement = false,
                idsFavoris = emptySet(),
                projetsAffiches = profilFabien.projets,
                onRechercheChange = {},
                onFiltreFavorisClick = {},
                onFavoriClick = {},
                onContacterClick = {},
                onPortfolioClick = {}
            )
        }
    }
}

@Preview(
    name = "2 - Recherche « nuxt » + favoris uniquement (sombre)",
    showBackground = true,
    heightDp = 1400,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun EcranProfilRechercheFavorisPreview() {
    val recherche = "nuxt"
    val idsFavoris = setOf(1, 3, 4) // France CyberDefense, HK-Tech, L'Univers
    ProfilDeveloppeurTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            EcranProfil(
                profil = profilFabien,
                recherche = recherche,
                favorisUniquement = true,
                idsFavoris = idsFavoris,
                // Résultat attendu : HK-Tech et L'Univers (favoris qui parlent de Nuxt)
                projetsAffiches = filtrerProjets(
                    projets = profilFabien.projets,
                    recherche = recherche,
                    favorisUniquement = true,
                    idsFavoris = idsFavoris
                ),
                onRechercheChange = {},
                onFiltreFavorisClick = {},
                onFavoriClick = {},
                onContacterClick = {},
                onPortfolioClick = {}
            )
        }
    }
}

@Preview(name = "3 - Aucun résultat (profil fictif)", showBackground = true, heightDp = 1300)
@Composable
fun EcranProfilAucunResultatPreview() {
    ProfilDeveloppeurTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            EcranProfil(
                profil = profilCamille,
                recherche = "rust",
                favorisUniquement = false,
                idsFavoris = setOf(2),
                projetsAffiches = emptyList(),
                onRechercheChange = {},
                onFiltreFavorisClick = {},
                onFavoriClick = {},
                onContacterClick = {},
                onPortfolioClick = {}
            )
        }
    }
}
