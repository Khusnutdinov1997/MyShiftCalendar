package com.example.myshiftcalendar.domain.model

import java.time.LocalTime

data class ShiftSettings(
    val dayStartTime: LocalTime = LocalTime.of(7,0),
    val dayEndTime: LocalTime = LocalTime.of(19,0),
    val nightStartTime: LocalTime = LocalTime.of(19,0),
    val nightEndTime: LocalTime = LocalTime.of(7,0)
)
