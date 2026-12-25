package com.example.myshiftcalendar.data.repository

import com.example.myshiftcalendar.data.local.ShiftDao
import com.example.myshiftcalendar.data.mappers.toDomain
import com.example.myshiftcalendar.data.mappers.toEntity
import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject

class ShiftRepositoryImpl @Inject constructor(
    private val shiftDao: ShiftDao
) : ShiftRepository {

    override suspend fun replaceSchedule(
        start: LocalDateTime,
        endExclusive: LocalDateTime,
        shifts: List<Shift>,
        overwriteExtra: Boolean
    ) {
        shiftDao.replaceSchedule(
            rangeStart = start,
            rangeEnd = endExclusive,
            shifts = shifts.map { it.toEntity() },
            overwriteExtra = overwriteExtra
        )
    }

    override fun getShiftsInRange(
        start: LocalDateTime,
        end: LocalDateTime
    ): Flow<List<Shift>> {
        return shiftDao.getShiftsInRange(start, end).map {
            entities -> entities.map { it.toDomain() }
        }
    }
    override suspend fun createShift(shift: Shift): Long {
        require(shift.id == 0L)
        return shiftDao.insertShift(shift.toEntity())
    }

    override suspend fun updateShift(shift: Shift): Boolean {
        require(shift.id > 0L)
        return shiftDao.updateShift(shift.toEntity()) > 0
    }

    override suspend fun insertShifts(shifts: List<Shift>) {
        shiftDao.insertShifts(shifts.map { it.toEntity() } )
    }

    override suspend fun deleteShift(shift: Shift) {
        shiftDao.deleteShift(shift.toEntity())
    }

    override suspend fun deleteShiftsInRange(
        start: LocalDateTime,
        end: LocalDateTime,
        onlyMain: Boolean
    ) {
        if (onlyMain) {
            shiftDao.deleteMainShiftsInRange(start, end)
        } else {
            shiftDao.deleteAllShiftsInRange(start, end)
        }
    }

    override suspend fun hasOverlappingShift(
        start: LocalDateTime,
        end: LocalDateTime,
        excludeId: Long
    ): Boolean {
        return shiftDao.hasOverlappingShift(start, end, excludeId)
    }

}