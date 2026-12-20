package com.crabgrassbr.telacopy.settings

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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.semantics.Role
import com.crabgrassbr.telacopy.preferences.*

@Composable
private fun Choice(label: String, selected: Boolean, enabled: Boolean, choose: () -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp)
        .selectable(selected, enabled = enabled, role = Role.RadioButton, onClick = choose),
        verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected, onClick = null, enabled = enabled,
            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary,
                unselectedColor = CrimsonTokens.secondary))
        Text(label, Modifier.padding(start = 12.dp))
    }
}

@Composable
fun SettingsScreen(value: VisualPreferences, enabled: Boolean, change: (VisualPreferences) -> Unit, about: () -> Unit) {
    Text("Sistema", style = MaterialTheme.typography.headlineMedium)
    CrimsonCard {
        Technical("TEMA")
        Column(Modifier.selectableGroup()) {
            Theme.entries.forEach { t ->
                Choice(t.title, t == value.theme, enabled) { change(value.copy(theme = t)) }
            }
        }
    }
    CrimsonCard {
        Technical("PERFIL VISUAL")
        Column(Modifier.selectableGroup()) {
            Profile.entries.forEach { p ->
                Choice(p.title, p == value.profile, enabled) { change(value.copy(profile = p)) }
            }
        }
        Text("O perfil controla os efeitos da interface.", color = CrimsonTokens.secondary)
        Row(Modifier.fillMaxWidth().heightIn(min = 48.dp)
            .toggleable(value.reduced, enabled = enabled, role = Role.Checkbox) { change(value.copy(reduced = it)) },
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(value.reduced, onCheckedChange = null, enabled = enabled,
                colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = CrimsonTokens.secondary, checkmarkColor = Color.Black))
            Text("Reduzir movimentos", Modifier.padding(start = 12.dp))
        }
    }
    CrimsonButton("Sobre o telaCopy", about)
}

@Composable
fun AboutScreen(version: String, back: () -> Unit) {
    Text("Sobre o telaCopy", style = MaterialTheme.typography.headlineMedium)
    CrimsonCard {
        Technical("v$version   /   by @crabgrassbr")
        Text("Projeto independente para arquivamento de sites públicos ou expressamente autorizados.")
        Text("GNU GPL-3.0")
        Text("O HTTrack, de Xavier Roche e colaboradores, ainda não está integrado.")
    }
    CrimsonCard {
        Technical("COMPONENTES DE TERCEIROS")
        Text("Kotlin, Coroutines e AndroidX (incluindo Compose, Material 3 e DataStore) · Apache-2.0")
        Text("Space Grotesk e JetBrains Mono · SIL OFL-1.1")
    }
    CrimsonButton("Voltar", back)
}
