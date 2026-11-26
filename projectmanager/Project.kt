package com.example.projectmanager

// Модель проекту
data class Project(
    val id: Int,
    val name: String,
    val description: String,
    val progress: Float = 0f // від 0.0 до 1.0
)
