package com.example.proffapp.presentation.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proffapp.core.logger.AppLogger
import com.example.uikit.R
import com.example.uikit.components.ProfLogoutButton
import com.example.uikit.theme.Black
import com.example.uikit.theme.Gold
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import androidx.navigation.NavController
import com.example.proffapp.presentation.navigation.Routes

/**
 * Назначение: Экран гамбургера
 * Дата создания: 05-12-2026
 * Автор: Романов Иван
 */

@Composable
fun SideMenuScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 60.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        //Close button
        Row(
            modifier = Modifier
                .fillMaxWidth(),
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
                    tint = Primary,
                    modifier = Modifier.size(26.dp)
                        .clickable{
                            navController.popBackStack()
                        }
                )
            }
        }
        Spacer(modifier = Modifier.height(21.dp))
        //Profile Info
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        ) {
            Row() {
                Image(
                    painter = painterResource(R.drawable.avtars),
                    contentDescription = "Avatar",
                    modifier = Modifier.size(56.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(){
                    Text(
                        text = "Stone Stellar",
                        style = ProfTextStyles.caption2Bold.copy(
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            letterSpacing = (-0.3).sp
                        ),
                        textAlign = TextAlign.Center,
                        color = Primary
                    )
                    Row() {
                        Icon(
                            painter = painterResource(R.drawable.ic_echelon),
                            contentDescription = "Avatar",
                            modifier = Modifier.size(10.dp),
                            tint = Gold
                        )
                        Text(
                            text = "Gold Player",
                            style = ProfTextStyles.caption2Regular.copy(
                                fontSize = 10.sp,
                                lineHeight = 15.sp,
                                letterSpacing = (-0.3).sp
                            ),
                            textAlign = TextAlign.Center,
                            color = Gold
                        )
                    }
                }
            }
        }
        // Navigation
        Spacer(modifier = Modifier.height(50.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_profile),
            text = "My Profile",
            {}
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_schedule),
            text = "Schedule",
            {
                navController.navigate(Routes.SCHEDULE)
            }
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_statistics_icon),
            text = "Statistics",
            {}
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_location_pin),
            text = "Discover Combat",
            {
                navController.navigate(Routes.DISCOVER)
            }
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_chat),
            text = "Chat",
            {}
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_change_language),
            text = "Change Language",
            {}
        )
        Spacer(modifier = Modifier.height(40.dp))
        NavButton(
            icon = painterResource(R.drawable.ic_change_skin),
            text = "Change App Skin",
            {}
        )
        Spacer(modifier = Modifier.weight(1f))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ProfLogoutButton(
                {
                    AppLogger.d("SideMenuScreen", "Клик","Выход")
                    navController.navigate(Routes.LOGIN)
                }
            )
        }
        Spacer(modifier = Modifier.height(40.dp))
    }
}


//Шаблон навигации
@Composable
private fun NavButton(
    icon: Painter,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable{
                onClick()
            }
            .padding(horizontal = 30.dp)

    ) {
        Icon(
            painter = icon,
            contentDescription = text,
            tint = Primary,
            modifier = Modifier.size(15.dp)
        )
        Spacer(modifier = Modifier.width(25.dp))
        Text(
            text = text,
            style = ProfTextStyles.headlineRegular.copy(
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = (0.3).sp
            ),
            textAlign = TextAlign.Center,
            color = Black
        )
    }

}