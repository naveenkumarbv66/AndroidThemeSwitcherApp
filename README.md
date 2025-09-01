# Theme Switcher App

A modern Android app demonstrating theme switching functionality using Jetpack Compose and MVVM architecture.

## Features

- **Three Theme Options**: Light, Dark, and System (follows device settings)
- **MVVM Architecture**: Clean separation of concerns with ViewModel and DataStore
- **Material Design 3**: Modern UI with dynamic theming support
- **Persistent Settings**: Theme preference is saved and restored across app sessions
- **Real-time Updates**: Theme changes are applied immediately.

## Architecture

### MVVM Pattern
- **Model**: `ThemeState` and `ThemePreferences` for data management
- **View**: Jetpack Compose UI components (`HomeScreen`, `ThemeSwitcher`)
- **ViewModel**: `ThemeViewModel` for business logic and state management

### Key Components

1. **ThemeState**: Data class representing the current theme state
2. **ThemePreferences**: Handles persistent storage using DataStore
3. **ThemeViewModel**: Manages theme state and provides methods to change themes
4. **ThemeSwitcher**: Reusable UI component for theme selection
5. **HomeScreen**: Main screen showcasing the theme switcher functionality

## Dependencies

- Jetpack Compose
- Material Design 3
- ViewModel Compose
- DataStore Preferences
- Lifecycle Runtime

## Usage

1. Launch the app
2. Use the theme switcher to select between Light, Dark, or System themes
3. The theme change is applied immediately and persisted for future app launches

## Theme Options

- **Light Theme**: Clean, bright interface
- **Dark Theme**: Easy on the eyes, battery-friendly
- **System Theme**: Automatically follows the device's system theme setting

The app demonstrates best practices for implementing theme switching in modern Android applications using Jetpack Compose and MVVM architecture.# AndroidThemeSwitcherApp
