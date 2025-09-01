package com.naveen.themeswitch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.naveen.themeswitch.ui.screens.HomeScreen
import com.naveen.themeswitch.ui.screens.SettingsScreen
import com.naveen.themeswitch.ui.theme.ThemeSwitchTheme
import com.naveen.themeswitch.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = viewModel()
            val themeState by themeViewModel.themeState.collectAsState()
            
            ThemeSwitchTheme(themeState = themeState) {
                AppContent(themeViewModel = themeViewModel)
            }
        }
    }
}

@Composable
fun AppContent(themeViewModel: ThemeViewModel) {
    var currentScreen by remember { mutableStateOf("home") }
    
    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            fadeIn(animationSpec = tween(300)) togetherWith
            fadeOut(animationSpec = tween(300))
        },
        label = "screen_transition"
    ) { screen ->
        when (screen) {
            "home" -> {
                HomeScreen(
                    onSettingsClick = { currentScreen = "settings" }
                )
            }
            "settings" -> {
                SettingsScreen(
                    themeViewModel = themeViewModel,
                    onBackClick = { currentScreen = "home" }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    ThemeSwitchTheme {
        HomeScreen(
            onSettingsClick = { }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    ThemeSwitchTheme {
        // Simple preview without ViewModel dependency
        com.naveen.themeswitch.ui.components.ThemeSwitcher(
            selectedTheme = com.naveen.themeswitch.data.ThemeMode.SYSTEM,
            onThemeSelected = { }
        )
    }
}