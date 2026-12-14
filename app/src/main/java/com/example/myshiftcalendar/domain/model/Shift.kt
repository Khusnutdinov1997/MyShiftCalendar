package com.example.myshiftcalendar.domain.model

import java.time.LocalDateTime

data class Shift(
    val id: Long = 0,
    val startDateTime: LocalDateTime,
    val endDateTime: LocalDateTime,
    val type: ShiftType,
    val isExtra: Boolean = false,

)

