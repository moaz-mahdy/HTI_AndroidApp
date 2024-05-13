package com.example.homeui.component.studentdetails

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CreditsCard(
    credits: Int,
    circleColor: Color,
    progress: Float
) {
    Box(
        modifier = Modifier
            .size(150.dp)
            .padding(10.dp)
            .shadow(elevation = 0.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .shadow(elevation = 0.dp),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .offset(y = (-5).dp)
                    .padding(5.dp)
                    .background(circleColor, CircleShape)
                    .shadow(elevation = 0.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "   $credits\n credits",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xff828282)
                )
                CircleProgress(
                    modifier = Modifier
                        .size(130.dp)
                        .padding(8.dp),
                    progress = progress,
                    color = Color(0xff3D56B2),
                    strokeWidth = 16.dp
                )
            }
        }
    }
}

@Composable
fun CircleProgress(
    modifier: Modifier = Modifier,
    progress: Float,
    color: Color,
    strokeWidth: Dp
) {
    Canvas(modifier = modifier) {
        val startAngle = -90f
        val sweepAngle = progress * 360f
        val useCenter = false
        val stroke = Stroke(width = strokeWidth.toPx())
        drawArc(
            color = Color.White,
            startAngle = startAngle,
            sweepAngle = 360f,
            useCenter = useCenter,
            style = stroke
        )
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = useCenter,
            style = stroke,
            topLeft = Offset(0f, 0f),
            size = Size(size.width, size.height),
        )
    }
}