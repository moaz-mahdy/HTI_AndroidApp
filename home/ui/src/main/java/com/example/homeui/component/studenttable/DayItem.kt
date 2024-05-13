package com.example.homeui.component.studenttable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DayItem(
    day: String,
    isSelected: Boolean,
    onDaySelected: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .width(90.dp)
            .height(50.dp)
            .padding(vertical = 4.dp, horizontal = 3.dp)
            .background(if (isSelected) Color.Blue else Color(0xff999999), shape = CircleShape)
            .clickable { onDaySelected(day) },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        Text(
            text = day,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}