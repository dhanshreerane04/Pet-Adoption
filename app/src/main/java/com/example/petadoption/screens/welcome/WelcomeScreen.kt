package com.example.petadoption.screens.welcome

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.example.petadoption.screens.category.CategorySelectionContent
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.CanvaSansFamily
import com.example.petadoption.ui.theme.DarkOrange

@Composable
fun WelcomeScreen(navController: NavController) {
    var showCategoryContent by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Centered orange square with content
        Box(
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth() // better than fixed size if you want responsive UI
                .background(BoxOrange)
                .padding(70.dp)
                .align(Alignment.CenterHorizontally), // Align horizontally within the Column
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
                            .size(120.dp)
                            .align(Alignment.BottomStart)
                            .offset(x = (-70).dp, y = 75.dp)
                    )

                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = """Re-Home and Adopt a Pet in India
Every Pet Deserves a Good Home.
#Adoptlove""",
                            fontFamily = CanvaSansFamily,
                            fontSize = 18.sp,
                            textAlign = TextAlign.Center,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = { showCategoryContent = true },
                            enabled = !showCategoryContent,
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Text(
                                text = "Adopt a pet",
                                fontSize = 18.sp,
                                color = DarkOrange,
                                modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp)) // Spacer between box and category content

        // Animated content for category selection
        AnimatedVisibility(
            visible = showCategoryContent,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            CategorySelectionContent(navController = navController)
        }
    }
}
