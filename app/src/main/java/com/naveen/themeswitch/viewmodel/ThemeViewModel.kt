package com.naveen.themeswitch.viewmodel

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.naveen.themeswitch.data.ThemeMode
import com.naveen.themeswitch.data.ThemePreferences
import com.naveen.themeswitch.data.ThemeState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ThemeViewModel(application: Application) : AndroidViewModel(application) {
    
    private val themePreferences = ThemePreferences(application)
    
    private val _themeState = MutableStateFlow(ThemeState())
    open val themeState: StateFlow<ThemeState> = _themeState.asStateFlow()
    
    init {
        viewModelScope.launch {
            themePreferences.themeMode.collect { themeMode ->
                val isDarkTheme = when (themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.DARK -> true
                    ThemeMode.LIGHT -> false
                }
                
                _themeState.value = ThemeState(
                    themeMode = themeMode,
                    isDarkTheme = isDarkTheme
                )
            }
        }
    }
    
    fun setThemeMode(themeMode: ThemeMode) {
        viewModelScope.launch {
            themePreferences.setThemeMode(themeMode)
        }
    }
    
    private fun isSystemInDarkTheme(): Boolean {
        return AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES ||
                (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM &&
                        (getApplication<Application>().resources.configuration.uiMode and 
                                android.content.res.Configuration.UI_MODE_NIGHT_MASK) == android.content.res.Configuration.UI_MODE_NIGHT_YES)
    }
}