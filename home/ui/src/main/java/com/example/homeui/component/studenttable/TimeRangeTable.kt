package com.example.homeui.component.studenttable

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TimeRangeTable(startTime: Date, endTime: Date) {
    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    val timeDifference = endTime.time - startTime.time

    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp)
    ) {
        val density = LocalDensity.current.density
        Column(
            horizontalAlignment = Alignment.Start
        ) {
            // Start Time
            Text(
                text = "${timeFormat.format(startTime)} Am",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.body1,
                color = Color(0xff495057)
            )
            Spacer(modifier = Modifier.height(5.dp))
            // End Time
            Text(
                text = "${timeFormat.format(endTime)} Pm",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.body1,
                color = Color(0xff495057)
            )
        }

        // Draw line connecting the points
        Canvas(
            modifier = Modifier
                .padding(start = 12.dp)
        ) {
            val startX = 0f
            val startY = 25f
            val endX = 0f
            val endY = 105f

            val pointX = startX + timeDifference.toFloat() / (60 * 60 * 1000) * density // Convert time difference to hours

            drawLine(
                color = Color(0xff495057),
                start = Offset(startX, startY),
                end = Offset(endX, endY),
            )

            drawCircle(
                color = Color(0xff495057),
                radius = 8f,
                center = Offset(startX, startY),
            )

            drawCircle(
                color = Color(0xff495057),
                radius = 8f,
                center = Offset(endX, endY),
            )

            clipRect {
                drawLine(
                    color = Color(0xff495057),
                    start = Offset(startX, startY),
                    end = Offset(pointX, endY),
                )
            }
        }
    }
}

@Preview
@Composable
private fun TimeRangeTablePreview() {

    val startTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 9)
        set(Calendar.MINUTE, 0)
    }.time

    val endTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 18)
        set(Calendar.MINUTE, 0)
    }.time

    TimeRangeTable(startTime = startTime, endTime = endTime)
}