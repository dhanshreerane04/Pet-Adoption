package com.example.petadoption

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.petadoption.navigation.NavGraph
import com.example.petadoption.ui.components.TopHeader
import com.example.petadoption.ui.theme.LightBlueGray
import com.example.petadoption.ui.theme.PetAdoptionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PetAdoptionTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = LightBlueGray) {
                    Column {
                        TopHeader()
                        NavGraph()
                    }
                }
            }
        }
    }
}