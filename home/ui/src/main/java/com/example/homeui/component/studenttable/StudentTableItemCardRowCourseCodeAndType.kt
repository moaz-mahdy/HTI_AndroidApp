package com.example.homeui.component.studenttable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun StudentTableItemCardRowCourseCodeAndType(
    courseCode: String,
    type: String
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = courseCode,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.body1,
            color = Color(0xff495057)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = type,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.body1,
            color = Color.White
        )
    }
}

@Preview
@Composable
private fun StudentTableItemCardRowCourseCodeAndTypePreview() {
    StudentTableItemCardRowCourseCodeAndType("IM423", "lecture")
}