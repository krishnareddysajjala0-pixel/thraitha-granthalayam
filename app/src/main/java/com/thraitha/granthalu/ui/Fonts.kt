package com.thraitha.granthalu.ui

import androidx.compose.material3.Typography
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.thraitha.granthalu.R

data class TeluguFontOption(
    val id: String,
    val labelTe: String,
    val subtitleTe: String,
    val sampleTe: String = "శ్రీమద్భగవద్గీత • ఆత్మ జ్ఞానము"
)

val TELUGU_FONT_OPTIONS = listOf(
    TeluguFontOption("noto_serif", "Noto Serif Telugu", "పుస్తక శైలి (ప్రామాణిక)"),
    TeluguFontOption("noto_sans", "Noto Sans Telugu", "ఆధునిక స్పష్టం"),
    TeluguFontOption("tiro", "Tiro Telugu", "ప్రాచీన గ్రంథ శైలి"),
    TeluguFontOption("mandali", "Mandali", "మృదువైన గుండ్రని శైలి"),
    TeluguFontOption("mallanna", "Mallanna", "సన్నని సాహిత్య శైలి"),
    TeluguFontOption("peddana", "Peddana", "సంప్రదాయ పండిత శైలి"),
    TeluguFontOption("ntr", "NTR", "సరళమైన చిన్న శైలి"),
    TeluguFontOption("ramabhadra", "Ramabhadra", "గంభీరమైన బోల్డ్ శైలి"),
    TeluguFontOption("system", "సిస్టమ్ డిఫాల్ట్", "ఫోన్ సహజ తెలుగు ఫాంట్")
)

private val NotoSerifFamily = FontFamily(
    Font(R.font.noto_serif_telugu, FontWeight.Normal),
    Font(R.font.noto_serif_telugu, FontWeight.Medium),
    Font(R.font.noto_serif_telugu, FontWeight.SemiBold),
    Font(R.font.noto_serif_telugu, FontWeight.Bold)
)
private val NotoSansFamily = FontFamily(
    Font(R.font.noto_sans_telugu, FontWeight.Normal),
    Font(R.font.noto_sans_telugu, FontWeight.Medium),
    Font(R.font.noto_sans_telugu, FontWeight.SemiBold),
    Font(R.font.noto_sans_telugu, FontWeight.Bold)
)
private val TiroFamily = FontFamily(
    Font(R.font.tiro_telugu, FontWeight.Normal),
    Font(R.font.tiro_telugu, FontWeight.Medium),
    Font(R.font.tiro_telugu, FontWeight.SemiBold),
    Font(R.font.tiro_telugu, FontWeight.Bold)
)
private val MandaliFamily = FontFamily(
    Font(R.font.mandali, FontWeight.Normal),
    Font(R.font.mandali, FontWeight.Medium),
    Font(R.font.mandali, FontWeight.SemiBold),
    Font(R.font.mandali, FontWeight.Bold)
)
private val MallannaFamily = FontFamily(
    Font(R.font.mallanna, FontWeight.Normal),
    Font(R.font.mallanna, FontWeight.Medium),
    Font(R.font.mallanna, FontWeight.SemiBold),
    Font(R.font.mallanna, FontWeight.Bold)
)
private val PeddanaFamily = FontFamily(
    Font(R.font.peddana, FontWeight.Normal),
    Font(R.font.peddana, FontWeight.Medium),
    Font(R.font.peddana, FontWeight.SemiBold),
    Font(R.font.peddana, FontWeight.Bold)
)
private val NtrFamily = FontFamily(
    Font(R.font.ntr, FontWeight.Normal),
    Font(R.font.ntr, FontWeight.Medium),
    Font(R.font.ntr, FontWeight.SemiBold),
    Font(R.font.ntr, FontWeight.Bold)
)
private val RamabhadraFamily = FontFamily(
    Font(R.font.ramabhadra, FontWeight.Normal),
    Font(R.font.ramabhadra, FontWeight.Medium),
    Font(R.font.ramabhadra, FontWeight.SemiBold),
    Font(R.font.ramabhadra, FontWeight.Bold)
)

fun resolveTeluguFontFamily(fontId: String): FontFamily = when (fontId) {
    "noto_serif" -> NotoSerifFamily
    "noto_sans" -> NotoSansFamily
    "tiro" -> TiroFamily
    "mandali" -> MandaliFamily
    "mallanna" -> MallannaFamily
    "peddana" -> PeddanaFamily
    "ntr" -> NtrFamily
    "ramabhadra" -> RamabhadraFamily
    else -> FontFamily.Default
}

val LocalTeluguFontFamily = staticCompositionLocalOf<FontFamily> { NotoSerifFamily }

fun buildGranthaluTypography(fontFamily: FontFamily): Typography {
    val base = Typography()
    return Typography(
        displayLarge = base.displayLarge.copy(fontFamily = fontFamily),
        displayMedium = base.displayMedium.copy(fontFamily = fontFamily),
        displaySmall = base.displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = base.headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = base.headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = base.headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = base.titleLarge.copy(fontFamily = fontFamily),
        titleMedium = base.titleMedium.copy(fontFamily = fontFamily),
        titleSmall = base.titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = base.bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = base.bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = base.bodySmall.copy(fontFamily = fontFamily),
        labelLarge = base.labelLarge.copy(fontFamily = fontFamily),
        labelMedium = base.labelMedium.copy(fontFamily = fontFamily),
        labelSmall = base.labelSmall.copy(fontFamily = fontFamily)
    )
}
