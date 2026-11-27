package com.example.profildeveloppeur.ui.profil

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.profildeveloppeur.EcranProfil

/**
 * Fait le lien entre le ViewModel et Compose :
 * 1. récupère le ViewModel (le même est conservé lors d'une rotation) ;
 * 2. collecte le StateFlow : à chaque nouvel état, ce composable se recompose ;
 * 3. transmet les valeurs à l'écran ;
 * 4. transmet les fonctions du ViewModel comme callbacks.
 */
@Composable
fun ProfilContainer(
    onContacterClick: () -> Unit,
    onPortfolioClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ProfilViewModel = viewModel()
) {
    val etat by viewModel.uiState.collectAsState()

    EcranProfil(
        profil = etat.profil,
        recherche = etat.recherche,
        favorisUniquement = etat.favorisUniquement,
        idsFavoris = etat.idsFavoris,
        projetsAffiches = etat.projetsAffiches,
        onRechercheChange = viewModel::onRechercheChange,
        onFiltreFavorisClick = viewModel::onFiltreFavorisClick,
        onFavoriClick = viewModel::onFavoriClick,
        onContacterClick = onContacterClick,
        onPortfolioClick = onPortfolioClick,
        modifier = modifier
    )
}
