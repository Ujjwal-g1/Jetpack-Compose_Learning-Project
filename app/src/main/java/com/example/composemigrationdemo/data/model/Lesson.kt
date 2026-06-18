package com.example.composemigrationdemo.data.model

data class Lesson(
    val id: Int,
    val number: Int,
    val title: String,
    val isLocked: Boolean = false,
)

