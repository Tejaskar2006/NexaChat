package com.example.nexachat.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nexachat.ui.auth.LoginScreen
import com.example.nexachat.ui.home.HomeScreen
import com.example.nexachat.ui.onboarding.OnboardingScreen
import com.example.nexachat.ui.splash.SplashScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash
    ) {
        composable<Screen.Splash> {
            SplashScreen(onFinished = {
                navController.navigate(Screen.Onboarding) {
                    popUpTo(Screen.Splash) { inclusive = true }
                }
            })
        }

        composable<Screen.Onboarding> {
            OnboardingScreen(onFinished = {
                navController.navigate(Screen.Login) {
                    popUpTo(Screen.Onboarding) { inclusive = true }
                }
            })
        }
        
        composable<Screen.Login> {
            LoginScreen(onContinue = { username, countryCode, phone ->
                // Here we will later call the ViewModel/Backend
                navController.navigate(Screen.Home) {
                    popUpTo(Screen.Login) { inclusive = true }
                }
            })
        }
        
        composable<Screen.Home> {
            HomeScreen()
        }
    }
}
