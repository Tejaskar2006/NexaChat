package com.example.nexachat.ui.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object Splash : Screen()

    @Serializable
    data object Onboarding : Screen()
    
    @Serializable
    data object Login : Screen()
    
    @Serializable
    data object Home : Screen()
}
