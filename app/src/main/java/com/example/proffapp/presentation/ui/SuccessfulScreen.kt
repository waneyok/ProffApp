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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.proffapp.presentation.navigation.Routes
import com.example.uikit.R
import com.example.uikit.components.PrimaryButton
import com.example.uikit.theme.Primary
import com.example.uikit.theme.PrimaryBack
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White

/**
 * Назначение: Экран подтверждения публикации
 * Дата создания: 09-12-2026
 * Автор: Романов Иван
 */
@Composable
fun SuccessfulScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PrimaryBack)

    ) {

        //Close button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(44.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .clickable{},
                contentAlignment = Alignment.CenterEnd,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = "Close",
                    tint = White,
                    modifier = Modifier.size(26.dp)
                        .clickable{
                            navController.popBackStack()
                        }
                )
            }
        }
        Spacer(modifier = Modifier.height(60.dp))
        Column(
            modifier = Modifier.padding(horizontal = 116.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_success),
                contentDescription = "Success",
                modifier = Modifier.size(138.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Published Successful",
                style = ProfTextStyles.caption2Bold.copy(
                    fontSize = 22.sp,
                    lineHeight = 33.sp,
                    letterSpacing = 0.sp,
                ),
                textAlign = TextAlign.Center,
                color = White,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Wanna change/edit your scheduled game before it begins?",
                style = ProfTextStyles.caption2Regular.copy(
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    letterSpacing = 0.sp,
                ),
                textAlign = TextAlign.Center,
                color = White,
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(33.dp))
            PrimaryButton(
                text = "Statistics",
                onClick = {
                    navController.navigate(Routes.LANDING)
                },
                enabled = true
            )
        }
    }
}