package com.example.composemigrationdemo.data.model

enum class WalkthroughTarget {
    GRADE_PICKER,
    LESSONS,
}

data class WalkthroughStep(
    val title: String,
    val message: String,
    val target: WalkthroughTarget,
)

