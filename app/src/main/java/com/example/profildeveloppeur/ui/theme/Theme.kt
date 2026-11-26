package com.example.profildeveloppeur.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Teal40,
    onPrimary = White,
    primaryContainer = TealContainer90,
    onPrimaryContainer = OnTealContainer10,
    secondary = Indigo40,
    onSecondary = White,
    secondaryContainer = IndigoContainer90,
    onSecondaryContainer = OnIndigoContainer10,
    tertiary = Amber40,
    onTertiary = White,
    tertiaryContainer = AmberContainer90,
    onTertiaryContainer = OnAmberContainer10,
    background = Neutral98,
    onBackground = Neutral10,
    surface = Neutral98,
    onSurface = Neutral10,
    surfaceVariant = NeutralVariant90,
    onSurfaceVariant = NeutralVariant30,
    outline = Outline50,
    outlineVariant = OutlineVariant80,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal80,
    onPrimary = OnTeal20,
    primaryContainer = TealContainer30,
    onPrimaryContainer = TealContainer90,
    secondary = Indigo80,
    onSecondary = OnIndigo20,
    secondaryContainer = IndigoContainer30,
    onSecondaryContainer = IndigoContainer90,
    tertiary = Amber80,
    onTertiary = OnAmber20,
    tertiaryContainer = AmberContainer30,
    onTertiaryContainer = AmberContainer90,
    background = Neutral6,
    onBackground = Neutral90,
    surface = Neutral6,
    onSurface = Neutral90,
    surfaceVariant = NeutralVariant30,
    onSurfaceVariant = NeutralVariant80,
    outline = Outline60,
    outlineVariant = NeutralVariant30,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark
)

@Composable
fun ProfilDeveloppeurTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Désactivé par défaut : on garde la palette de l'application au lieu
    // des couleurs tirées du fond d'écran (Android 12+).
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
