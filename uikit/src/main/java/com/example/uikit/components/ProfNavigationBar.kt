package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import com.example.uikit.theme.gradient

/**
 * Назначение: Навигационная панель
 * Дата создания: 05-12-2026
 * Автор: Романов Иван
 */

@Composable
fun ProfNavigationBar(
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(110.dp)
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavButton(
                icon = painterResource(R.drawable.ic_statistics_icon),
                text = "Statistics",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            NavButton(
                icon = painterResource(R.drawable.ic_location_pin),
                text = "Discover",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(Primary)
                    .border(5.dp, White, CircleShape)
                    .clickable{},
                contentAlignment = Alignment.Center
            ){
                Icon(
                    painter = painterResource(R.drawable.ic_schedule),
                    contentDescription = "Schedule",
                    modifier = Modifier
                        .size(24.dp, 29.dp)
                        .background(Color.Transparent),
                    tint = White
                )
            }

            NavButton(
                icon = painterResource(R.drawable.ic_chat),
                text = "Chat",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            NavButton(
                icon = painterResource(R.drawable.ic_profile),
                text = "Profile",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
        }
    }
}


@Composable
fun NavButton(
    icon: Painter,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier.clickable {
            onClick()
        },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = icon,
            contentDescription = text,
            tint = White
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = text,
            style = ProfTextStyles.caption2Regular.copy(
                fontSize = 10.sp,
                lineHeight = 15.sp
            ),
            color = White,
            maxLines = 1

        )
    }
}