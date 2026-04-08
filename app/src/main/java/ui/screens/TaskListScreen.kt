package com.example.planer.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.planer.Task

@Composable
fun TaskListScreen(navController: NavController) {

    val tasks = listOf(
        Task(1, "Лаба", "Здати завтра", false, "2026-04-10", "Навчання"),
        Task(2, "Зал", "Тренування", true, "2026-04-08", "Спорт")
    )

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "👤 Профіль",
            modifier = Modifier
                .clickable { navController.navigate("profile") }
                .padding(bottom = 16.dp)
        )

        Text(
            text = "➕ Додати",
            modifier = Modifier
                .clickable { navController.navigate("add") }
                .padding(bottom = 16.dp)
        )

        tasks.forEach { task ->
            Text(
                text = task.title,
                modifier = Modifier
                    .clickable {
                        navController.navigate("detail/${task.id}")
                    }
                    .padding(vertical = 8.dp)
            )
        }
    }
}