package com.example.a209776_damia_norizal_project1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Recipe(
    val name: String,
    val cookingTime: String,
    val calories: Int,
    val image: Int
)

@Composable
fun RecipeScreen(
    onBackClick: () -> Unit
) {
    val recipes = listOf(
        Recipe(
            name = "Caesar Salad",
            cookingTime = "15 min",
            calories = 350,
            image = R.drawable.caesar_salad
        ),
        Recipe(
            name = "Air Fry Chicken",
            cookingTime = "35 min",
            calories = 420,
            image = R.drawable.air_fry_chicken
        ),
        Recipe(
            name = "Green Goddess Salad",
            cookingTime = "20 min",
            calories = 380,
            image = R.drawable.goddess_salad
        ),
        Recipe(
            name = "Shrimp Ceviche",
            cookingTime = "30 min",
            calories = 220,
            image = R.drawable.ceviche
        ),
        Recipe(
            name = "Sea Bass with Sizzled Ginger, Chilli & Green Onion",
            cookingTime = "25 min",
            calories = 310,
            image = R.drawable.sea_bass
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Healthy Recipes",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Discover delicious meals for a healthier lifestyle.",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(
                top = 4.dp,
                bottom = 16.dp
            )
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(recipes) { recipe ->

                RecipeCard(recipe = recipe)
            }
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back to Home")
        }
    }
}

@Composable
fun RecipeCard(recipe: Recipe) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {

        Column {

            // FOOD IMAGE
            Image(
                painter = painterResource(id = recipe.image),
                contentDescription = recipe.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp
                        )
                    ),
                contentScale = ContentScale.Crop
            )

            // RECIPE DETAILS
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = recipe.name,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // COOKING TIME
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Cooking time",
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = recipe.cookingTime,
                            fontSize = 14.sp
                        )
                    }

                    // CALORIES
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Calories",
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = "${recipe.calories} kcal",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
