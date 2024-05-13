package com.example.servicesui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.servicesui.screen.componante.ServicesContent

@Composable
fun ServicesScreen(navController: NavHostController) {
    ServicesContent {
        navController.navigate(route = "AllCoursesScreen") {
            popUpTo("ServicesScreen") {
                inclusive = true
            }
        }
    }
}