package com.example.proffapp.presentation.ui

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.proffapp.presentation.navigation.Routes
import com.example.uikit.R
import com.example.uikit.theme.gradient
import kotlinx.coroutines.delay

/**
 * Назначение: Экран заставки
 * Дата создания: 03-12-2026
 * Автор: Романов Иван
 */
@Composable
fun SplashScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("proff_prefs", Context.MODE_PRIVATE)

    LaunchedEffect(Unit) {
        delay(2000)

        val isDone = prefs.getBoolean("onboarding_done", false)
        val lastScreen = prefs.getString("last_screen", Routes.LOGIN) ?: Routes.LOGIN

        val targetScreen = if (!isDone) {
            Routes.ONBOARDING
        } else {
            lastScreen
        }

        navController.navigate(targetScreen) {
            popUpTo(Routes.SPLASH) { inclusive = true }
        }
    }
    Column(
    modifier = modifier
        .fillMaxSize()
        .background(gradient)
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = "Logo",
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.ic_graphics_splash),
            contentDescription = "Graphics",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )

    }
}