package com.example.composemigrationdemo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composemigrationdemo.data.model.Grade
import com.example.composemigrationdemo.data.model.Lesson
import com.example.composemigrationdemo.data.model.WalkthroughTarget
import com.example.composemigrationdemo.ui.components.GradeBall
import com.example.composemigrationdemo.ui.components.LessonBall
import com.example.composemigrationdemo.ui.components.WalkthroughOverlay
import com.example.composemigrationdemo.ui.theme.AppBackground
import com.example.composemigrationdemo.ui.theme.PurpleSoft
import com.example.composemigrationdemo.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(
    onLessonClick: (Lesson) -> Unit,
    viewModel: DashboardViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var gradeBounds by remember { mutableStateOf<Rect?>(null) }
    var lessonBounds by remember { mutableStateOf<Rect?>(null) }
    val walkthroughActive = state.activeWalkthroughStep != null

    // Box provides layering: dashboard first, walkthrough overlay second.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .statusBarsPadding(),
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            // A compact replacement for layout/ and layout-sw600dp/.
            // For a production app, WindowSizeClass can model more form factors.
            val isTablet = maxWidth >= 600.dp

            if (isTablet) {
                TabletDashboard(
                    state = state,
                    emphasizeSelection = !walkthroughActive,
                    onGradeClick = viewModel::selectGrade,
                    onLessonClick = { lesson ->
                        viewModel.selectLesson(lesson)
                        if (!lesson.isLocked) onLessonClick(lesson)
                    },
                    onRestartWalkthrough = viewModel::restartWalkthrough,
                    gradeBoundsChanged = { gradeBounds = it },
                    lessonBoundsChanged = { lessonBounds = it },
                )
            } else {
                PhoneDashboard(
                    state = state,
                    emphasizeSelection = !walkthroughActive,
                    onGradeClick = viewModel::selectGrade,
                    onLessonClick = { lesson ->
                        viewModel.selectLesson(lesson)
                        if (!lesson.isLocked) onLessonClick(lesson)
                    },
                    onRestartWalkthrough = viewModel::restartWalkthrough,
                    gradeBoundsChanged = { gradeBounds = it },
                    lessonBoundsChanged = { lessonBounds = it },
                )
            }
        }

        state.activeWalkthroughStep?.let { step ->
            val target = when (step.target) {
                WalkthroughTarget.GRADE_PICKER -> gradeBounds
                WalkthroughTarget.LESSONS -> lessonBounds
            }
            WalkthroughOverlay(
                step = step,
                targetBounds = target,
                isLastStep = state.walkthroughIndex == state.walkthroughSteps.lastIndex,
                onNext = viewModel::advanceWalkthrough,
            )
        }
    }
}

@Composable
private fun PhoneDashboard(
    state: com.example.composemigrationdemo.viewmodel.DashboardUiState,
    emphasizeSelection: Boolean,
    onGradeClick: (Int) -> Unit,
    onLessonClick: (Lesson) -> Unit,
    onRestartWalkthrough: () -> Unit,
    gradeBoundsChanged: (Rect) -> Unit,
    lessonBoundsChanged: (Rect) -> Unit,
) {
    // LazyColumn is the vertical RecyclerView equivalent. Only visible items
    // are composed, and each item is ordinary composable content.
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 32.dp),
    ) {
        item {
            DashboardHeader(onRestartWalkthrough)
        }
        item {
            GradeSection(
                grades = state.grades,
                selectedGradeId = state.selectedGradeId,
                emphasizeSelection = emphasizeSelection,
                onGradeClick = onGradeClick,
                modifier = Modifier.onGloballyPositioned {
                    gradeBoundsChanged(it.boundsInRoot())
                },
            )
        }
        item {
            LessonSection(
                lessons = state.lessons,
                selectedLessonId = state.selectedLessonId,
                onLessonClick = onLessonClick,
                modifier = Modifier.onGloballyPositioned {
                    lessonBoundsChanged(it.boundsInRoot())
                },
            )
        }
    }
}

@Composable
private fun TabletDashboard(
    state: com.example.composemigrationdemo.viewmodel.DashboardUiState,
    emphasizeSelection: Boolean,
    onGradeClick: (Int) -> Unit,
    onLessonClick: (Lesson) -> Unit,
    onRestartWalkthrough: () -> Unit,
    gradeBoundsChanged: (Rect) -> Unit,
    lessonBoundsChanged: (Rect) -> Unit,
) {
    Column(Modifier.fillMaxSize()) {
        DashboardHeader(onRestartWalkthrough)
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 12.dp),
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 360.dp)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(28.dp),
                color = PurpleSoft.copy(alpha = 0.55f),
            ) {
                GradeSection(
                    grades = state.grades,
                    selectedGradeId = state.selectedGradeId,
                    emphasizeSelection = emphasizeSelection,
                    onGradeClick = onGradeClick,
                    modifier = Modifier.onGloballyPositioned {
                        gradeBoundsChanged(it.boundsInRoot())
                    },
                )
            }
            Spacer(Modifier.width(24.dp))
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(28.dp),
            ) {
                LessonSection(
                    lessons = state.lessons,
                    selectedLessonId = state.selectedLessonId,
                    onLessonClick = onLessonClick,
                    modifier = Modifier.onGloballyPositioned {
                        lessonBoundsChanged(it.boundsInRoot())
                    },
                )
            }
        }
    }
}

@Composable
private fun DashboardHeader(onRestartWalkthrough: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Text(
                text = "Hello, learner!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
            )
            Text(
                text = "Pick a grade and continue learning.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        IconButton(onClick = onRestartWalkthrough) {
            Icon(Icons.Rounded.Refresh, contentDescription = "Replay walkthrough")
        }
    }
}

@Composable
private fun GradeSection(
    grades: List<Grade>,
    selectedGradeId: Int,
    emphasizeSelection: Boolean,
    onGradeClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
    ) {
        SectionTitle(
            title = "Choose your grade",
            subtitle = "LazyRow + reusable GradeBall",
        )
        Spacer(Modifier.height(18.dp))

        // No adapter or ViewHolder: items() calls one composable per data item.
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(grades, key = Grade::id) { grade ->
                GradeBall(
                    grade = grade,
                    selected = grade.id == selectedGradeId,
                    emphasizeSelection = emphasizeSelection,
                    // State is hoisted: GradeBall reports the click; its parent owns state.
                    onClick = { onGradeClick(grade.id) },
                )
            }
        }
    }
}

@Composable
private fun LessonSection(
    lessons: List<Lesson>,
    selectedLessonId: Int?,
    onLessonClick: (Lesson) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
    ) {
        SectionTitle(
            title = "Lessons",
            subtitle = "Normal, selected, and locked component states",
        )
        Spacer(Modifier.height(18.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            items(lessons, key = Lesson::id) { lesson ->
                LessonBall(
                    lesson = lesson,
                    selected = lesson.id == selectedLessonId,
                    onClick = { onLessonClick(lesson) },
                    modifier = Modifier.width(112.dp),
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(Modifier.padding(horizontal = 24.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

