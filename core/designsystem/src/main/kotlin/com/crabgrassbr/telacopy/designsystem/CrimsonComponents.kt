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
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import com.crabgrassbr.telacopy.designsystem.CrimsonTokens as T

@Composable
fun Technical(text: String, color: Color = T.secondary) {
    Text(text, color = color, fontFamily = T.mono, fontSize = 12.sp, lineHeight = 18.sp)
}

@Composable
fun CrimsonScaffold(bar: @Composable () -> Unit, body: @Composable (PaddingValues) -> Unit) {
    Scaffold(Modifier.windowInsetsPadding(WindowInsets.safeDrawing), bottomBar = bar,
        contentWindowInsets = WindowInsets(0, 0, 0, 0), content = body)
}

@Composable
fun CrimsonCard(modifier: Modifier = Modifier, highlight: Boolean = false, body: @Composable ColumnScope.() -> Unit) {
    val colors = MaterialTheme.colorScheme
    Surface(modifier.fillMaxWidth(), shape = T.card, color = colors.surface,
        border = BorderStroke(1.dp, if (highlight) colors.primary.copy(alpha = .62f) else T.line)) {
        Column(Modifier.padding(T.lg), verticalArrangement = Arrangement.spacedBy(T.sm), content = body)
    }
}

@Composable
fun CrimsonButton(label: String, onClick: () -> Unit) {
    Button(onClick, modifier = Modifier.heightIn(min = 48.dp), shape = RoundedCornerShape(T.md)) {
        Text(label)
    }
}

@Composable
fun CrimsonStatusBar(theme: String, profile: String) {
    Technical("● APLICATIVO DISPONÍVEL", MaterialTheme.colorScheme.primary)
    Technical("$theme  /  $profile")
}

@Composable
fun CrimsonEmptyState(title: String, detail: String) {
    CrimsonCard {
        Technical("◇  NÃO INTEGRADO", MaterialTheme.colorScheme.primary)
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(detail, color = T.secondary)
    }
}

@Composable
fun CrimsonErrorState(message: String, retry: () -> Unit) {
    CrimsonCard {
        Technical("!  ERRO", T.text)
        Text(message)
        CrimsonButton("Tentar novamente", retry)
    }
}

@Composable
fun CrimsonBentoGrid(items: List<Pair<String, String>>) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val columns = when {
            maxWidth.value / androidx.compose.ui.platform.LocalDensity.current.fontScale < 300 -> 1
            maxWidth >= 660.dp -> 3
            else -> 2
        }
        Column(verticalArrangement = Arrangement.spacedBy(T.md)) {
            items.chunked(columns).forEach { line ->
                Row(horizontalArrangement = Arrangement.spacedBy(T.md), modifier = Modifier.height(IntrinsicSize.Min)) {
                    line.forEach { (name, state) ->
                        CrimsonCard(Modifier.weight(1f).fillMaxHeight()) {
                            Text(name)
                            Technical(state)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CrimsonNavigationBar(labels: List<String>, icons: List<Int>, current: Int, select: (Int) -> Unit) {
    val colors = MaterialTheme.colorScheme
    val duration = LocalEffects.current.duration
    Surface(Modifier.padding(horizontal = T.md, vertical = T.sm), shape = RoundedCornerShape(T.xl),
        color = colors.surfaceVariant, border = BorderStroke(1.dp, T.line)) {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val wide = maxWidth.value / androidx.compose.ui.platform.LocalDensity.current.fontScale >= 430
            Row(Modifier.fillMaxWidth().selectableGroup().padding(T.xs)) {
                labels.forEachIndexed { i, label ->
                    val active = i == current
                    val tint by animateColorAsState(if (active) colors.primary else T.secondary,
                        tween(duration), label = "Seleção")
                    Column(Modifier.weight(1f).heightIn(min = 56.dp)
                        .selectable(active, role = Role.Tab, onClick = { select(i) })
                        .padding(vertical = T.xs), horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center) {
                        Icon(painterResource(icons[i]), if (wide) null else label, tint = tint)
                        if (wide) Text(label, fontSize = 12.sp, color = tint, textAlign = TextAlign.Center)
                        Box(Modifier.padding(top = T.xs).size(16.dp, 3.dp)
                            .background(if (active) tint else Color.Transparent, T.card))
                    }
                }
            }
        }
    }
}
