package com.example.planer.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable
fun AddTaskScreen(navController: NavController) {

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "← Назад",
            modifier = Modifier.clickable {
                navController.popBackStack()
            }
        )

        Text("Екран додавання задачі")
    }
}