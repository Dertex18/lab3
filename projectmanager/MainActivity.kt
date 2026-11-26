package com.example.projectmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

val Blue = Color(0xFF2196F3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: ProjectViewModel = viewModel() // один ViewModel на всі екрани

    NavHost(navController = navController, startDestination = "projects") {

        // Екран 1 - список проектів
        composable("projects") {
            ProjectsListScreen(
                viewModel = viewModel,
                onProjectClick = { id -> navController.navigate("details/$id") },
                onAddClick = { navController.navigate("add") }
            )
        }

        // Екран 2 - додавання проекту
        composable("add") {
            AddProjectScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // Екран 3 - деталі проекту (передаємо ID як аргумент)
        composable(
            route = "details/{projectId}",
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0
            DetailsProjectScreen(
                projectId = projectId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

// Синя верхня панель, яку використовують усі екрани
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BlueTopBar(title: String) {
    TopAppBar(
        title = { Text(title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Blue,
            titleContentColor = Color.White
        )
    )
}
