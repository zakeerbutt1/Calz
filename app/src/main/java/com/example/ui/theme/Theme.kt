package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext

@Composable
fun AdvancedCalculatorTheme(
    themePreset: String = "MATERIAL_YOU",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    adaptiveThemeEnabled: Boolean = false,
    content: @Composable () -> Unit
) {
    val presetState = CalculatorThemeState.getPreset(themePreset)

    val colorScheme = if ((themePreset == "MATERIAL_YOU" || adaptiveThemeEnabled) && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else if (adaptiveThemeEnabled) {
        if (darkTheme && !presetState.isDark) {
            // Adapt light theme preset to dark environment
            darkColorScheme(
                primary = presetState.colorScheme.primary,
                secondary = presetState.colorScheme.secondary,
                tertiary = presetState.colorScheme.tertiary,
                background = androidx.compose.ui.graphics.Color(0xFF121212),
                surface = androidx.compose.ui.graphics.Color(0xFF1E1E1E),
                surfaceContainer = androidx.compose.ui.graphics.Color(0xFF252525)
            )
        } else {
            presetState.colorScheme
        }
    } else {
        presetState.colorScheme
    }

    val updatedState = presetState.copy(colorScheme = colorScheme)

    CompositionLocalProvider(LocalCalculatorThemeState provides updatedState) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
