package com.example.myshiftcalendar.presentation.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.myshiftcalendar.presentation.calendar.components.CalendarGrid
import com.example.myshiftcalendar.presentation.calendar.components.MonthHeader

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: CalendarViewModel = hiltViewModel()
){
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier
            .background(Color(0xFF1E1E22))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "CALENDAR",
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
        )
        MonthHeader(
            currentMonth = uiState.value.currentMonth,
            onPrevClick = {viewModel.prevMonth()},
            onNextClick = {viewModel.nextMonth()}
        )
        Spacer(modifier = Modifier.height(16.dp))
        CalendarGrid(
            modifier = Modifier.weight(1f),
            currentMonth = uiState.value.currentMonth
        )
    }
}