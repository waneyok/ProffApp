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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import com.example.uikit.theme.gradient

/**
 * Назначение: Нижняя панель навигации с волнообразным вырезом (Single Responsibility: отрисовка вкладок и центральной кнопки)
 * Дата: 30-11-2026
 * Автор: Романов Иван
 */
@Composable
fun ProfBottomBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    onCenterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current

    val waveShape = remember(density) {
        GenericShape { size, _ ->
            val w = size.width
            val h = size.height
            val barTop = with(density) { 22.dp.toPx() }
            val curveHalfWidth = with(density) { 68.dp.toPx() }
            val center = w / 2f

            moveTo(0f, barTop)
            lineTo(center - curveHalfWidth, barTop)
            cubicTo(
                x1 = center - curveHalfWidth * 0.45f, y1 = barTop,
                x2 = center - curveHalfWidth * 0.35f, y2 = 0f,
                x3 = center, y3 = 0f
            )
            cubicTo(
                x1 = center + curveHalfWidth * 0.35f, y1 = 0f,
                x2 = center + curveHalfWidth * 0.45f, y2 = barTop,
                x3 = center + curveHalfWidth, y3 = barTop
            )
            lineTo(w, barTop)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(96.dp)
            .background(brush = gradient, shape = waveShape),
        contentAlignment = Alignment.TopCenter
    ) {
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(74.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavButton(
                iconRes = R.drawable.ic_statistics_icon,
                text = "Statistics",
                selected = selectedIndex == 0,
                onClick = { onItemSelected(0) },
                modifier = Modifier.weight(1f)
            )
            NavButton(
                iconRes = R.drawable.ic_location_pin,
                text = "Discover",
                selected = selectedIndex == 1,
                onClick = { onItemSelected(1) },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(64.dp))

            NavButton(
                iconRes = R.drawable.ic_chat,
                text = "Chat",
                selected = selectedIndex == 2,
                onClick = { onItemSelected(2) },
                modifier = Modifier.weight(1f)
            )
            NavButton(
                iconRes = R.drawable.ic_profile,
                text = "Profile",
                selected = selectedIndex == 3,
                onClick = { onItemSelected(3) },
                modifier = Modifier.weight(1f)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 8.dp)
                .size(54.dp)
                .clip(CircleShape)
                .background(gradient)
                .border(width = 4.dp, color = White, shape = CircleShape)
                .clickable { onCenterClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_schedule),
                contentDescription = "Schedule",
                tint = White,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun NavButton(
    iconRes: Int,
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .alpha(if (selected) 1f else 0.7f)
            .clickable { onClick() }
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = text,
            tint = White,
            modifier = Modifier.size(18.dp)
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