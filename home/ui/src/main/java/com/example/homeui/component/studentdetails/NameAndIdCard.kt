package com.example.homeui.component.studentdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NameAndIdCard(
    name: String,
    id: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(105.dp)
            .shadow(elevation = 12.dp)
            .background(
                color = Color(0xffEEF0F4),
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xff828282),
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = "ID: $id",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xff828282),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}