package com.grama.sanjeevini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GramaSanjeeviniTheme {
                val navController = rememberNavController()
                var currentRoute by remember { mutableStateOf("search") }

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Grama-Sanjeevini", fontWeight = FontWeight.Bold, color = Color.White) },
                            colors = TopAppBarDefaults.topAppBarColors(containerColor = Emerald600)
                        )
                    },
                    bottomBar = {
                        NavigationBar(containerColor = Color.White) {
                            NavigationBarItem(
                                icon = { Text("🔍") },
                                label = { Text("Search") },
                                selected = currentRoute == "search",
                                onClick = { 
                                    currentRoute = "search"
                                    navController.navigate("search") 
                                }
                            )
                            NavigationBarItem(
                                icon = { Text("🚨") },
                                label = { Text("Emergency") },
                                selected = currentRoute == "emergency",
                                onClick = { 
                                    currentRoute = "emergency"
                                    navController.navigate("emergency") 
                                }
                            )
                            NavigationBarItem(
                                icon = { Text("⚕️") },
                                label = { Text("Pharmacist") },
                                selected = currentRoute == "pharmacist",
                                onClick = { 
                                    currentRoute = "pharmacist"
                                    navController.navigate("pharmacist") 
                                }
                            )
                            NavigationBarItem(
                                icon = { Text("⏱️") },
                                label = { Text("Alerts") },
                                selected = currentRoute == "alerts",
                                onClick = { 
                                    currentRoute = "alerts"
                                    navController.navigate("alerts") 
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "search",
                        modifier = Modifier.padding(innerPadding).fillMaxSize()
                    ) {
                        composable("search") { SearchScreen() }
                        composable("emergency") { EmergencyScreen() }
                        composable("pharmacist") { PharmacistScreen() }
                        composable("alerts") { AlertsScreen() }
                    }
                }
            }
        }
    }
}
