
package com.example.a209776_damia_norizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a209776_damia_norizal_project1.ui.theme.A209776_Damia_Norizal_Project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            A209776_Damia_Norizal_Project1Theme {
                MyCalorieApp()
            }
        }
    }
}

// TOP APP BAR

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalorieAppBar(
    canNavigateBack: Boolean,
    navigateUp: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = "My Calorie",
                fontWeight = FontWeight.Bold
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}

//  APP NAVIGATION

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCalorieApp(
    calorieViewModel: CalorieViewModel = viewModel()
) {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        topBar = {
            CalorieAppBar(
                canNavigateBack = currentRoute != "home",
                navigateUp = {
                    navController.popBackStack()
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // HOME SCREEN
            composable("home") {
                HomeScreen(
                    username = calorieViewModel.username,
                    onSignInClick = {
                        navController.navigate("signin")
                    },
                    onCalculatorClick = {
                        navController.navigate("calculator")
                    },
                    onProgressClick = {
                        navController.navigate("progress")
                    },
                    onRecipesClick = {
                        navController.navigate("recipes")
                    }
                )
            }

            // SIGN IN SCREEN
            composable("signin") {
                SignInScreen(
                    onSignIn = { name, pass ->
                        val success = calorieViewModel.signIn(name, pass)

                        if (success) {
                            navController.popBackStack()
                        }

                        success
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // CALCULATOR SCREEN
            composable("calculator") {
                CalculatorScreen(
                    username = calorieViewModel.username,
                    totalCalories = calorieViewModel.totalCalories,
                    onAddFood = { foodName, calories ->
                        calorieViewModel.addEntry(foodName, calories)
                    },
                    onProgressClick = {
                        navController.navigate("progress")
                    },
                    onBackClick = {
                        navController.navigate("home")
                    }
                )
            }

            // PROGRESS SCREEN
            composable("progress") {
                HistoryScreen(
                    entries = calorieViewModel.entries,
                    totalCalories = calorieViewModel.totalCalories,
                    onCalculatorClick = {
                        navController.navigate("calculator")
                    },
                    onHomeClick = {
                        navController.navigate("home") {
                            popUpTo("home") {
                                inclusive = false
                            }
                        }
                    },
                    onClearHistory = {
                        calorieViewModel.clearHistory()
                    }
                )
            }

            //RECIPES SCREEN
            composable("recipes") {
                RecipeScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

// HOME SCREEN

@Composable
fun HomeScreen(
    username: String,
    onSignInClick: () -> Unit,
    onCalculatorClick: () -> Unit,
    onProgressClick: () -> Unit,
    onRecipesClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // APP TITLE
        Text(
            text = "My Calorie",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 24.dp)
        )

        // WELCOME MESSAGE
        Text(
            text = "Welcome $username!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(
                top = 8.dp,
                bottom = 28.dp
            )
        )

        // FIRST ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeMenuCard(
                title = "Recipes",
                icon = Icons.Filled.MenuBook,
                modifier = Modifier.weight(1f),
                onClick = onRecipesClick
            )

            HomeMenuCard(
                title = "Calorie Logs",
                icon = Icons.Filled.Calculate,
                modifier = Modifier.weight(1f),
                onClick = onCalculatorClick
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // SECOND ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeMenuCard(
                title = "Progress",
                icon = Icons.Filled.ShowChart,
                modifier = Modifier.weight(1f),
                onClick = onProgressClick
            )

            HomeMenuCard(
                title = "Settings",
                icon = Icons.Filled.Settings,
                modifier = Modifier.weight(1f),
                onClick = {}
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // SIGN IN CARD
        HomeMenuCard(
            title = "Sign In",
            icon = Icons.Filled.Login,
            modifier = Modifier.fillMaxWidth(),
            onClick = onSignInClick
        )
    }
}

// HOME MENU CARD

@Composable
fun HomeMenuCard(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(130.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(38.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
