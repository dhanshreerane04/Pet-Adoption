package com.example.petadoption.screens.petlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.petadoption.data.dummyPets
import com.example.petadoption.data.Pet
import com.example.petadoption.navigation.Routes
import com.example.petadoption.ui.theme.BoxOrange
import com.example.petadoption.ui.theme.CanvaSansFamily
import com.example.petadoption.ui.theme.CardBackground
import com.example.petadoption.ui.theme.MoreSugarFontFamily

@Composable
fun PetListScreen(category: String?, navController: NavController) {
    val filteredPets = dummyPets.filter { it.species.equals(category, ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(fontFamily = CanvaSansFamily)) {
                    append("Pets in category: ")
                }
                withStyle(style = SpanStyle(fontFamily = MoreSugarFontFamily, color = BoxOrange, fontWeight = FontWeight.Normal)) {
                    append(category ?: "All")
                }
            },
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(filteredPets) { pet ->
                PetListItem(pet = pet, navController = navController)
            }
        }
    }
}

@Composable
fun PetListItem(pet: Pet, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(Routes.DETAILS.replace("{petId}", pet.id.toString())) },
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Pet image container
            Box(
                modifier = Modifier
                    .size(80.dp) // Size of the container box
                    .clip(RoundedCornerShape(8.dp))
                    .background(BoxOrange)
                    .padding(8.dp), // Padding inside the box for the image
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = pet.imageUrl),
                    contentDescription = pet.name,
                    modifier = Modifier.fillMaxSize(), // Image fills the padded box
                    contentScale = ContentScale.Fit // Scale image to fit
                )
            }
            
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