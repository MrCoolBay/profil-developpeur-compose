package com.example.profildeveloppeur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.profildeveloppeur.data.profilFabien
import com.example.profildeveloppeur.ui.theme.ProfilDeveloppeurTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Le thème suit automatiquement le mode clair / sombre du téléphone
            ProfilDeveloppeurTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EcranProfil(
                        profil = profilFabien,
                        onContacterClick = {
                            // Plus tard : ouvrir l'application e-mail
                        },
                        onPortfolioClick = {
                            // Plus tard : ouvrir fabienlubin.fr dans le navigateur
                        },
                        // innerPadding évite que le contenu passe sous les barres système
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
