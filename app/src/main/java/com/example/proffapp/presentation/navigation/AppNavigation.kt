package com.example.proffapp.presentation.navigation

import android.content.Context
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.presentation.ui.CreateLoginScreen
import com.example.proffapp.presentation.ui.DiscoverCombatsScreen
import com.example.proffapp.presentation.ui.LandingScreen
import com.example.proffapp.presentation.ui.LoginScreen
import com.example.proffapp.presentation.ui.OnboardingScreen
import com.example.proffapp.presentation.ui.ScheduleGameScreen
import com.example.proffapp.presentation.ui.SideMenuScreen
import com.example.proffapp.presentation.ui.SplashScreen
import com.example.proffapp.presentation.ui.SuccessfulScreen

/**
 * Назначение: Главный граф навигации приложения
 * Дата создания: 08-12-2026
 * Автор: Романов Иван
 */

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
){
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("proff_prefs", Context.MODE_PRIVATE)

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    LaunchedEffect(currentRoute) {
        if (currentRoute != null && currentRoute != Routes.SPLASH && currentRoute != Routes.ONBOARDING) {

            prefs.edit().putBoolean("onboarding_done", true).apply()

            if (currentRoute == Routes.LOGIN || currentRoute == Routes.CREATE) {
                prefs.edit().putString("last_screen", currentRoute).apply()
            } else {
                prefs.edit().putString("last_screen", Routes.LANDING).apply()
            }
        }

    }
    NavHost(
        navController = navController,
        startDestination = Routes.DISCOVER,
        modifier = if (currentRoute == Routes.SPLASH) {
            Modifier
        } else {
            Modifier.statusBarsPadding()
                .navigationBarsPadding()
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
                AppLogger.i("Navigation", "Открытие экрана", Routes.ONBOARDING)
            }
            OnboardingScreen(navController = navController)
        }
        composable(Routes.CREATE){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.CREATE)
            }
            CreateLoginScreen(navController = navController)
        }
        composable(Routes.LOGIN){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.LOGIN)
            }
            LoginScreen(navController = navController)
        }
        composable(Routes.LANDING){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.LANDING)
            }
            LandingScreen(navController = navController)
        }
        composable(Routes.HAMBURGER){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.HAMBURGER)
            }
            SideMenuScreen(navController = navController)
        }
        composable(Routes.SCHEDULE){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SCHEDULE)
            }
            ScheduleGameScreen(navController = navController)
        }
        composable(Routes.SUCCESSFUL){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.SUCCESSFUL)
            }
            SuccessfulScreen(navController = navController)
        }
        composable(Routes.DISCOVER){
            LaunchedEffect(Unit) {
                AppLogger.i("Navigation", "Открытие экрана", Routes.DISCOVER)
            }
            DiscoverCombatsScreen(navController = navController)
        }
    }
}