package com.crabgrassbr.telacopy.dashboard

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
import com.crabgrassbr.telacopy.designsystem.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.withStyle

@Composable
private fun CrimsonHUD() {
    val effects = LocalEffects.current
    val ink = MaterialTheme.colorScheme.primary
    Canvas(Modifier.fillMaxWidth().height(24.dp)) {
        if (effects.glow > 0) drawRect(Brush.horizontalGradient(listOf(ink.copy(alpha = effects.glow), Color.Transparent)))
        val w = size.width
        val h = size.height
        drawLine(ink, Offset(0f, h / 2), Offset(w * .4f, h / 2), 2.dp.toPx())
        repeat(effects.marks) { i ->
            val x = w * (.48f + .5f * i / effects.marks)
            drawLine(ink, Offset(x, h * .8f), Offset(x + h * .24f, h * .2f), 2.dp.toPx())
        }
    }
}

@Composable
fun DashboardScreen(version: String, theme: String, profile: String, logo: @Composable () -> Unit,
                    settings: () -> Unit, about: () -> Unit) {
    val ink = MaterialTheme.colorScheme.primary
    val duration = LocalEffects.current.duration
    val intro = remember { Animatable(if (duration > 0) .85f else 1f) }
    LaunchedEffect(duration) {
        if (duration == 0) intro.snapTo(1f) else intro.animateTo(1f, tween(duration))
    }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.graphicsLayer { scaleX = intro.value; scaleY = intro.value }) { logo() }
        Column {
            Text(buildAnnotatedString {
                append("tela")
                withStyle(SpanStyle(color = ink)) { append("Copy") }
            }, style = MaterialTheme.typography.headlineMedium)
            Technical("by @crabgrassbr")
        }
    }
    Technical("01   /   CENTRAL    ·    v$version")
    CrimsonStatusBar(theme, profile)
    CrimsonCard(highlight = true) {
        Technical("MOTOR DE CAPTURA", ink)
        Text("HTTrack Engine", style = MaterialTheme.typography.headlineMedium)
        CrimsonHUD()
        Text("◇  Não integrado", color = ink)
        Text("A captura de sites estará disponível após a integração do motor.", color = CrimsonTokens.secondary)
    }
    CrimsonBentoGrid(listOf(
        "Projetos" to "Sem dados", "Capturas" to "Não integrado",
        "Arquivos" to "Sem dados", "Armazenamento" to "Indisponível",
        "Servidor local" to "Não integrado", "Telemetria" to "Indisponível"
    ))
    CrimsonButton("Aparência", settings)
    TextButton(onClick = about) { Text("Sobre o telaCopy") }
}
