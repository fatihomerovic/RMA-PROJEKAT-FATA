package com.example.todolista.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val TodoLightColorScheme = lightColorScheme(
    primary = TodoPrimaryLight,
    secondary = TodoSecondaryLight,
    background = TodoBackgroundLight,
    surface = TodoSurfaceLight,
    onPrimary = TodoOnPrimaryLight,
    onBackground = TodoOnBackgroundLight,
    onSurface = TodoOnBackgroundLight,
    onSurfaceVariant = TodoOnSurfaceVariantLight
)

private val TodoDarkColorScheme = darkColorScheme(
    primary = TodoPrimaryDark,
    secondary = TodoSecondaryDark,
    background = TodoBackgroundDark,
    surface = TodoSurfaceDark,
    onPrimary = TodoOnPrimaryDark,
    onBackground = TodoOnBackgroundDark,
    onSurface = TodoOnBackgroundDark,
    onSurfaceVariant = TodoOnSurfaceVariantDark
)

// Dinamičke boje (Android 12+) se ne koriste, da bi se vidjele boje iz mockupa.
@Composable
fun ToDoListaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) TodoDarkColorScheme else TodoLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TodoTypography,
        content = content
    )
}
