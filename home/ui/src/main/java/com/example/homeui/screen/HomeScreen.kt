package com.example.homeui.screen

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.coreui.viewmodel.StudentViewModel
import com.example.homeui.component.HomeContent
@Composable
fun HomeScreen(
    viewModel: StudentViewModel = hiltViewModel()
) {
    HomeContent(viewModel)
}