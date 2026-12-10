package com.example.myshiftcalendar.domain.repository

import com.example.myshiftcalendar.domain.model.Shift
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

interface ShiftRepository {
    fun getShiftsInRange(start: LocalDateTime, end: LocalDateTime): Flow<List<Shift>>
    suspend fun insertShift(shift: Shift)
    suspend fun insertShifts(shifts: List<Shift>)
    suspend fun deleteShift(shift: Shift)
    suspend fun deleteShiftsInRange(start: LocalDateTime, end: LocalDateTime, onlyMain: Boolean = true)
}