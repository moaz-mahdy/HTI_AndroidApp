package com.example.homeui.component.studentdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StudentDetailsSection(
    name: String,
    id: Int,
    department: String,
    gpa: Float,
    credits: Int
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        NameAndIdCard(
            name = name,
            id = id
        )
        Spacer(modifier = Modifier.height(18.dp))
        DepartmentAndGpaAndCredits(
            department = department,
            gpa = gpa,
            credits = credits
        )
    }
}