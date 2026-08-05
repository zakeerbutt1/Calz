package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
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
    content: @Composable () -> Unit
) {
    val presetStyle = AllCalculatorThemes.find { it.id == themePreset } ?: AllCalculatorThemes[0]

    val colorScheme = if (themePreset == "MATERIAL_YOU" && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        presetStyle.colorScheme
    }

    val updatedStyle = presetStyle.copy(colorScheme = colorScheme)

    CompositionLocalProvider(LocalCalculatorTheme provides updatedStyle) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
