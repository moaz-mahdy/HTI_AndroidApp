package com.example.homeui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.coreui.componet.AppTopBar
import com.example.coreui.viewmodel.StudentViewModel
import com.example.domain.models.StudentResponse
import com.example.domain.utils.Constants
import com.example.domain.utils.ResponseState
import com.example.homeui.component.studentdetails.GetStudentData
import com.example.homeui.component.studentdetails.StudentDetailsSection
import com.example.homeui.component.studenttable.CourseItemInStudentTable
import com.example.homeui.component.studenttable.StudentTableAppBar
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar

@Composable
fun HomeContent(
    viewModel: StudentViewModel = hiltViewModel()
) {
    val student by viewModel.student.collectAsState()

    val startTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 9)
        set(Calendar.MINUTE, 0)
    }.time

    val endTime = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 18)
        set(Calendar.MINUTE, 0)
    }.time

    LaunchedEffect(Unit) {
        viewModel.getStudent(Constants.userId!!)
    }

    val coroutineScope = rememberCoroutineScope()
    SideEffect {
        if (student == null) {
            coroutineScope.launch {
                delay(1000)
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppTopBar(title = "Home")
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(12.dp))
                GetStudentData(student = student)
                Spacer(modifier = Modifier.height(12.dp))
                StudentTableAppBar()
                CourseItemInStudentTable(
                    startTime = startTime,
                    endTime = endTime,
                    courseName = "Operation research",
                    type = "Lecture",
                    courseCode = "IM423",
                    room = "Room:216"
                )
            }
        }
    }
}