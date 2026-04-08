package com.example.planer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.planer.Task
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column

@Composable
fun TaskDetailScreen(taskId: Int, navController: NavController) {

    val tasks = listOf(
        Task(1, "Лаба", "Здати завтра", false, "2026-04-10", "Навчання"),
        Task(2, "Зал", "Тренування", true, "2026-04-08", "Спорт")
    )

    val task = tasks.find { it.id == taskId }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "← Назад",
            modifier = Modifier.clickable {
                navController.popBackStack()
            }
        )

        task?.let {
            Text("Назва: ${it.title}")
            Text("Опис: ${it.description}")
            Text("Дедлайн: ${it.deadline}")
            Text("Категорія: ${it.category}")
        }
    }
}