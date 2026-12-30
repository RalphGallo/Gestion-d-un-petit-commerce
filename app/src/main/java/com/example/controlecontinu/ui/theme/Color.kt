package com.example.controlecontinu.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val couleurPrincipale = Color(0xFF0B6E4F)
val couleurSecondaire = Color(0xFF084C37) // pour les survols / états actifs foncés
val couleurRouge = Color(0xFFB23A2B)
val couleurFond = Color(0xFFFFFFFF)
val couleurSurfaceSubtile = Color(0xFFF7F9F8)
val couleurTextePrincipal = Color(0xFF17231E)
val couleurBordureNav = Color(0xFFDCE3E0)
val couleurBordureChamps = Color(0xFFC5CFCA)

val CahierLightColorScheme: ColorScheme = lightColorScheme(
    primary = couleurPrincipale,
    onPrimary = couleurFond,
    primaryContainer = couleurPrincipale.copy(alpha = 0.12f),
    onPrimaryContainer = couleurSecondaire,
    secondary = couleurSecondaire,
    onSecondary = couleurFond,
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
fun MonCahierTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CahierLightColorScheme,
        content = content
    )
}