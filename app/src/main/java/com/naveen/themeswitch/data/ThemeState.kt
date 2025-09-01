package com.naveen.themeswitch.data

enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM
}

data class ThemeState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val isDarkTheme: Boolean = false
)