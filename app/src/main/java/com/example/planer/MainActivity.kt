package com.example.planer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.planer.ui.theme.PlanerTheme
import androidx.navigation.compose.*
import com.example.planer.ui.screens.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlanerTheme {

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),

                    bottomBar = {
                        NavigationBar {

                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("list") },
                                icon = { Text("📋") },
                                label = { Text("Задачі") }
                            )

                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("add") },
                                icon = { Text("➕") },
                                label = { Text("Додати") }
                            )

                            NavigationBarItem(
                                selected = false,
                                onClick = { navController.navigate("profile") },
                                icon = { Text("👤") },
                                label = { Text("Профіль") }
                            )
                        }
                    }

                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "list",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("list") {
                            TaskListScreen(navController)
                        }

                        composable("detail/{taskId}") { backStackEntry ->
                            val taskId = backStackEntry.arguments?.getString("taskId")?.toInt() ?: 0
                            TaskDetailScreen(taskId, navController)
                        }

                        composable("add") {
                            AddTaskScreen(navController)
                        }

                        composable("profile") {
                            ProfileScreen(navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PlanerTheme {
        Greeting("Android")
    }
}