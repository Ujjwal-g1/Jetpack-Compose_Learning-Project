package com.example.composemigrationdemo.data.fake

import com.example.composemigrationdemo.data.model.Grade
import com.example.composemigrationdemo.data.model.Lesson
import com.example.composemigrationdemo.data.model.WalkthroughStep
import com.example.composemigrationdemo.data.model.WalkthroughTarget

// In a real app this object could later be replaced by a repository that reads
// from Room or an API. For learning, direct fake data keeps the state flow clear.
object FakeDataProvider {
    val grades = listOf(
        Grade(1, "1", "Grade 1"),
        Grade(2, "2", "Grade 2"),
        Grade(3, "3", "Grade 3"),
        Grade(4, "4", "Grade 4"),
        Grade(5, "5", "Grade 5"),
        Grade(6, "6", "Grade 6"),
    )

    val lessons = listOf(
        Lesson(1, 1, "Meet the number family"),
        Lesson(2, 2, "Addition adventures"),
        Lesson(3, 3, "Shapes around us"),
        Lesson(4, 4, "Subtraction stories", isLocked = true),
        Lesson(5, 5, "Mini challenge", isLocked = true),
    )

    val walkthroughSteps = listOf(
        WalkthroughStep(
            title = "Choose a grade",
            message = "LazyRow replaces the horizontal RecyclerView used for year or grade balls.",
            target = WalkthroughTarget.GRADE_PICKER,
        ),
        WalkthroughStep(
            title = "Open a lesson",
            message = "Each lesson is a reusable composable with normal, selected, and locked states.",
            target = WalkthroughTarget.LESSONS,
        ),
    )
}

