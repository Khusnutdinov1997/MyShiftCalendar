package com.example.myshiftcalendar.domain.repository

import com.example.myshiftcalendar.domain.model.Shift
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

interface ShiftRepository {

    suspend fun replaceSchedule(
        start: LocalDateTime,
        endExclusive: LocalDateTime,
        shifts: List<Shift>,
        overwriteExtra: Boolean
    )

    suspend fun createShift(shift: Shift): Long
    suspend fun updateShift(shift: Shift): Boolean
    fun getShiftsInRange(start: LocalDateTime, end: LocalDateTime): Flow<List<Shift>>
    suspend fun insertShifts(shifts: List<Shift>)
    suspend fun deleteShift(shift: Shift)
    suspend fun deleteShiftsInRange(
        start: LocalDateTime,
        end: LocalDateTime,
        onlyMain: Boolean = true
    )

    suspend fun hasOverlappingShift(
        start: LocalDateTime,
        end: LocalDateTime,
        excludeId: Long = 0L
    ): Boolean
}