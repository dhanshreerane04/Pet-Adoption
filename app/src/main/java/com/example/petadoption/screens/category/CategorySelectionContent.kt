package com.example.petadoption.screens.category

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

@Composable
fun CategorySelectionContent(navController: NavController) {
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
            CategoryCard(text = "Cat", imageRes = R.drawable.cat, navController = navController)
        }
    }
}

@Composable
fun CategoryCard(text: String, imageRes: Int, navController: NavController) {
    Column(
        modifier = Modifier
            .size(150.dp)
            .background(BoxOrange, RoundedCornerShape(16.dp))
            .clickable { navController.navigate(Routes.PET_LIST.replace("{category}", text)) }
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
}