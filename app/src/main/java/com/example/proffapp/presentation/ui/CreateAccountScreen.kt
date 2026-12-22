package com.example.proffapp.presentation.ui

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.domain.usecase.AuthValidator
import com.example.proffapp.presentation.navigation.Routes
import com.example.uikit.R
import com.example.uikit.components.PrimaryButton
import com.example.uikit.components.ProfTextField
import com.example.uikit.theme.Black
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles

/**
 * Назначение: Экран для регистрации пользователя
 * Дата создания: 03-12-2026
 * Автор: Романов Иван
 */

@Composable
fun CreateLoginScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    var fullName by remember { mutableStateOf("") }
    var userName by remember { mutableStateOf("") }
    var codeNum by remember { mutableStateOf("") }
    var phoneNum by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }

    val validator = remember { AuthValidator() }


    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        Spacer(modifier = Modifier.height(21.dp))
        Image(
            painter = painterResource(R.drawable.ic_create_img),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
        )
        Spacer(Modifier.height(26.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 52.dp )
        ) {
            Text(
                text = "Create Account",
                style = ProfTextStyles.title1ExtraBold.copy(
                    fontSize = 24.sp,
                    lineHeight = 36.sp
                ),
                color = Primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Hi, Kindly fill in the to proceed combat",
                style = ProfTextStyles.caption2Regular.copy(
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                ),
                color = Black,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(37.dp))
            ProfTextField(
                value = fullName,
                onValueChange = {fullName = it},
                placeholder = "Full Name"
            )
            Spacer(modifier = Modifier.height(24.dp))
            ProfTextField(
                value = userName,
                onValueChange = {userName = it},
                placeholder = "User Name"
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row() {
                ProfTextField(
                    value = codeNum,
                    onValueChange = { codeNum = it },
                    placeholder = "+234",
                    modifier = Modifier
                        .width(68.dp)
                )
                Spacer(modifier = Modifier.width((18.dp)))
                ProfTextField(
                    value = phoneNum,
                    onValueChange = { phoneNum = it },
                    placeholder = "Your Phone",
                    modifier = Modifier.weight(1f)
                )

            }
            Spacer(modifier = Modifier.height(24.dp))
            ProfTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                },
                placeholder = "Email",
                errorMessage = emailError
            )
            Spacer(modifier = Modifier.height(24.dp))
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
            Spacer(modifier = Modifier.height(24.dp))
            ProfTextField(
                value = confirmPassword,
                onValueChange = {confirmPassword = it},
                placeholder = "Confirm Password",
                isPassword = true,
                errorMessage = passwordError
            )
            Spacer(modifier = Modifier.height(44.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                PrimaryButton(
                    text = "Create Account",
                    onClick = {
                        emailError = validator.validateEmail(email)
                        passwordError = validator.validatePassword(password)
                        confirmPasswordError = if (password != confirmPassword) {
                            "Пароли не соответствуют"
                        } else {
                            null
                        }
                        try {
                            if (emailError == null && passwordError == null && confirmPasswordError == null){
                                navController.navigate(Routes.LANDING){
                                    popUpTo(Routes.CREATE) { inclusive = true }
                                }
                            }
                        }catch (e: Exception){
                            AppLogger.e("LoginScreen","Ошибка входа", e.message?: "Неизвестная ошибка")
                        }
                    },
                    enabled = true
                )
            }
            Spacer(modifier = Modifier.height(106.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Already have an account?",
                        style = ProfTextStyles.caption2Regular.copy(
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        ),
                        color = Black,
                    )
                    Text(
                        text = "Login",
                        style = ProfTextStyles.title1ExtraBold.copy(
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        ),
                        color = Primary,
                        modifier = Modifier.clickable{
                            navController.navigate(Routes.LOGIN)
                        }
                    )
                }
            }
        }
    }
}