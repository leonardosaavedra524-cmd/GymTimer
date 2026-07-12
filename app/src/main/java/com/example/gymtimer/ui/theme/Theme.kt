package com.example.gymtimer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val GymTimerColorScheme = darkColorScheme(

    // Principales
    primary = PrimaryBlue,
    secondary = PrimaryLight,

    // Fondo
    background = BackgroundDark,
    surface = BackgroundMedium,
    surfaceVariant = BackgroundLight,

    // Texto
    onPrimary = White,
    onSecondary = White,
    onBackground = White,
    onSurface = White,
    onSurfaceVariant = Gray,

    // Error
    error = Error
)

@Composable
fun GymTimerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GymTimerColorScheme,
        typography = Typography,
        content = content
    )
}