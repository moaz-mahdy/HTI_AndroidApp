package com.example.mycoursesui.screen.componante

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
@Composable
fun CourseCard(
    courseName: String,
    courseGroupNum: String,
    courseDoctor: String,
    courseCode: String
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF5C7AEA)),
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .padding(8.dp),
    ) {
        CourseDetails(
            courseName = courseName,
            courseGroupNum = courseGroupNum,
            courseDoctor = courseDoctor,
            courseCode = courseCode
        )
    }
}