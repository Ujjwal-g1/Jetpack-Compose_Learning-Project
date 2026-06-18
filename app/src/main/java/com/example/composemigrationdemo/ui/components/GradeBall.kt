package com.example.composemigrationdemo.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.composemigrationdemo.data.model.Grade
import com.example.composemigrationdemo.ui.theme.MutedInk
import com.example.composemigrationdemo.ui.theme.Purple
import com.example.composemigrationdemo.ui.theme.PurpleSoft
import com.example.composemigrationdemo.ui.theme.SurfaceWhite

@Composable
fun GradeBall(
    grade: Grade,
    selected: Boolean,
    emphasizeSelection: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Value-based animation APIs automatically animate when their target changes.
    // Recomposition supplies the new target; Compose handles the frames.
    val scale by animateFloatAsState(
        targetValue = if (selected && emphasizeSelection) 1.12f else 1f,
        animationSpec = spring(dampingRatio = 0.48f, stiffness = 420f),
        label = "gradeScale",
    )
    val borderWidth by animateDpAsState(
        targetValue = if (selected && emphasizeSelection) 3.dp else 1.dp,
        label = "gradeBorder",
    )

    val background = when {
        selected && emphasizeSelection -> Purple
        selected -> PurpleSoft // neutral selected state while walkthrough is active
        else -> SurfaceWhite
    }
    val foreground = if (selected && emphasizeSelection) Color.White else MutedInk

    Box(
        modifier = modifier
            .scale(scale)
            .size(64.dp)
            .background(background, CircleShape)
            .border(BorderStroke(borderWidth, if (selected) Purple else Color(0xFFE2DDE7)), CircleShape)
            // Modifier.clickable is the Compose equivalent of setOnClickListener.
            .clickable(role = Role.RadioButton, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = grade.shortName,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = foreground,
        )
    }
}

