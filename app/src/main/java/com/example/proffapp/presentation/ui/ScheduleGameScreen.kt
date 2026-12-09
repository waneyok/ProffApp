package com.example.proffapp.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.presentation.navigation.Routes
import com.example.uikit.R
import com.example.uikit.components.PrimaryButton
import com.example.uikit.components.ProfCheckbox
import com.example.uikit.components.ProfSelect
import com.example.uikit.components.ProfTextField
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles

/**
 * Назначение: Экран для создания новой игры
 * Дата создания: 09-12-2026
 * Автор: Романов Иван
 * @param navController - контроллер для навигации
 * @param modifier - внешние изменения
 */

@Composable
fun ScheduleGameScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    var gameName by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var winningPrice by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isAgree by remember { mutableStateOf(false) }
    var gameNameError by remember { mutableStateOf<String?>(null) }
    var categoryError by remember { mutableStateOf<String?>(null) }
    var winningPriceError by remember { mutableStateOf<String?>(null) }
    var descriptionError by remember { mutableStateOf<String?>(null) }
    Column(
        modifier = modifier
            .padding(horizontal = 30.dp)
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_back),
            contentDescription = "Back Arrow",
            tint = Primary,
            modifier = Modifier
                .clickable{
                    navController.popBackStack()
                }
        )
        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "Schedule Game",
            style = ProfTextStyles.caption2Bold.copy(
                fontSize = 22.sp,
                lineHeight = 33.sp,
                letterSpacing = (-0.3).sp
            ),
            textAlign = TextAlign.Center,
            color = Primary
        )
        Spacer(modifier = Modifier.height(30.dp))
        ProfTextField(
            value = gameName,
            onValueChange = {
                gameName = it
                gameNameError = null
            },
            placeholder = "Game Name"
        )
        Spacer(modifier = Modifier.height(24.dp))
        ProfTextField(
            value = category,
            onValueChange = {
                category = it
                categoryError = null
            },
            placeholder = "Category"
        )
        Spacer(modifier = Modifier.height(18.dp))
        ProfTextField(
            value = winningPrice,
            onValueChange = {
                winningPrice = it
                winningPriceError = null
            },
            placeholder = "Winning Price"
        )
        Spacer(modifier = Modifier.height(50.dp))
        Row() {
            ProfSelect(
                label = "From",
                value = "mon, nov 4,2019",
                onClick = {}
            )
            Spacer(modifier = Modifier.weight(1f))
            ProfSelect(
                value = "12:30 AM",
                onClick = {}
            )
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row() {
            ProfSelect(
                label = "to",
                value = "mon, nov 9,2019",
                onClick = {}
            )
            Spacer(modifier = Modifier.weight(1f))
            ProfSelect(
                value = "12:30 AM",
                onClick = {}
            )
        }
//        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(130.dp))
        ProfTextField(
            value = description,
            onValueChange = {
                description = it
                descriptionError = null
            },
            placeholder = "Description"
        )
        Spacer(modifier = Modifier.height(50.dp))
        Row() {
            Text(
                text = "reminders".uppercase(),
                style = ProfTextStyles.caption2Regular.copy(
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    letterSpacing = 0.sp
                ),
                textAlign = TextAlign.Left,
                color = Primary
            )
            Spacer(modifier = Modifier.weight(1f))
            Row() {
                ProfCheckbox(
                    checked = isAgree,
                    onCheckedChange = {
                        it -> isAgree = it
                    }
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Notification",
                    style = ProfTextStyles.caption2Regular.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        letterSpacing = 0.sp
                    ),
                    textAlign = TextAlign.Left
                )
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            PrimaryButton(
                text = "Publish",
                onClick = {
                    AppLogger.i("ScheduleGameScreen","Click","Публикация игры")
                    if (gameName.isNotEmpty() && category.isNotEmpty() && winningPrice.isNotEmpty() && description.isNotEmpty()){
                        navController.navigate(Routes.SUCCESSFUL)
                    }else{

                    }
                },
                enabled = true
            )
        }
    }
}