package com.example.a209776_damia_norizal_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun CalculatorScreen(
    username: String,
    totalCalories: Int,
    onAddFood: (String, Int) -> Unit,
    onProgressClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var foodName by remember { mutableStateOf("") }
    var calorieInput by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }

    // Predefined food options and their calorie amounts
    val foodOptions = listOf(
        "Chicken Rice" to 500,
        "Nasi Lemak" to 600,
        "Chicken Chop" to 650,
        "Fried Rice" to 550,
        "Sandwich" to 350,
        "Burger" to 450
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // APP TITLE
        Text(
            text = "Calorie Calculator",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )


        // TOTAL CALORIES CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Today's Calorie Intake",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 17.sp
                )

                Text(
                    text = "$totalCalories",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "kcal",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 16.sp
                )
            }
        }

        // FOOD CALCULATOR CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Add Your Food",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Select a food or enter your own food details.",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(
                        top = 4.dp,
                        bottom = 16.dp
                    )
                )

                // QUICK FOOD SELECTION
                Text(
                    text = "Quick Select Food",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Choose a food to automatically fill in its calories.",
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                foodOptions.forEach { food ->

                    OutlinedButton(
                        onClick = {
                            foodName = food.first
                            calorieInput = food.second.toString()
                            errorMessage = ""
                            successMessage = ""
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = food.first,
                                fontWeight = FontWeight.Medium
                            )

                            Text(
                                text = "${food.second} kcal",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 20.dp)
                )

                // MANUAL FOOD INPUT
                Text(
                    text = "Manual Food Entry",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "You can also enter your own food and calorie amount.",
                    fontSize = 13.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // FOOD NAME INPUT
                OutlinedTextField(
                    value = foodName,
                    onValueChange = {
                        foodName = it
                        errorMessage = ""
                        successMessage = ""
                    },
                    label = {
                        Text("Food Name")
                    },
                    placeholder = {
                        Text("e.g. Chicken Rice")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                // CALORIES INPUT
                OutlinedTextField(
                    value = calorieInput,
                    onValueChange = {
                        calorieInput = it.filter { char ->
                            char.isDigit()
                        }
                        errorMessage = ""
                        successMessage = ""
                    },
                    label = {
                        Text("Calories (kcal)")
                    },
                    placeholder = {
                        Text("e.g. 250")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                )

                // ERROR MESSAGE
                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // SUCCESS MESSAGE
                if (successMessage.isNotEmpty()) {
                    Text(
                        text = successMessage,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // ADD CALORIES BUTTON
                Button(
                    onClick = {
                        val calories = calorieInput.toIntOrNull()

                        when {
                            foodName.isBlank() -> {
                                errorMessage =
                                    "Please enter a food name."
                                successMessage = ""
                            }

                            calories == null || calories <= 0 -> {
                                errorMessage =
                                    "Enter calories greater than 0."
                                successMessage = ""
                            }

                            totalCalories > Int.MAX_VALUE - calories -> {
                                errorMessage =
                                    "Calorie total is too large."
                                successMessage = ""
                            }

                            else -> {
                                onAddFood(
                                    foodName.trim(),
                                    calories
                                )

                                foodName = ""
                                calorieInput = ""
                                errorMessage = ""
                                successMessage =
                                    "Food added successfully!"
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Add Calories",
                        fontSize = 18.sp
                    )
                }
            }
        }

        // VIEW PROGRESS BUTTON
        Button(
            onClick = onProgressClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("View Progress")
        }

        // BACK TO HOME BUTTON
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 20.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back to Home")
        }
    }
}
