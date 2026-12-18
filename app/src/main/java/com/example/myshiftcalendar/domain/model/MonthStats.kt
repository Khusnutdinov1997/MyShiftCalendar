package com.example.myshiftcalendar.domain.model

data class MonthStats(
    val totalHours: Double = 0.0,
    val totalMainHours: Double = 0.0,
    val totalPartTimeJobHours: Double = 0.0,
    val nightShift: Int = 0,
    val dayShift: Int = 0
)
