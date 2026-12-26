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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.uikit.components.ProfCard
import com.example.uikit.components.ProfNavigationBar
import com.example.uikit.theme.Black
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles
import com.example.uikit.theme.White

/**
 * Назначение: Главный экран с выбором карт
 * Дата: 04-12-26
 * Автор: Романов Иван
 */
@Composable
fun LandingScreen(
    navController: NavController,
    modifier: Modifier = Modifier
){
    LaunchedEffect(Unit) {
        AppLogger.i("LandingScreen", "Загрузился экран","Успешный переход")
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
    ) {
        //Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
//                .statusBarsPadding()
                .padding(horizontal = 30.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center

        ) {
            Icon(
                painter = painterResource(R.drawable.ic_hamburger),
                contentDescription = "Hamburger",
                tint = Primary,
                modifier = Modifier
                    .clickable{
                        navController.navigate(Routes.HAMBURGER)
                    }
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(R.drawable.avtars),
                        contentDescription = "Avatar",
                        modifier = Modifier
                            .size(24.dp, 24.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "Stone Stellar",
                        style = ProfTextStyles.caption2Regular.copy(
                            fontSize = 10.sp,
                            lineHeight = 15.sp,
                            letterSpacing = (-0.3).sp
                        ) ,
                        maxLines = 1,
                        textAlign = TextAlign.Center,
                        color = Black
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        //Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(White)
                .padding(horizontal = 30.dp)
                .verticalScroll(rememberScrollState())

        ){
            ProfCard(
                "Schedule",
                "Easily schedule event/games then find like minded players for battle. You up for it?",
                painter = painterResource(R.drawable.card_schedule),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            ProfCard(
                "Statistics",
                "All data from previous and upcoming games can be found here ",
                painter = painterResource(R.drawable.card_statistics),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
            ProfCard(
                "Discover  Combats",
                "Find out what’s new and compete among players with new challenges and earn cash with game points ",
                painter = painterResource(R.drawable.card_discover),
                onClick = {
                    navController.navigate(Routes.DISCOVER)
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            ProfCard(
                "Message Players",
                "Found the profile of a player that interests you? Start a conversation",
                painter = painterResource(R.drawable.card_message),
                onClick = {}
            )
        }
        Spacer(modifier = Modifier.height(5.dp))
        //Navigation
//        ProfBottomBar(
//            selectedIndex = 0,
//            onItemSelected = {},
//            onCenterClick = {},
////            modifier = Modifier.navigationBarsPadding()
//        )
        ProfNavigationBar()

    }
}