package com.example.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.Black
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles

/**
 * Назначение: Компонент выбора
 * Дата: 26-11-26
 * Автор: Романов Иван
 */
@Composable
fun ProfSelect(
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = ""
){
    Column(
        modifier = modifier
            .clickable{
                onClick()
            }
            .widthIn(147.dp).height(40.dp)
    ) {
        Text(
            text = label.uppercase(),
            style = ProfTextStyles.caption2Regular.copy(
                fontSize = 8.sp,
                lineHeight = 12.sp
            ),
            color = Primary,
            maxLines = 1

        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = value.uppercase(),
                style = ProfTextStyles.caption2Regular.copy(
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                ),
                color = Black,
                maxLines = 1
            )
            Spacer(modifier = Modifier.width(16.dp))
            Icon(
                painter = painterResource(R.drawable.ic_dropdown),
                contentDescription = "Dropdown",
                tint = Primary
            )
        }
    }
}