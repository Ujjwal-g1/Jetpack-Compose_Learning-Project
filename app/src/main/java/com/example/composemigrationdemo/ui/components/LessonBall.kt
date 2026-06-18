package com.example.composemigrationdemo.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.composemigrationdemo.data.model.Lesson
import com.example.composemigrationdemo.ui.theme.Ink
import com.example.composemigrationdemo.ui.theme.LockedGray
import com.example.composemigrationdemo.ui.theme.MutedInk
import com.example.composemigrationdemo.ui.theme.Purple
import com.example.composemigrationdemo.ui.theme.PurpleSoft
import com.example.composemigrationdemo.ui.theme.SurfaceWhite

@Composable
fun LessonBall(
    lesson: Lesson,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val fill = when {
        lesson.isLocked -> LockedGray
        selected -> Purple
        else -> SurfaceWhite
    }
    val border = when {
        lesson.isLocked -> Color(0xFFCFCAD3)
        selected -> Purple
        else -> PurpleSoft
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Box(
            modifier = Modifier
                // shadow/background/border/shape replace many drawable XML files.
                .shadow(if (selected) 10.dp else 4.dp, CircleShape)
                .size(76.dp)
                .background(fill, CircleShape)
                .border(BorderStroke(2.dp, border), CircleShape)
                .clickable(
                    enabled = !lesson.isLocked,
                    role = Role.Button,
                    onClick = onClick,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (lesson.isLocked) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = "Locked lesson",
                    tint = MutedInk,
                )
            } else {
                Text(
                    text = lesson.number.toString(),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (selected) Color.White else Ink,
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        Text(
            text = lesson.title,
            style = MaterialTheme.typography.bodyMedium,
            color = if (lesson.isLocked) MutedInk else Ink,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
    }
}

