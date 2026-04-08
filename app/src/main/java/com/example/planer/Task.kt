package com.example.planer

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val deadline: String,
    val category: String
)