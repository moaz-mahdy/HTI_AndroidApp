package com.example.homeui.component.studenttable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StudentTableItemCardRowCourseNameAndRoom(
    courseName: String,
    room: String
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.padding(4.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = courseName,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.body1,
            color = Color.White
        )
        Spacer(modifier = Modifier.width(28.dp))
        Text(
            text = room,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.body1,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}