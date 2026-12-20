package com.crabgrassbr.telacopy.designsystem

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

enum class Palette(val bg: Long, val surface: Long, val elevated: Long, val accent: Long) {
    AMOLED(0xFF000000, 0xFF101012, 0xFF19191D, 0xFFFF3030),
    GRAPHITE(0xFF171719, 0xFF202024, 0xFF28282C, 0xFFFF6565),
    GHOST(0xFF08090B, 0xFF131519, 0xFF1F2127, 0xFFF1F2F4),
    TERMINAL(0xFF020B07, 0xFF091811, 0xFF11251B, 0xFF5EFA97)
}

object CrimsonTokens {
    val line = Color(0xFF303036)
    val deep = Color(0xFFA6192E)
    val muted = Color(0xFF71717A)
    val secondary = Color(0xFFA1A1AA)
    val text = Color(0xFFF5F5F5)
    val success = Color(0xFF22C55E)
    val warning = Color(0xFFEAB308)
    val error = Color(0xFFEF4444)
    val info = Color(0xFF38BDF8)
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
    val card = RoundedCornerShape(16.dp)
    val mono = FontFamily(Font(R.font.jetbrains_mono))
    val sans = FontFamily(Font(R.font.space_grotesk))
}

data class Effects(val duration: Int, val glow: Float, val marks: Int)
fun motion(eco: Boolean, immersive: Boolean, reduced: Boolean) = when {
    reduced -> Effects(0, 0f, 4)
    eco -> Effects(0, 0f, 4)
    immersive -> Effects(240, .22f, 16)
    else -> Effects(160, .10f, 8)
}
val LocalEffects = staticCompositionLocalOf { Effects(0, 0f, 4) }

@Composable
fun CrimsonTheme(palette: Palette, effects: Effects, content: @Composable () -> Unit) {
    val colors = darkColorScheme(
        primary = Color(palette.accent), onPrimary = Color.Black,
        background = Color(palette.bg), onBackground = CrimsonTokens.text,
        surface = Color(palette.surface), onSurface = CrimsonTokens.text,
        surfaceVariant = Color(palette.elevated), onSurfaceVariant = CrimsonTokens.secondary,
        outline = CrimsonTokens.line, error = CrimsonTokens.error
    )
    val font = if (palette == Palette.TERMINAL) CrimsonTokens.mono else CrimsonTokens.sans
    val base = Typography()
    val type = Typography(
        bodyLarge = base.bodyLarge.copy(fontFamily = font),
        bodyMedium = base.bodyMedium.copy(fontFamily = font),
        labelLarge = base.labelLarge.copy(fontFamily = font),
        titleLarge = base.titleLarge.copy(fontFamily = font),
        headlineMedium = base.headlineMedium.copy(fontFamily = font)
    )
    CompositionLocalProvider(LocalEffects provides effects) {
        MaterialTheme(colorScheme = colors, typography = type, content = content)
    }
}
