package com.example.profildeveloppeur.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

/**
 * Une compétence affichée sous forme d'étiquette.
 */
@Composable
fun TechnologyChip(
    nom: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = nom,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

/**
 * Liste horizontale des compétences.
 * LazyRow ne compose que les étiquettes visibles : la liste peut grandir sans
 * alourdir l'écran. Le contentPadding laisse la liste défiler jusqu'aux bords.
 */
@Composable
fun ListeCompetences(
    competences: List<String>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(competences) { competence ->
            TechnologyChip(nom = competence)
        }
    }
}

@Preview(name = "Compétences", showBackground = true)
@Composable
private fun ListeCompetencesPreview() {
    ProfilDeveloppeurTheme {
        ListeCompetences(
            competences = listOf("Kotlin", "Jetpack Compose", "Git", "Docker"),
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}
