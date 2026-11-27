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
import com.example.profildeveloppeur.data.profilCamille
import com.example.profildeveloppeur.data.profilFabien
import com.example.profildeveloppeur.ui.components.CarteContact
import com.example.profildeveloppeur.ui.components.EnTeteProfil
import com.example.profildeveloppeur.ui.components.ListeCompetences
import com.example.profildeveloppeur.ui.components.ProjectCard
import com.example.profildeveloppeur.ui.components.TitreSection
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

private val margeHorizontale = 16.dp

/**
 * Écran principal. Toute la page est une LazyColumn :
 * - chaque bloc (en-tête, compétences, titres, contact) est un item ;
 * - les projets sont ajoutés avec items(...), une ProjectCard par projet.
 *
 * La LazyColumn n'a pas de padding horizontal : chaque item ajoute sa propre
 * marge, sauf la LazyRow des compétences qui défile jusqu'aux bords de l'écran.
 */
@Composable
fun EcranProfil(
    profil: Profil,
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
            TitreSection(
                titre = "Projets & expériences",
                icone = Icons.Default.Build,
                modifier = Modifier.padding(horizontal = margeHorizontale)
            )
        }

        items(profil.projets, key = { projet -> projet.id }) { projet ->
            ProjectCard(
                projet = projet,
                estFavori = false, // TODO brancher sur le ViewModel
                onFavoriClick = {},
                modifier = Modifier.padding(horizontal = margeHorizontale)
            )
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

@Preview(name = "Profil - thème clair", showBackground = true, heightDp = 1500)
@Composable
fun ProfilClairPreview() {
    ProfilDeveloppeurTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            EcranProfil(
                profil = profilFabien,
                onContacterClick = {},
                onPortfolioClick = {}
            )
        }
    }
}

@Preview(
    name = "Profil - thème sombre",
    showBackground = true,
    heightDp = 1400,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun ProfilSombrePreview() {
    ProfilDeveloppeurTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            EcranProfil(
                profil = profilCamille,
                onContacterClick = {},
                onPortfolioClick = {}
            )
        }
    }
}
