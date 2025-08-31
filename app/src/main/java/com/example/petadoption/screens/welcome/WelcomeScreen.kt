package com.example.petadoption.screens.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.petadoption.R
import com.example.petadoption.navigation.Routes
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.CanvaSansFamily
import com.example.petadoption.ui.theme.DarkOrange
import com.example.petadoption.ui.theme.LightBlueGray
import com.example.petadoption.ui.theme.MoreSugarFontFamily

@Composable
fun WelcomeScreen(navController: NavController) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBlueGray) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Logo and Title in the top left corner
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(70.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ado-pet",
                    fontFamily = MoreSugarFontFamily,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Normal,
                    color = DarkOrange
                )
            }

            // Centered orange square with content
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(450.dp)
                   // .clip(RoundedCornerShape(16.dp))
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
                            text = "Re-Home and Adopt a Pet in India\nEvery Pet Deserves a Good Home.\n#Adoptlove",
                            fontFamily = CanvaSansFamily,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        Button(
                            onClick = { navController.navigate(Routes.HOME) },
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
        }
    }
}
