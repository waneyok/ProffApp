package com.example.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles

/**
 * Назначение: Третичная кнопка для выхода
 * Дата: 29-11-26
 * Автор: Романов Иван
 */

@Composable
fun ProfLogoutButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .size(89.dp, 24.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_logout),
                contentDescription = "Logout",
                tint = Primary
            )
            Spacer(modifier = Modifier.width(18.dp))

            Text(
                text = text,
                style = ProfTextStyles.headlineRegular.copy(
                    letterSpacing = -0.3f.sp,
                    lineHeight = 24.sp
                ),
                textAlign = TextAlign.Center,

            )
        }
    }

}