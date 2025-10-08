package com.example.petadoption

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.petadoption.navigation.NavGraph
import com.example.petadoption.navigation.Routes
import com.example.petadoption.ui.components.TopHeader
import com.example.petadoption.ui.theme.LightBlueGray
import com.example.petadoption.ui.theme.PetAdoptionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PetAdoptionTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                Surface(modifier = Modifier.fillMaxSize(), color = LightBlueGray) {
                    Column {
                        if (currentRoute != Routes.LOGIN && currentRoute != Routes.SIGNUP) {
                            TopHeader()
                        }
                        NavGraph(navController = navController)
                    }
                }
            }
        }
    }
}