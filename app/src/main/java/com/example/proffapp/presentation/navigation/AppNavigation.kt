package com.example.proffapp.presentation.navigation

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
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
fun AppNavigation(
    modifier: Modifier = Modifier
){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
        modifier = if (currentRoute == Routes.SPLASH) {
            Modifier
        } else {
            Modifier.statusBarsPadding()
        }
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
            LandingScreen(navController = navController,
//                modifier = modifier.statusBarsPadding()
            )
        }
        composable(Routes.HAMBURGER){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SPLASH)
            }
            SideMenuScreen(navController = navController)
        }
    }
}