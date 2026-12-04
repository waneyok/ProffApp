package com.example.proffapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.proffapp.presentation.ui.CreateLoginScreen
import com.example.proffapp.presentation.ui.LandingScreen
import com.example.proffapp.presentation.ui.OnboardingScreen
import com.example.proffapp.presentation.ui.SplashScreen
import com.example.uikit.theme.ProffAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProffAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LandingScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }

        }
    }
}
