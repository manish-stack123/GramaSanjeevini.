package com.grama.sanjeevini

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

data class Shop(
    val id: Int,
    val name: String,
    val distance: Double,
    val rating: Double
)

data class Medicine(
    val id: Int,
    val name: String,
    val type: String,
    val isLifeSaving: Boolean,
    var stock: Int,
    val shopId: Int,
    val daysToExpiry: Int
)

object DataStore {
    val shops = listOf(
        Shop(1, "Village A Pharmacy", 1.5, 4.5),
        Shop(2, "Village B Care", 3.2, 4.2),
        Shop(3, "City Center Meds", 12.0, 4.8),
        Shop(4, "Village C Outpost", 5.1, 3.9),
        Shop(5, "Highway Clinic Pharmacy", 8.4, 4.6)
    )

    val inventory: SnapshotStateList<Medicine> = mutableStateListOf()

    fun refreshBaselineData() {
        inventory.clear()
        inventory.addAll(listOf(
            Medicine(1, "Paracetamol 500mg", "General", false, 150, 1, 365),
            Medicine(2, "Paracetamol 500mg", "General", false, 20, 2, 20), // Near expiry
            Medicine(3, "Insulin Glargine", "Diabetic", true, 5, 2, 90),
            Medicine(4, "Insulin Glargine", "Diabetic", true, 12, 3, 180),
            Medicine(5, "Snake Antivenom", "Emergency", true, 2, 5, 120),
            Medicine(6, "Amoxicillin 250mg", "Antibiotic", false, 40, 1, 45), // Near expiry
            Medicine(7, "Amoxicillin 250mg", "Antibiotic", false, 80, 4, 300),
            Medicine(8, "Epinephrine Auto-Injector", "Emergency", true, 0, 1, 200),
            Medicine(9, "Epinephrine Auto-Injector", "Emergency", true, 3, 3, 150)
        ))
    }

    fun updateStock(medicineId: Int, newStock: Int) {
        val index = inventory.indexOfFirst { it.id == medicineId }
        if (index != -1) {
            inventory[index] = inventory[index].copy(stock = newStock)
        }
    }
}
