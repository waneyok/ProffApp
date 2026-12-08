package com.example.proffapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.presentation.ui.CreateLoginScreen
import com.example.proffapp.presentation.ui.LandingScreen
import com.example.proffapp.presentation.ui.LoginScreen
import com.example.proffapp.presentation.ui.OnboardingScreen
import com.example.proffapp.presentation.ui.SideMenuScreen
import com.example.proffapp.presentation.ui.SplashScreen

/**
 * Назначение: Главный граф навигации приложения
 * Дата создания: 08-12-2026
 * Автор: Романов Иван
 */

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ){
        composable(Routes.SPLASH){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            SplashScreen(navController = navController)
        }
        composable(Routes.ONBOARDING){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            OnboardingScreen(navController = navController)
        }
        composable(Routes.CREATE){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            CreateLoginScreen(navController = navController)
        }
        composable(Routes.LOGIN){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            LoginScreen(navController = navController)
        }
        composable(Routes.LANDING){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            LandingScreen(navController = navController)
        }
        composable(Routes.HAMBURGER){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            SideMenuScreen(navController = navController)
        }
    }
}