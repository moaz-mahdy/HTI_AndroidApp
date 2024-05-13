package com.example.homeui.component.studenttable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun StudentTableCourseCard(
    courseName: String,
    type: String,
    courseCode: String,
    room: String
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3D56B2)),
        modifier = Modifier
            .height(100.dp)
            .width(320.dp)
            .padding(12.dp),
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(4.dp)
        ) {
            StudentTableItemCardRowCourseCodeAndType(
                courseCode = courseCode,
                type = type
            )
            StudentTableItemCardRowCourseNameAndRoom(
                courseName = courseName,
                room = room
            )
        }
    }
}

@Preview
@Composable
private fun StudentTableCourseCardPreview() {
    StudentTableCourseCard(
        courseName = "Operation research",
        type = "Lecture",
        courseCode = "IM423",
        room = "Room:216"
    )
}