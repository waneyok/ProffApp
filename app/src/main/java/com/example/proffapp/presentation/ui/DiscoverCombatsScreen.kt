package com.example.proffapp.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.uikit.R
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
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(gradient)
    ){
        Column() {
            Icon(
                painter = painterResource(R.drawable.ic_back),
                contentDescription = null,
                tint = White
            )
        }
    }
}