package com.example.myshiftcalendar.presentation.calendar.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

@Composable
fun DayCell(
    day: Int?,
    modifier: Modifier = Modifier,
){
    Box(
        modifier = modifier.fillMaxHeight()
    ){
        if (day !=null){
            Text(
                text = day.toString(),
                color = Color.White,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}