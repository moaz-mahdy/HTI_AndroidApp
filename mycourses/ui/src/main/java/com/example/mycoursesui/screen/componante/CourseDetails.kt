package com.example.mycoursesui.screen.componante

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CourseDetails(
    courseName: String,
    courseGroupNum: String,
    courseDoctor: String,
    courseCode: String
) {
    Column(
        modifier = Modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.Center
    ) {
        CourseDetailsRowNameAndGroup(
            courseName = courseName,
            courseGroupNum = courseGroupNum
        )
        Spacer(modifier = Modifier.height(height = 4.dp))
        CourseDetailsRowDoctorAndCode(
            courseDoctor = courseDoctor,
            courseCode = courseCode
        )
    }
}