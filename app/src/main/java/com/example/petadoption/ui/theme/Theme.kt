package com.example.petadoption.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = OrangePrimary,
    secondary = LightBlueGray,
    background = DarkText,
    surface = DarkText,
    onPrimary = WhiteText,
    onSecondary = DarkText,
    onBackground = WhiteText,
    onSurface = WhiteText
)

private val LightColorScheme = lightColorScheme(
    primary = OrangePrimary,
    secondary = DarkText,
    background = LightBlueGray,
    surface = LightBlueGray,
    onPrimary = WhiteText,
    onSecondary = WhiteText,
    onBackground = DarkText,
    onSurface = DarkText
)

@Composable
fun PetAdoptionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is turned off to use our custom theme
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}