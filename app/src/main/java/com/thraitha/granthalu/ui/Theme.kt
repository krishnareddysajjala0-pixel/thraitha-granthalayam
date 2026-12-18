package com.thraitha.granthalu.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class GranthaluAccentColors(
    val isDark: Boolean,
    val bgTop: Color,
    val surfaceAlt: Color,
    val border: Color,
    val green: Color,
    val greenSoft: Color,
    val gold: Color,
    val goldSoft: Color,
    val rose: Color,
    val roseSoft: Color,
    val tabAsk: Color,
    val tabLibrary: Color,
    val tabReader: Color,
    val playerBg: Color,
    val danger: Color
)

// Royal Midnight Sapphire, Peacock Teal & Antique Gold (Dark Mode)
private val DarkAccents = GranthaluAccentColors(
    isDark = true,
    bgTop = Color(0xFF1E1944),
    surfaceAlt = Color(0xFF171C38),
    border = Color(0x2CF5BF62),
    green = Color(0xFF2DD4BF),
    greenSoft = Color(0x242DD4BF),
    gold = Color(0xFFF5BF55),
    goldSoft = Color(0x26F5BF55),
    rose = Color(0xFFF472B6),
    roseSoft = Color(0x24F472B6),
    tabAsk = Color(0xFFC084FC),
    tabLibrary = Color(0xFFF5BF55),
    tabReader = Color(0xFF2DD4BF),
    playerBg = Color(0xFF121632),
    danger = Color(0xFFFB7185)
)

// Lotus Ivory, Royal Indigo & Temple Saffron (Light Mode)
private val LightAccents = GranthaluAccentColors(
    isDark = false,
    bgTop = Color(0xFFFFF8EA),
    surfaceAlt = Color(0xFFF3EFF9),
    border = Color(0x1F34237A),
    green = Color(0xFF0D7A6E),
    greenSoft = Color(0xFFE0F5F2),
    gold = Color(0xFFB76E04),
    goldSoft = Color(0xFFFFF3D4),
    rose = Color(0xFFBE185D),
    roseSoft = Color(0xFFFCE7F3),
    tabAsk = Color(0xFF5B21B6),
    tabLibrary = Color(0xFFB76E04),
    tabReader = Color(0xFF0D7A6E),
    playerBg = Color(0xFFFFFFFF),
    danger = Color(0xFFDC2626)
)

val LocalGranthaluAccents = staticCompositionLocalOf { DarkAccents }

private val RoyalDarkScheme = darkColorScheme(
    primary = Color(0xFF2DD4BF),
    onPrimary = Color(0xFF071A19),
    primaryContainer = Color(0xFF12363B),
    onPrimaryContainer = Color(0xFF8FF5E6),
    secondary = Color(0xFFF5BF55),
    onSecondary = Color(0xFF1E1305),
    secondaryContainer = Color(0xFF3A2B14),
    onSecondaryContainer = Color(0xFFFDE2A4),
    tertiary = Color(0xFFC084FC),
    onTertiary = Color(0xFF1E0D36),
    background = Color(0xFF0C0F22),
    onBackground = Color(0xFFFBF6EC),
    surface = Color(0xFF141831),
    onSurface = Color(0xFFFBF6EC),
    surfaceVariant = Color(0xFF1F2548),
    onSurfaceVariant = Color(0xFFB9BED9),
    outline = Color(0x33F5BF62),
    error = Color(0xFFFB7185)
)

private val LotusLightScheme = lightColorScheme(
    primary = Color(0xFF34237A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFECE8FC),
    onPrimaryContainer = Color(0xFF24165E),
    secondary = Color(0xFFB76E04),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFF3D4),
    onSecondaryContainer = Color(0xFF5C3500),
    tertiary = Color(0xFF0D7A6E),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF6F1EA),
    onBackground = Color(0xFF1B1630),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1B1630),
    surfaceVariant = Color(0xFFF0EAF6),
    onSurfaceVariant = Color(0xFF5A5472),
    outline = Color(0x2834237A),
    error = Color(0xFFDC2626)
)

@Composable
fun ThraithaTheme(
    darkTheme: Boolean = true,
    fontId: String = "noto_serif",
    content: @Composable () -> Unit
) {
    val accents = if (darkTheme) DarkAccents else LightAccents
    val fontFamily = remember(fontId) { resolveTeluguFontFamily(fontId) }
    val typography = remember(fontFamily) { buildGranthaluTypography(fontFamily) }
    CompositionLocalProvider(
        LocalGranthaluAccents provides accents,
        LocalTeluguFontFamily provides fontFamily
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) RoyalDarkScheme else LotusLightScheme,
            typography = typography,
            content = content
        )
    }
}
