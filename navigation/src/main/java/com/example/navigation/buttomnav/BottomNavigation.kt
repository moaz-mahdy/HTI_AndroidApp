package com.example.navigation.buttomnav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius

@Composable
fun BottomNavigation(
    navController: NavController
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.MyCourses,
        BottomNavItem.Services,
    )

    // Initialize the currentSelectedItem to the first item
    var currentSelectedItem by remember { mutableStateOf(items.first()) }

    BottomNavigation(
        backgroundColor = Color.White,
    ) {

        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        items.forEach { item ->
            BottomNavigationItem(
                icon = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(color = if (currentSelectedItem == item) Color(0xff6E8CCB) else Color.White, shape = RoundedCornerShape(12.dp))
                            .width(if (currentSelectedItem == item) 100.dp else 35.dp)
                            .height(35.dp)
                            .padding(4.dp)
                    ) {
                        Icon(
                            painterResource(id = item.icon),
                            contentDescription = item.title,
                            modifier = Modifier.size(35.dp)
                        )
                        if (currentSelectedItem == item) {
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = item.title,
                                fontSize = 10.sp
                            )
                        }
                    }
                },
                label = { },
                selected = currentRoute == item.route,
                onClick = {
                    // Update the currentSelectedItem
                    currentSelectedItem = item
                    navController.navigate(item.route) {
                        navController.graph.startDestinationRoute?.let { route ->
                            popUpTo(route) {
                                navController.popBackStack(
                                    route = "HomeScreen",
                                    inclusive = false
                                )
                            }
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}