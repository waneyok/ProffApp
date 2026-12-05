package com.example.uikit.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import com.example.uikit.theme.gradient


/**
 * Назначение: Карточка с играми
 * Дата: 29-11-26
 * Автор: Романов Иван
 */
@Composable
fun ProfCard(
    label: String,
    description: String,
    painter: Painter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .fillMaxWidth()
            .size(315.dp, 169.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(gradient)
            .clickable{
                onClick()
            }
            .padding(24.dp, 30.dp, 22.dp, 19.dp)
    ) {
        Row() {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = label,
                    style = ProfTextStyles.caption2Bold.copy(
                        lineHeight = 14.sp,
                        letterSpacing = (-0.3).sp
                    ),
                    maxLines = 1,
                    color = White

                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = description,
                    style = ProfTextStyles.caption2Regular.copy(
                        lineHeight = 12.sp,
                        letterSpacing = (-0.3).sp
                    ),
                    maxLines = 4,
                    color = White
                )
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(
                        R.drawable.ic_forward_arrow
                    ),
                    contentDescription = null
                )
            }
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier
                    .size(112.dp, 107.dp)
            )
        }
    }
}