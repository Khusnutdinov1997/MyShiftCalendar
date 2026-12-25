package com.example.myshiftcalendar.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.myshiftcalendar.util.TABLE_SHIFT
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface ShiftDao {

    @Transaction
    suspend fun replaceSchedule(
        rangeStart: LocalDateTime,
        rangeEnd: LocalDateTime,
        shifts: List<ShiftEntity>,
        overwriteExtra: Boolean
    ) {
        if (overwriteExtra) {
            deleteAllShiftsInRange(rangeStart, rangeEnd)
        } else {
            deleteMainShiftsInRange(rangeStart, rangeEnd)
        }
        insertShifts(shifts)
    }

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertShift(shift: ShiftEntity): Long

    @Update
    suspend fun updateShift(shift: ShiftEntity): Int

    @Query("SELECT * FROM $TABLE_SHIFT WHERE endDateTime > :rangeStart AND startDateTime < :rangeEnd ORDER BY startDateTime ASC")
    fun getShiftsInRange(
        rangeStart: LocalDateTime,
        rangeEnd: LocalDateTime
    ): Flow<List<ShiftEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShifts(shifts: List<ShiftEntity>)

    @Delete
    suspend fun deleteShift(shift: ShiftEntity)

    @Query("DELETE FROM $TABLE_SHIFT WHERE startDateTime >= :rangeStart AND startDateTime < :rangeEnd AND isExtra = 0")
    suspend fun deleteMainShiftsInRange(rangeStart: LocalDateTime, rangeEnd: LocalDateTime)

    @Query("DELETE FROM $TABLE_SHIFT WHERE startDateTime >= :rangeStart AND startDateTime < :rangeEnd")
    suspend fun deleteAllShiftsInRange(rangeStart: LocalDateTime, rangeEnd: LocalDateTime)

    @Query(
        """
    SELECT EXISTS(
        SELECT 1
        FROM $TABLE_SHIFT
        WHERE startDateTime < :end
        AND endDateTime > :start
        AND id != :excludeId
    )
    """
    )
    suspend fun hasOverlappingShift(
        start: LocalDateTime,
        end: LocalDateTime,
        excludeId: Long
    ): Boolean
}