package com.example.petadoption.screens.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.petadoption.data.dummyPets
import com.example.petadoption.ui.theme.BoxOrange

@Composable
fun DetailsScreen(petId: Int?) {
    val pet = dummyPets.find { it.id == petId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (pet != null) {
            // Pet image container
            Box(
                modifier = Modifier
                    .size(250.dp) // <--- INCREASE THIS VALUE for a larger box (e.g., 250.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(BoxOrange)
                    .padding(16.dp), // <--- ADD PADDING HERE for the gap between image and border
                contentAlignment = Alignment.Center // Keep image centered in the box
            ) {
                Image(
                    painter = painterResource(id = pet.imageUrl),
                    contentDescription = pet.name,
                    modifier = Modifier
                        .fillMaxSize() // <--- MAKE IMAGE FILL THE PADDED BOX
                        // .size(200.dp) // <--- REMOVE THIS LINE, it will now scale
                        .clip(RoundedCornerShape(16.dp)) // Clip the image itself if needed
                        // .background(BoxOrange) // Background is now on the parent Box
                    ,
                    contentScale = ContentScale.Fit // <--- ADD THIS to ensure image scales down to fit
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = pet.name,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${pet.species} | ${pet.breed}",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Age: ${pet.age} | Gender: ${pet.gender}",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = pet.description,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        } else {
            Text(
                text = "Pet not found",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Red
            )
        }
    }
}
