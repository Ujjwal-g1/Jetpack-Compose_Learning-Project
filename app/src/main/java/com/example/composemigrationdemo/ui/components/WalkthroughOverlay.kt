package com.example.composemigrationdemo.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.composemigrationdemo.data.model.WalkthroughStep
import com.example.composemigrationdemo.ui.theme.Purple

@Composable
fun WalkthroughOverlay(
    step: WalkthroughStep,
    targetBounds: Rect?,
    isLastStep: Boolean,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Box layers children like a FrameLayout. The Canvas draws the dark layer,
    // then BlendMode.Clear cuts a real spotlight through it.
    Box(
        modifier = modifier
            .fillMaxSize()
            .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen },
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(Color.Black.copy(alpha = 0.72f))

            targetBounds?.let { target ->
                val padding = 12.dp.toPx()
                val spotlight = Rect(
                    left = target.left - padding,
                    top = target.top - padding,
                    right = target.right + padding,
                    bottom = target.bottom + padding,
                )
                drawRoundRect(
                    color = Color.Transparent,
                    topLeft = spotlight.topLeft,
                    size = Size(spotlight.width, spotlight.height),
                    cornerRadius = CornerRadius(24.dp.toPx()),
                    blendMode = BlendMode.Clear,
                )

                // A small pointer aimed at the center of the highlighted content.
                val tip = Offset(spotlight.center.x, spotlight.bottom + 8.dp.toPx())
                val arrow = Path().apply {
                    moveTo(tip.x, tip.y)
                    lineTo(tip.x - 12.dp.toPx(), tip.y + 22.dp.toPx())
                    lineTo(tip.x + 12.dp.toPx(), tip.y + 22.dp.toPx())
                    close()
                }
                drawPath(arrow, Color.White)
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(20.dp)
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(22.dp),
        ) {
            Text(
                text = step.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = step.message,
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF625D6B),
            )
            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(containerColor = Purple),
                ) {
                    Text(if (isLastStep) "Done" else "Next")
                }
            }
        }
    }
}

