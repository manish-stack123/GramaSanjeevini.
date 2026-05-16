package com.grama.sanjeevini

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen() {
    var searchQuery by remember { mutableStateOf("") }
    val inventory = DataStore.inventory
    val shops = DataStore.shops

    val results = inventory.filter { 
        it.name.contains(searchQuery, ignoreCase = true) 
    }.map { med -> 
        med to shops.find { it.id == med.shopId }
    }.sortedBy { it.second?.distance ?: Double.MAX_VALUE }

    Column(modifier = Modifier.fillMaxSize().background(Slate50).padding(16.dp)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            placeholder = { Text("Search medicine (e.g., Insulin)") },
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = Emerald500,
                containerColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp)
        )

        if (inventory.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Button(
                    onClick = { DataStore.refreshBaselineData() },
                    colors = ButtonDefaults.buttonColors(containerColor = Emerald600)
                ) {
                    Text("Refresh Baseline Data")
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(results) { (med, shop) ->
                    MedicineCard(med, shop)
                }
            }
        }
    }
}

@Composable
fun EmergencyScreen() {
    val inventory = DataStore.inventory
    val shops = DataStore.shops

    val emergencyMeds = inventory.filter { it.isLifeSaving }.map { med -> 
        med to shops.find { it.id == med.shopId }
    }.sortedByDescending { it.first.stock }

    Column(modifier = Modifier.fillMaxSize().background(Slate50).padding(16.dp)) {
        Text("Emergency Stock", color = Red600, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        
        if (emergencyMeds.isEmpty()) {
            Text("No emergency data. Go to search and click 'Refresh Baseline Data'.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(emergencyMeds) { (med, shop) ->
                    MedicineCard(med, shop, isEmergencyView = true)
                }
            }
        }
    }
}

@Composable
fun PharmacistScreen() {
    val myShopId = 1
    val inventory = DataStore.inventory
    val myInventory = inventory.filter { it.shopId == myShopId }

    Column(modifier = Modifier.fillMaxSize().background(Slate50).padding(16.dp)) {
        Text("My Inventory (Village A Pharmacy)", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

        if (myInventory.isEmpty()) {
            Text("No inventory found.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(myInventory) { med ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(med.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(med.type, color = Slate600, fontSize = 14.sp)
                            
                            Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text("Stock: ${med.stock}")
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = { DataStore.updateStock(med.id, maxOf(0, med.stock - 1)) }) { Text("-") }
                                    Button(onClick = { DataStore.updateStock(med.id, med.stock + 1) }) { Text("+") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AlertsScreen() {
    val inventory = DataStore.inventory
    val shops = DataStore.shops
    val alerts = inventory.filter { it.daysToExpiry < 90 }.map { med -> 
        med to shops.find { it.id == med.shopId }
    }.sortedBy { it.first.daysToExpiry }

    Column(modifier = Modifier.fillMaxSize().background(Slate50).padding(16.dp)) {
        Text("Expiry Alerts", color = Amber500, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        
        if (alerts.isEmpty()) {
            Text("No near-expiry items.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(alerts) { (med, shop) ->
                    Card(
                        modifier = Modifier.fillMaxWidth().border(1.dp, Amber500, RoundedCornerShape(8.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(med.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text("${med.daysToExpiry} days left", color = Red600, fontWeight = FontWeight.Bold)
                            }
                            Text(shop?.name ?: "", color = Slate600, fontSize = 14.sp)
                            Button(
                                onClick = { /* Apply discount logic */ },
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Emerald600),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Emerald600)
                            ) {
                                Text("Apply 50% Discount")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MedicineCard(med: Medicine, shop: Shop?, isEmergencyView: Boolean = false) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(med.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(med.type, color = Slate600, fontSize = 14.sp)
                }
                if (med.isLifeSaving) {
                    Box(modifier = Modifier.background(Red500, RoundedCornerShape(4.dp)).padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Text("Critical", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                Column {
                    Text(shop?.name ?: "Unknown", fontWeight = FontWeight.Medium, color = Slate800)
                    Text("${shop?.distance}km away", color = Slate600, fontSize = 14.sp)
                }
                Text(
                    text = if (med.stock > 0) "${med.stock} in stock" else "Out of stock",
                    color = if (med.stock > 10) Emerald600 else if (med.stock > 0) Amber500 else Red600,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
