package com.example.myshiftcalendar.presentation.calendar

import com.example.myshiftcalendar.domain.model.MonthStats
import com.example.myshiftcalendar.domain.model.Shift
import java.time.YearMonth

data class CalendarUiState(
    val currentMonth: YearMonth = YearMonth.now(),
    val shifts: List<Shift> = emptyList(),
    val monthStats: MonthStats = MonthStats(),
    val isLoading: Boolean = false
)
