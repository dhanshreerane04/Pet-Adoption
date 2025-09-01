package com.example.petadoption.screens.welcome

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.petadoption.R
import com.example.petadoption.screens.home.HomeScreen
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.CanvaSansFamily
import com.example.petadoption.ui.theme.DarkOrange

@Composable
fun WelcomeScreen(navController: NavController) {
    var showHomeContent by remember { mutableStateOf(false) }

    // Trigger HomeScreen visibility automatically after composition
    LaunchedEffect(Unit) {
        showHomeContent = true
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // ROW 1 → Orange Box
        item {
            Box(
                modifier = Modifier
                    .size(450.dp)
                    .background(BoxOrange)
                    .padding(70.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.dog),
                        contentDescription = "Dog",
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.TopStart)
                            .offset(x = (-75).dp, y = (-60).dp)
                    )
                    Image(
                        painter = painterResource(id = R.drawable.cat),
                        contentDescription = "Cat",
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 75.dp, y = 60.dp)
                    )
                    Image(
                        painter = painterResource(id = R.drawable.paw),
                        contentDescription = "Paw",
                        modifier = Modifier
                            .size(80.dp)
                            .align(Alignment.BottomStart)
                            .offset(x = (-70).dp, y = 75.dp)
                    )

                    // Removed the Button, kept only the text
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Re-Home and Adopt a Pet in India Every Pet Deserves a Good Home.\n#Adoptlove",
                            fontFamily = CanvaSansFamily,
                            fontSize = 18.sp,
                            textAlign = TextAlign.Center,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // ROW 2 → HomeScreen with bottom-to-top animation
        item {
            AnimatedVisibility(
                visible = showHomeContent,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { it })
            ) {
                HomeScreen(navController)
            }
        }
    }
}
