package com.example.profildeveloppeur.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.data.Projet
import com.example.profildeveloppeur.data.profilFabien
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

/**
 * Carte réutilisable pour un projet ou une expérience.
 *
 * Elle est stateless : elle ne sait pas comment les favoris sont stockés.
 * Elle reçoit estFavori pour l'affichage et prévient le parent avec
 * onFavoriClick quand on touche le cœur.
 */
@Composable
fun ProjectCard(
    projet: Projet,
    estFavori: Boolean,
    onFavoriClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        // Bordure colorée : le favori se voit même sans regarder l'icône
        border = if (estFavori) BorderStroke(2.dp, MaterialTheme.colorScheme.tertiary) else null
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Build,
                            contentDescription = null
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = projet.titre,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = projet.contexte,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconToggleButton(
                    checked = estFavori,
                    onCheckedChange = { onFavoriClick() }
                ) {
                    Icon(
                        imageVector = if (estFavori) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (estFavori) {
                            "Retirer ${projet.titre} des favoris"
                        } else {
                            "Ajouter ${projet.titre} aux favoris"
                        },
                        tint = if (estFavori) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = projet.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = projet.technologies.joinToString(separator = " · "),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(name = "Carte projet - favori", showBackground = true)
@Composable
private fun ProjectCardFavoriPreview() {
    ProfilDeveloppeurTheme {
        ProjectCard(
            projet = profilFabien.projets.first(),
            estFavori = true,
            onFavoriClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "Carte projet - non favori", showBackground = true)
@Composable
private fun ProjectCardPreview() {
    ProfilDeveloppeurTheme {
        ProjectCard(
            projet = profilFabien.projets.last(),
            estFavori = false,
            onFavoriClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
