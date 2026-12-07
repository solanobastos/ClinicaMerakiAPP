package com.example.clinicamerakiapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = MerakiBlue,
    onPrimary = MerakiSurface,

    secondary = MerakiYellow,
    onSecondary = MerakiOnSurface,

    tertiary = MerakiGreen,
    onTertiary = MerakiOnSurface,

    error = MerakiRed,
    onError = MerakiSurface,

    background = MerakiBackground,
    onBackground = MerakiOnSurface,

    surface = MerakiSurface,
    onSurface = MerakiOnSurface
)

private val DarkColorScheme = darkColorScheme(
    primary = MerakiBlue,
    onPrimary = MerakiSurface,

    secondary = MerakiYellow,
    onSecondary = MerakiOnSurface,

    tertiary = MerakiGreen,
    onTertiary = MerakiOnSurface,

    error = MerakiRed,
    onError = MerakiSurface,

    background = MerakiOnSurface,
    onBackground = MerakiSurface,

    surface = MerakiOnSurface,
    onSurface = MerakiSurface
)

@Composable
fun ClinicaMerakiAPPTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}