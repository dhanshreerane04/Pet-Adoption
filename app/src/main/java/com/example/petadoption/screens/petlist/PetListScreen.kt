package com.example.petadoption.screens.petlist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.petadoption.data.Pet
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.CardBackground

// Dummy data for pets
val dummyPets = listOf(
    Pet(1, "Buddy", "Dog", "Golden Retriever", 2, "Male", "Friendly and playful", ""),
    Pet(2, "Lucy", "Cat", "Siamese", 1, "Female", "Loves to cuddle", ""),
    Pet(3, "Max", "Dog", "German Shepherd", 3, "Male", "Loyal and protective", ""),
    Pet(4, "Misty", "Cat", "Persian", 2, "Female", "Calm and gentle", ""),
    Pet(5, "Charlie", "Dog", "Beagle", 1, "Male", "Curious and energetic", "")
)

@Composable
fun PetListScreen(category: String?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Pets in category: ${category ?: "All"}",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(dummyPets) { pet ->
                PetListItem(pet = pet)
            }
        }
    }
}

@Composable
fun PetListItem(pet: Pet) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Placeholder for pet image
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(BoxOrange)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = pet.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${pet.species} | ${pet.breed}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
