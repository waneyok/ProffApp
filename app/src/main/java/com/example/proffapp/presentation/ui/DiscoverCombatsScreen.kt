package com.example.proffapp.presentation.ui

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Modifier.Companion
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.uikit.R
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White
import com.example.uikit.theme.gradient

/**
 * Назначение: Экран с записями игр
 * Дата: 24-12-26
 * Автор: Участник №11
 */

@Composable
fun DiscoverCombatsScreen(
    navController: NavController
){
    var searchCombat by remember { mutableStateOf("") }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(gradient)
    ){
        Column(
            modifier = Modifier.padding(30.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_forward_arrow),
                contentDescription = null,
                tint = White,
                modifier = Modifier
                    .size(20.dp)
                    .clickable{
                        navController.popBackStack()
                    }
                    .scale(scaleX = -1f, scaleY = 1f)
            )
            Spacer(modifier = Modifier.height(35.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceAround
            ){
                Text(
                    text = "Discover Combats",
                    style = ProfTextStyles.caption2Bold.copy(
                        fontSize = 22.sp,
                        lineHeight = 33.sp,
                        letterSpacing = 0.3f.sp
                    ),
                    color = White,
                    modifier = Modifier.size(107.dp, 66.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "FILTER",
                    style = ProfTextStyles.caption2Bold.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        letterSpacing = (-0.3f).sp
                    ),
                    color = White
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = searchCombat,
                onValueChange = {
                    searchCombat = it
                },
                placeholder = {
                    Text(
                        text = "Search Combat"
                    )
                },
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null,
                        tint = Primary
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                ),
                singleLine = true,
                modifier = Modifier
                    .clip(RoundedCornerShape(100))
            )
        }
    }
}