package com.example.profildeveloppeur.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

/**
 * Carte de contact qu'on peut déplier ou replier.
 *
 * C'est un composable STATEFUL : il garde lui-même l'état « contact visible ».
 * Cet état ne concerne que l'affichage de cette carte (aucun autre élément de
 * l'écran n'en a besoin, et il n'y a aucune logique métier) : le mettre dans le
 * ViewModel n'apporterait rien. rememberSaveable le conserve après une rotation.
 */
@Composable
fun CarteContact(
    email: String,
    localisation: String,
    disponibilite: String,
    modifier: Modifier = Modifier,
    visibleAuDepart: Boolean = false
) {
    var contactVisible by rememberSaveable { mutableStateOf(visibleAuDepart) }

    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .animateContentSize()
        ) {
            TextButton(
                onClick = { contactVisible = !contactVisible },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = if (contactVisible) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.IconSize)
                )
                Spacer(modifier = Modifier.width(ButtonDefaults.IconSpacing))
                Text(
                    text = if (contactVisible) {
                        "Masquer les informations de contact"
                    } else {
                        "Afficher les informations de contact"
                    }
                )
            }

            if (contactVisible) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ChampInformation(label = "E-mail", valeur = email, icone = Icons.Default.Email)
                    ChampInformation(label = "Localisation", valeur = localisation, icone = Icons.Default.LocationOn)
                    ChampInformation(label = "Disponibilité", valeur = disponibilite, icone = Icons.Default.DateRange)
                }
            }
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

@Preview(name = "Carte contact - repliée", showBackground = true)
@Composable
private fun CarteContactRepliePreview() {
    ProfilDeveloppeurTheme {
        CarteContact(
            email = "bonjour@fabienlubin.fr",
            localisation = "Reims (Grand Est)",
            disponibilite = "Disponible pour des missions freelance",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(name = "Carte contact - dépliée", showBackground = true)
@Composable
private fun CarteContactDepliePreview() {
    ProfilDeveloppeurTheme {
        CarteContact(
            email = "camille.martin@example.com",
            localisation = "Lyon",
            disponibilite = "En recherche de stage",
            modifier = Modifier.padding(16.dp),
            visibleAuDepart = true
        )
    }
}
