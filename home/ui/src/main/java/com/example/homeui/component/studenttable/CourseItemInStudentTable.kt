package com.example.homeui.component.studenttable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import java.util.Calendar
import java.util.Date

@Composable
fun CourseItemInStudentTable(
    startTime: Date,
    endTime: Date,
    courseName: String,
    type: String,
    courseCode: String,
    room: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        TimeRangeTable(
            startTime = startTime,
            endTime = endTime
        )
        StudentTableCourseCard(
            courseName = courseName,
            type = type,
            courseCode = courseCode,
            room = room
        )
    }
}

@Preview
@Composable
private fun CourseItemInStudentTablePreview() {
    val startTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 9)
        set(Calendar.MINUTE, 0)
    }.time

    val endTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 18)
        set(Calendar.MINUTE, 0)
    }.time
    CourseItemInStudentTable(
        startTime = startTime,
        endTime = endTime,
        courseName = "Operation research",
        type = "Lecture",
        courseCode = "IM423",
        room = "Room:216"
    )
}