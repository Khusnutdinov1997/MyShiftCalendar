package com.example.myshiftcalendar.domain.usecase

import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftNotFoundException
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import java.time.LocalDate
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

        val record = Shift.create(
            id = id,
            date = date,
            startTime = startTime,
            endTime = endTime,
            type = type,
            isExtra = isExtra
        )
        if (record.id == 0L) {
            shiftRepository.createShift(record)
        } else {
            val updated = shiftRepository.updateShift(record)
            if (!updated) {
                throw ShiftNotFoundException(record.id)
            }
        }
    }
}