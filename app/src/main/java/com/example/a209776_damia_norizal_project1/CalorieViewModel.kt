package com.example.a209776_damia_norizal_project1

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// DATA CLASS
data class CalorieEntry(
    val foodName: String,
    val calories: Int,
    val timestamp: Long = System.currentTimeMillis()
)

// VIEWMODEL
class CalorieViewModel : ViewModel() {

    // Store username
    var username by mutableStateOf("user")
        private set

    // Store food records
    val entries = mutableStateListOf<CalorieEntry>()

    // Calculate total calories
    val totalCalories: Int
        get() = entries.sumOf { it.calories }

    // Update username after sign in
    fun signIn(name: String, pass: String): Boolean {
        return if (name.isNotBlank() && pass == "1234") {
            username = name
            true
        } else {
            false
        }
    }

    // Add a food record
    fun addEntry(foodName: String, calories: Int) {
        if (foodName.isNotBlank() && calories > 0) {
            entries.add(
                CalorieEntry(
                    foodName = foodName,
                    calories = calories
                )
            )
        }
    }

    // Clear all food records
    fun clearHistory() {
        entries.clear()
    }
}