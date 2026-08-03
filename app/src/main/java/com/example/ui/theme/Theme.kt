package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight
)

private val LiquidGlassColorScheme = darkColorScheme(
    primary = LiquidGlassPrimary,
    onPrimary = LiquidGlassOnPrimary,
    primaryContainer = LiquidGlassContainer,
    onPrimaryContainer = Color(0xFFD6E8FF),
    secondary = LiquidGlassSecondary,
    secondaryContainer = LiquidGlassSecondaryContainer,
    onSecondaryContainer = Color(0xFFECECFF),
    tertiary = LiquidGlassTertiary,
    tertiaryContainer = LiquidGlassTertiaryContainer,
    onTertiaryContainer = Color(0xFFFFE8D6),
    error = Color(0xFFFF453A),
    errorContainer = Color(0x3DFF453A),
    onErrorContainer = Color(0xFFFFD6D6),
    background = LiquidGlassBackground,
    surface = LiquidGlassBackground,
    surfaceContainer = LiquidGlassSurface,
    surfaceContainerHigh = LiquidGlassSurfaceHigh,
    surfaceContainerHighest = Color(0x38FFFFFF),
    onSurface = Color(0xFFF5F7FA),
    outlineVariant = LiquidGlassGlassBorder
)

private val OledColorScheme = darkColorScheme(
    primary = OledPrimary,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF00381C),
    onPrimaryContainer = OledPrimary,
    background = OledBackground,
    surface = OledSurface,
    surfaceContainer = Color(0xFF141414),
    surfaceContainerHigh = Color(0xFF1F1F1F),
    onSurface = Color.White
)

private val NeonColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF004D53),
    secondary = NeonMagenta,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF53001C),
    background = NeonBackground,
    surface = NeonSurface,
    surfaceContainer = Color(0xFF1A1C2E),
    surfaceContainerHigh = Color(0xFF242740),
    onSurface = Color(0xFFE6F9FF)
)

private val SunsetColorScheme = darkColorScheme(
    primary = SunsetAmber,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF593000),
    secondary = SunsetCoral,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF591500),
    background = SunsetBackground,
    surface = SunsetSurface,
    surfaceContainer = Color(0xFF33221D),
    surfaceContainerHigh = Color(0xFF422C25),
    onSurface = Color(0xFFFFEBE3)
)

@Composable
fun AdvancedCalculatorTheme(
    themePreset: String = "MATERIAL_YOU",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themePreset) {
        "LIQUID_GLASS" -> LiquidGlassColorScheme
        "OLED_BLACK" -> OledColorScheme
        "NEON_CYBERPUNK" -> NeonColorScheme
        "WARM_SUNSET" -> SunsetColorScheme
        "LIGHT" -> LightColorScheme
        "DARK" -> DarkColorScheme
        else -> { // MATERIAL_YOU
            if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            } else {
                if (darkTheme) DarkColorScheme else LightColorScheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

