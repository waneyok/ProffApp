package com.example.proffapp.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.components.PrimaryButton
import com.example.uikit.components.ProfPagination
import com.example.uikit.theme.Black
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import androidx.navigation.NavController
import com.example.proffapp.presentation.navigation.Routes


/**
 * Назначение: Экраны для обучения (Single Responsibility: отображение экрана)
 * Дата: 04-12-26
 * Автор: Романов Иван
 */

@Composable
fun OnboardingScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    var step by remember { mutableIntStateOf(0) }

    when (step) {
        0 -> OnboardingPage(
            img = painterResource(R.drawable.ic_onboarding_1),
            title = "Get Paid! Playing Video Game",
            description = "Earn points and real cash when you win a battle with no delay in cashing out",
            step = step,
            onClick = { step++ },
            navController = navController
        )
        1 -> OnboardingPage(
            img = painterResource(R.drawable.ic_onboarding_2),
            title = "Schedule Games With Friends" ,
            description = "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",
            step = step,
            onClick = { step++ },
            navController = navController
        )
        2 -> OnboardingPage(
            img = painterResource(R.drawable.ic_onboarding_3),
            title = "Text, Audio and Video Chat",
            description = "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!",
            step = step,
            onClick = { step++ },
            navController = navController
        )
    }
}

@Composable
private fun OnboardingPage(
    img: Painter,
    title: String,
    description: String,
    step: Int,
    onClick: () -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .navigationBarsPadding()
            .padding(bottom = 32.dp)
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(120.dp))
        Image(
            painter = img,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        Spacer(modifier = Modifier.height(35.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = ProfTextStyles.title1ExtraBold.copy(
                    lineHeight = 36.sp,
                    letterSpacing = 0.sp
                ),
                color = Primary,
                maxLines = 2,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = description,
                style = ProfTextStyles.captionRegular.copy(
                    lineHeight = 21.sp
                ),
                color = Black,
                maxLines = 4,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(63.dp))
        if (step == 2) {
            PrimaryButton(
                text = "Let’s Combat!",
                onClick = {
                    navController.navigate(Routes.CREATE){
                            popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                enabled = true
            )
        } else {
            // На 1-м и 2-м слайдах — подчёркнутый текст Skip по центру
            Text(
                text = "Skip",
                style = ProfTextStyles.title1ExtraBold.copy(
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    textDecoration = TextDecoration.Underline // <-- линия под текстом как в Figma
                ),
                color = Primary,
                modifier = Modifier
                    .clickable { onClick() }
                    .padding(8.dp)
            )
        }
        Spacer(modifier = Modifier.height(71.dp))
        ProfPagination(
            totalDots = 3,
            selectedIndex = step
        )
    }
}