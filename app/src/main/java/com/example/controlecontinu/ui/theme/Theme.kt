package com.example.controlecontinu.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = couleurPrincipale,
    onPrimary = couleurFond,
    secondary = couleurSecondaire,
    onSecondary = couleurFond,
    tertiary = couleurRouge,
    error = couleurRouge,
    onError = couleurFond
)

private val LightColorScheme = lightColorScheme(
    primary = couleurPrincipale,
    onPrimary = couleurFond,
    primaryContainer = couleurPrincipale.copy(alpha = 0.12f),
    onPrimaryContainer = couleurSecondaire,
    secondary = couleurSecondaire,
    onSecondary = couleurFond,
    tertiary = couleurRouge,
    onTertiary = couleurFond,
    error = couleurRouge,
    onError = couleurFond,
    errorContainer = couleurRouge.copy(alpha = 0.12f),
    onErrorContainer = couleurRouge,
    background = couleurFond,
    onBackground = couleurTextePrincipal,
    surface = couleurFond,
    onSurface = couleurTextePrincipal,
    surfaceVariant = couleurSurfaceSubtile,
    onSurfaceVariant = couleurTextePrincipal.copy(alpha = 0.7f),
    outline = couleurBordureChamps,
    outlineVariant = couleurBordureNav
)

@Composable
fun ControleContinuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Désactivé par défaut pour préserver la charte verte/blanche de la maquette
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
        content = content
    )
}