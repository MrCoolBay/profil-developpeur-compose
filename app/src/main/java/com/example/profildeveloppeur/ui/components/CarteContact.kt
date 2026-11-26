package com.example.profildeveloppeur.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

/**
 * Carte qui regroupe les informations de contact.
 */
@Composable
fun CarteContact(
    email: String,
    localisation: String,
    disponibilite: String,
    modifier: Modifier = Modifier
) {
    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ChampInformation(label = "E-mail", valeur = email, icone = Icons.Default.Email)
            ChampInformation(label = "Localisation", valeur = localisation, icone = Icons.Default.LocationOn)
            ChampInformation(label = "Disponibilité", valeur = disponibilite, icone = Icons.Default.DateRange)
        }
    }
}

/**
 * Champ en lecture seule : on profite du style d'OutlinedTextField (label,
 * icône, bordure) pour présenter une information, sans formulaire.
 */
@Composable
fun ChampInformation(
    label: String,
    valeur: String,
    icone: ImageVector,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = valeur,
        onValueChange = {}, // lecture seule : la valeur ne change jamais
        readOnly = true,
        singleLine = true,
        label = { Text(text = label) },
        leadingIcon = { Icon(imageVector = icone, contentDescription = null) },
        shape = MaterialTheme.shapes.small,
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(name = "Carte contact", showBackground = true)
@Composable
private fun CarteContactPreview() {
    ProfilDeveloppeurTheme {
        CarteContact(
            email = "camille.martin@example.com",
            localisation = "Lyon",
            disponibilite = "En recherche de stage",
            modifier = Modifier.padding(16.dp)
        )
    }
}
