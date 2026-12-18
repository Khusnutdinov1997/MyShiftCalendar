package com.example.myshiftcalendar.domain.usecase

import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

class SaveOrUpdateShiftUseCase @Inject constructor(
    private val shiftRepository: ShiftRepository
) {
    suspend operator fun invoke(
        id: Long = 0L,
        date: LocalDate,
        startTime: LocalTime,
        endTime: LocalTime,
        type: ShiftType,
        isExtra: Boolean = false
    ) {
        val startDateTime = LocalDateTime.of(date, startTime)
        val endDate = if (!endTime.isAfter(startTime)) date.plusDays(1) else date
        val endDateTime = LocalDateTime.of(endDate, endTime)

        val record = Shift(
            startDateTime = startDateTime,
            endDateTime = endDateTime,
            type = type,
            id = id,
            isExtra = isExtra
        )
        shiftRepository.insertShift(record)
    }
}