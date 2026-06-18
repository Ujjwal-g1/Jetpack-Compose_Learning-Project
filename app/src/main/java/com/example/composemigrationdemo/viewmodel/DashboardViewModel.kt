package com.example.composemigrationdemo.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import com.example.composemigrationdemo.data.fake.FakeDataProvider
import com.example.composemigrationdemo.data.model.Grade
import com.example.composemigrationdemo.data.model.Lesson
import com.example.composemigrationdemo.data.model.WalkthroughStep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Immutable
data class DashboardUiState(
    val grades: List<Grade> = FakeDataProvider.grades,
    val lessons: List<Lesson> = FakeDataProvider.lessons,
    val selectedGradeId: Int = FakeDataProvider.grades.first().id,
    val selectedLessonId: Int? = null,
    val walkthroughSteps: List<WalkthroughStep> = FakeDataProvider.walkthroughSteps,
    val walkthroughIndex: Int? = 0,
) {
    val activeWalkthroughStep: WalkthroughStep?
        get() = walkthroughIndex?.let(walkthroughSteps::getOrNull)
}

class DashboardViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun selectGrade(gradeId: Int) {
        _uiState.update { it.copy(selectedGradeId = gradeId, selectedLessonId = null) }
    }

    fun selectLesson(lesson: Lesson) {
        if (!lesson.isLocked) {
            _uiState.update { it.copy(selectedLessonId = lesson.id) }
        }
    }

    fun advanceWalkthrough() {
        _uiState.update { state ->
            val current = state.walkthroughIndex ?: return@update state
            val next = current + 1
            state.copy(
                walkthroughIndex = if (next < state.walkthroughSteps.size) next else null,
            )
        }
    }

    fun restartWalkthrough() {
        _uiState.update { it.copy(walkthroughIndex = 0) }
    }
}

