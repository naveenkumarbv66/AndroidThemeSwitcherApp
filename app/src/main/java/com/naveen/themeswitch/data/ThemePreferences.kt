package com.naveen.themeswitch.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_preferences")

class ThemePreferences(private val context: Context) {
    
    private val isDarkThemeKey = booleanPreferencesKey("is_dark_theme")
    private val isSystemThemeKey = booleanPreferencesKey("is_system_theme")
    
    val themeMode: Flow<ThemeMode> = context.dataStore.data.map { preferences ->
        val isSystemTheme = preferences[isSystemThemeKey] ?: true
        val isDarkTheme = preferences[isDarkThemeKey] ?: false
        
        when {
            isSystemTheme -> ThemeMode.SYSTEM
            isDarkTheme -> ThemeMode.DARK
            else -> ThemeMode.LIGHT
        }
    }
    
    suspend fun setThemeMode(themeMode: ThemeMode) {
        context.dataStore.edit { preferences ->
            when (themeMode) {
                ThemeMode.SYSTEM -> {
                    preferences[isSystemThemeKey] = true
                }
                ThemeMode.DARK -> {
                    preferences[isSystemThemeKey] = false
                    preferences[isDarkThemeKey] = true
                }
                ThemeMode.LIGHT -> {
                    preferences[isSystemThemeKey] = false
                    preferences[isDarkThemeKey] = false
                }
            }
        }
    }
}