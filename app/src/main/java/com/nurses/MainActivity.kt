package com.nurses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.nurses.ui.HomeScreen
import com.nurses.ui.LoginScreen
import com.nurses.ui.NurseListScreen
import com.nurses.ui.NurseSearchScreen
import com.nurses.ui.theme.NursesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NursesTheme {
                // Pantalla actual: "home", "login", "list" o "search"
                var currentScreen by remember { mutableStateOf("home") }

                when (currentScreen) {
                    "login" -> LoginScreen(
                        onBackClick = { currentScreen = "home" }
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
            }
        }
    }
}