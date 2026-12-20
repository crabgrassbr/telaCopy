package com.crabgrassbr.telacopy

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
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.ui.res.painterResource
import com.crabgrassbr.telacopy.dashboard.DashboardScreen
import com.crabgrassbr.telacopy.preferences.*
import com.crabgrassbr.telacopy.settings.*

class MainActivity : ComponentActivity() {
    private val model by viewModels<AppViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(SystemBarStyle.dark(0), SystemBarStyle.dark(0))
        setContent {
            val state by model.state.collectAsStateWithLifecycle()
            val value = state.value ?: VisualPreferences()
            val palette = when (value.theme) {
                Theme.CRIMSON_AMOLED -> Palette.AMOLED
                Theme.CRIMSON_GRAPHITE -> Palette.GRAPHITE
                Theme.GHOST -> Palette.GHOST
                Theme.TERMINAL -> Palette.TERMINAL
            }
            CrimsonTheme(palette, motion(value.profile == Profile.ECO,
                value.profile == Profile.IMMERSIVE, value.reduced)) {
                if (state.value == null) {
                    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                        Box(Modifier.safeDrawingPadding().padding(16.dp), contentAlignment = Alignment.Center) {
                            state.error?.let { CrimsonErrorState(it, model::retry) } ?: Text("Inicializando…")
                        }
                    }
                } else MainNavigation(value, state, model)
            }
        }
    }
}

private val routes = listOf("home", "workspace", "analysis", "console", "settings")
private val labels = listOf("Central", "Workspace", "Análise", "Console", "Sistema")
private val icons = listOf(R.drawable.central, R.drawable.workspace, R.drawable.analysis,
    R.drawable.console, R.drawable.system)
private const val ABOUT = "sobre"

@Composable
private fun MainNavigation(value: VisualPreferences, state: AppearanceState, model: AppViewModel) {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val current = routes.indexOf(entry?.destination?.route).coerceAtLeast(0)
    val about: () -> Unit = { nav.navigate(ABOUT) { launchSingleTop = true } }
    fun select(index: Int) {
        nav.navigate(routes[index]) {
            popUpTo(nav.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }
    CrimsonScaffold(bar = {
        if (entry?.destination?.route != ABOUT) CrimsonNavigationBar(labels, icons, current, ::select)
    }) { padding ->
        NavHost(nav, startDestination = routes.first(), modifier = Modifier.padding(padding),
            enterTransition = { androidx.compose.animation.EnterTransition.None },
            exitTransition = { androidx.compose.animation.ExitTransition.None }) {
            routes.forEachIndexed { i, route ->
                composable(route) {
                    Page {
                        when (i) {
                            0 -> DashboardScreen(BuildConfig.VERSION_NAME, value.theme.title, value.profile.title,
                                { Icon(painterResource(R.drawable.archive_logo), null,
                                    Modifier.size(56.dp), tint = MaterialTheme.colorScheme.primary) },
                                { select(4) }, about)
                            1 -> {
                                Text("Workspace", style = MaterialTheme.typography.headlineMedium)
                                CrimsonEmptyState("Projetos", "Arquivos, favoritos e versões aparecerão após a integração dos projetos.")
                            }
                            2 -> {
                                Text("Análise", style = MaterialTheme.typography.headlineMedium)
                                listOf("Tecnologias e recursos", "HTTP e TLS", "Conexões e dependências",
                                    "Relatórios").forEach { CrimsonEmptyState(it, "Análise indisponível nesta versão.") }
                            }
                            3 -> {
                                Technical("CONSOLE   /   v${BuildConfig.VERSION_NAME}", MaterialTheme.colorScheme.primary)
                                CrimsonCard {
                                    Technical("Motor HTTrack · Não integrado")
                                    Technical("Terminal · Indisponível")
                                    Technical("A execução de comandos ainda não está disponível.")
                                }
                            }
                            4 -> {
                                state.error?.let { CrimsonErrorState(it, model::retry) }
                                SettingsScreen(value, !state.saving, model::save, about)
                            }
                        }
                    }
                }
            }
            composable(ABOUT) { Page { AboutScreen(BuildConfig.VERSION_NAME) { nav.popBackStack() } } }
        }
    }
}

@Composable
private fun Page(body: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp), content = body)
}
