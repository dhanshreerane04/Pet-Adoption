package com.example.petadoption.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.petadoption.R
import com.example.petadoption.navigation.Routes
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.DarkOrange
import com.example.petadoption.ui.theme.MoreSugarFontFamily
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "What are you looking for??",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DarkOrange
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Category:",
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            CategoryCard(text = "DOG", imageRes = R.drawable.dog, navController = navController)
            CategoryCard(text = "CAT", imageRes = R.drawable.cat, navController = navController)
        }
    }
}

@Composable
fun CategoryCard(text: String, imageRes: Int, navController: NavController) {
    var pressed by remember { mutableStateOf(false) }

    // Animate scale value based on pressed state
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.9f else 1f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 200f),
        label = "scaleAnimation"
    )

    Column(
        modifier = Modifier
            .size(150.dp)
            .scale(scale) // apply scaling effect
            .background(BoxOrange, RoundedCornerShape(16.dp))
            .clickable(
                indication = null, // removes ripple
                interactionSource = remember { MutableInteractionSource() }
            ) {
                pressed = true
            }
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = text,
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = text,
            fontSize = 22.sp,
            fontFamily = MoreSugarFontFamily,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )
    }

    // Handle animation + navigation with a coroutine
    LaunchedEffect(pressed) {
        if (pressed) {
            delay(80) // wait for shrink animation
            navController.navigate(Routes.PET_LIST.replace("{category}", text))
            pressed = false
        }
    }
}
