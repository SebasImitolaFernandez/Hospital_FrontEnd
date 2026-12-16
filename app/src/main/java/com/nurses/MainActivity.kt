package com.nurses
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nurses.ui.NurseViewModel
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nurses.ui.HomeScreen
import com.nurses.ui.LoginScreen
import com.nurses.ui.NurseListScreen
import com.nurses.ui.NurseSearchScreen
import com.nurses.ui.theme.NursesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ESTADO (mutableState) del modo oscuro: false = claro, true = oscuro.
            // Al pulsar el interruptor cambia este valor y Compose redibuja toda la app.
            var darkMode by rememberSaveable { mutableStateOf(false) }

            val nurseViewModel: NurseViewModel = viewModel()

            // Pantalla actual: "home", "login", "list" o "search"
            var currentScreen by remember { mutableStateOf("home") }

            DarkModeProvider(darkMode = darkMode) {
                NursesTheme(darkTheme = darkMode) {
                    Box {
                        when (currentScreen) {
                            "login" -> LoginScreen(
                                viewModel = nurseViewModel,
                                onBackClick = { currentScreen = "home" },
                                onLoginSuccess = { currentScreen = "list" }
                            )
                            "list" -> NurseListScreen(
                                onBackClick = { currentScreen = "home" }
                            )
                            "search" -> NurseSearchScreen(
                                onBackClick = { currentScreen = "home" }
                            )
                            else -> HomeScreen(
                                onLoginClick = { currentScreen = "login" },
                                onListClick = { currentScreen = "list" },
                                onSearchClick = { currentScreen = "search" }
                            )
                        }

                        // Interruptor claro/oscuro, solo visible en Home (arriba a la derecha)
                        if (currentScreen == "home") {
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .statusBarsPadding()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = stringResource(R.string.dark_mode_label),
                                    color = colorResource(R.color.home_text)
                                )
                                Switch(
                                    checked = darkMode,
                                    onCheckedChange = { darkMode = it },
                                    modifier = Modifier.padding(start = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Fuerza que los recursos (colors.xml / values-night/colors.xml) se lean en modo claro u
 * oscuro según [darkMode], en vez de seguir el modo del sistema. Así colorResource(...)
 * en todas las pantallas cambia solo, sin tocar cada una.
 */
@Composable
private fun DarkModeProvider(darkMode: Boolean, content: @Composable () -> Unit) {
    val baseContext = LocalContext.current
    val baseConfig = LocalConfiguration.current
    val config = Configuration(baseConfig).apply {
        uiMode = (uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or
                if (darkMode) Configuration.UI_MODE_NIGHT_YES else Configuration.UI_MODE_NIGHT_NO
    }
    val themedContext = remember(darkMode) { baseContext.createConfigurationContext(config) }

    CompositionLocalProvider(
        LocalContext provides themedContext,
        LocalConfiguration provides config,
        LocalResources provides themedContext.resources,
        content = content
    )
}
