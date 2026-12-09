package com.example.proffapp.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.domain.usecases.AuthValidator
import com.example.uikit.components.PrimaryButton
import com.example.uikit.components.ProfTextField
import com.example.uikit.theme.Black
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import androidx.navigation.NavController
import com.example.proffapp.presentation.navigation.Routes

/**
 * Назначение: Экран авторизации пользователя (Single Responsibility: отображение формы входа и запуск клиентской валидации)
 * Дата: 30-11-2026
 * Автор: Романов Иван
 */
@Composable
fun LoginScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    val validator = remember { AuthValidator() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Верхняя иллюстрация во всю ширину экрана
        Image(
            painter = painterResource(id = com.example.uikit.R.drawable.ic_login_img),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Основной контент с боковыми отступами 30.dp как в макете
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        ) {
            Text(
                text = "Welcome Back!",
                style = ProfTextStyles.title1ExtraBold.copy(
                    fontSize = 24.sp,
                    lineHeight = 36.sp
                ),
                color = Primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Hi, Kindly login to continue battle",
                style = ProfTextStyles.caption2Regular.copy(
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                ),
                color = Black
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Поле Email
            ProfTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                    AppLogger.e("Validator", "Ошибка валидации", "неккоректный формат email")
                },
                placeholder = "Email",
                errorMessage = emailError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Поле Password
            ProfTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = null
                },
                placeholder = "Password",
                isPassword = true,
                errorMessage = passwordError
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Ссылка Forgot Password справа под полем пароля
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = "Forgot Password?",
                    style = ProfTextStyles.caption2Regular.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    ),
                    color = Black,
                    modifier = Modifier.clickable {  }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Главная кнопка входа с проверкой через AuthValidator
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                PrimaryButton(
                    text = "Let’s Combat!",
                    onClick = {
                        emailError = validator.validateEmail(email)
                        passwordError = validator.validatePassword(password)
                        AppLogger.d("LoginScreen", "Кнопка нажата", "Кнопка войти")
                        try {
                            if (email.isNotEmpty() && password.isNotEmpty()){
                                navController.navigate(Routes.LANDING)
                            }
                        }catch (e: Exception){
                            AppLogger.e("LoginScreen","Ошибка входа", e.message?: "Неизвестная ошибка")
                        }

                    },
                    enabled = true
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Блок соцсетей по центру
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Connect With:",
                    style = ProfTextStyles.caption2Bold.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    ),
                    color = Primary
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = com.example.uikit.R.drawable.ic_google),
                        contentDescription = "Google",
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable {  }
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Image(
                        painter = painterResource(id = com.example.uikit.R.drawable.ic_facebook),
                        contentDescription = "Facebook",
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable {  }
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Переход на регистрацию
                Text(
                    text = "Don’t have an account?",
                    style = ProfTextStyles.caption2Regular.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    ),
                    color = Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Create Account",
                    style = ProfTextStyles.caption2Bold.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    ),
                    color = Primary,
                    modifier = Modifier.clickable {
                        navController.navigate(Routes.CREATE)
                    }
                )
            }
        }
    }
}