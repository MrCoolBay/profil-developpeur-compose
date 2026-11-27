package com.example.profildeveloppeur.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

/**
 * Champ de recherche stateless : il affiche la valeur reçue et signale
 * chaque modification avec onRechercheChange.
 */
@Composable
fun BarreRecherche(
    recherche: String,
    onRechercheChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = recherche,
        onValueChange = onRechercheChange,
        modifier = modifier.fillMaxWidth(),
        label = { Text(text = "Rechercher un projet") },
        placeholder = { Text(text = "Titre, techno, entreprise…") },
        leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
        trailingIcon = if (recherche.isNotEmpty()) {
            {
                IconButton(onClick = { onRechercheChange("") }) {
                    Icon(imageVector = Icons.Default.Clear, contentDescription = "Effacer la recherche")
                }
            }
        } else {
            null
        },
        singleLine = true,
        shape = MaterialTheme.shapes.medium,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        // La liste est déjà filtrée pendant la frappe : « Rechercher » ferme juste le clavier
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
    )
}

/**
 * Filtre « Favoris uniquement » et nombre de projets affichés, sur une ligne.
 */
@Composable
fun FiltreEtCompteur(
    favorisUniquement: Boolean,
    nombreProjets: Int,
    onFiltreFavorisClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        FilterChip(
            selected = favorisUniquement,
            onClick = onFiltreFavorisClick,
            label = { Text(text = "Favoris uniquement") },
            leadingIcon = {
                Icon(
                    imageVector = if (favorisUniquement) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        )

        Text(
            text = texteNombreProjets(nombreProjets),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            // TalkBack annonce le nouveau nombre quand la liste change
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
        )
    }
}

/** « Aucun projet affiché », « 1 projet affiché », « 4 projets affichés ». */
fun texteNombreProjets(nombre: Int): String = when (nombre) {
    0 -> "Aucun projet affiché"
    1 -> "1 projet affiché"
    else -> "$nombre projets affichés"
}

/**
 * Message affiché à la place de la liste quand aucun projet ne correspond.
 */
@Composable
fun MessageAucunProjet(
    recherche: String,
    favorisUniquement: Boolean,
    modifier: Modifier = Modifier
) {
    val message = when {
        favorisUniquement && recherche.isBlank() ->
            "Aucun favori pour l'instant. Touchez le cœur d'un projet pour l'ajouter."
        favorisUniquement ->
            "Aucun favori ne correspond à « ${recherche.trim()} »."
        else ->
            "Aucun projet ne correspond à « ${recherche.trim()} »."
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(imageVector = Icons.Default.Search, contentDescription = null)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(name = "Recherche et filtre", showBackground = true)
@Composable
private fun RechercheProjetsPreview() {
    ProfilDeveloppeurTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            BarreRecherche(recherche = "nuxt", onRechercheChange = {})
            Spacer(modifier = Modifier.height(8.dp))
            FiltreEtCompteur(favorisUniquement = true, nombreProjets = 0, onFiltreFavorisClick = {})
            Spacer(modifier = Modifier.height(8.dp))
            MessageAucunProjet(recherche = "nuxt", favorisUniquement = true)
        }
    }
}
