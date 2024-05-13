package com.example.homeui.component.studentdetails

import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.domain.models.StudentResponse
import com.example.domain.utils.ResponseState

@Composable
fun GetStudentData(student: ResponseState<StudentResponse>?) {
    when (student) {
        is ResponseState.Loading -> CircularProgressIndicator(modifier = Modifier.height(340.dp))

        is ResponseState.Failed -> Text((student).e.message.toString())

        is ResponseState.Success -> StudentDetailsSection(
            name = student.data.name!!,
            id = student.data.studentId!!,
            department = student.data.department!!,
            gpa = student.data.gpa!!,
            credits = student.data.credits!!
        )

        null -> TODO()
    }
}