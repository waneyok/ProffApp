package com.example.proffapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.proffapp.presentation.ui.auth.LoginScreen
import com.example.uikit.theme.ProffAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProffAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        onLoginSuccess = {
                            // Сработает, только если email и пароль прошли проверку
                            Toast.makeText(this, "Успешный вход!", Toast.LENGTH_SHORT).show()
                        },
                        onNavigateToRegister = {
                            // Позже здесь поставим переход на экран регистрации
                            Toast.makeText(this, "Открываем регистрацию", Toast.LENGTH_SHORT).show()
                        },

                    )
                }
            }
        }
    }
}
