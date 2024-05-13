package com.example.mycoursesui.screen.componante

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.domain.utils.Constants
import com.example.mycoursesui.screen.viewmodel.MyCoursesViewModel

@Composable
fun CoursesLazyColumn(
    viewModel: MyCoursesViewModel = hiltViewModel()
) {

    val coursesState by viewModel.courses.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getAllCourses(Constants.userId!!)
    }

    when {
        coursesState.isLoading -> {
            CircularProgressIndicator(modifier = Modifier.size(30.dp))
        }

        coursesState.error.isNotEmpty() -> {
            Text(
                text = coursesState.error,
                fontSize = 35.sp,
                color = Color.Black
            )
        }

        else -> {
            val coursesList = coursesState.courses
            LazyColumn {
                items(coursesList?.size!!) { index ->
                    CourseCard(
                        courseName = coursesList[index].name ?: "Unknown",
                        courseGroupNum = coursesList[index].groupNumber.toString(),
                        courseDoctor = "Dr: ${coursesList[index].doctorName}",
                        courseCode = coursesList[index].courseCode ?: "Unknown"
                    )
                }
            }
        }
    }
}