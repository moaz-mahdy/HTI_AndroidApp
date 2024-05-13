package com.example.servicesui.courses

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.coreui.componet.AppTopBar
import com.example.servicesui.courses.content.CourseItemCard
import com.example.servicesui.courses.viewmodel.AllCoursesViewModel

@Composable
fun AllCoursesScreen(
    viewModel: AllCoursesViewModel = hiltViewModel()
) {
    val coursesState by viewModel.courses.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getAllCourses()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppTopBar(title = "Courses")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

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
                            CourseItemCard(
                                courseName = coursesList[index].name ?: "Unknown"
                            )
                        }
                    }
                }
            }
        }
    }
}