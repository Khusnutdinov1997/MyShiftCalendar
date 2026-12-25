package com.example.myshiftcalendar.domain.model

import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

data class Shift(
    val id: Long = 0,
    val startDateTime: LocalDateTime,
    val endDateTime: LocalDateTime,
    val type: ShiftType,
    val isExtra: Boolean = false
) {
    init {
        require(endDateTime.isAfter(startDateTime)) {
            "Окончание смены должно быть позже начала"
        }
    }

    val duration: Duration
        get() = Duration.between(startDateTime, endDateTime)

    fun overlaps(other: Shift): Boolean{
        return startDateTime < other.endDateTime && endDateTime > other.startDateTime
    }
    companion object {
        fun create(
            id: Long = 0,
            date: LocalDate,
            startTime: LocalTime,
            endTime: LocalTime,
            type: ShiftType,
            isExtra: Boolean = false
        ): Shift {
            require(startTime != endTime) {
                "время начала и окончания совпадают"
            }

            val endDate = if (endTime < startTime) {
                date.plusDays(1)
            } else {
                date
            }

            return Shift(
                id = id,
                startDateTime = date.atTime(startTime),
                endDateTime = endDate.atTime(endTime),
                type = type,
                isExtra = isExtra
            )
        }
    }
}

