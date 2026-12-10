package com.example.myshiftcalendar.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.util.TABLE_SHIFT
import java.time.LocalDateTime

@Entity(tableName = TABLE_SHIFT)
data class ShiftEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startDateTime: LocalDateTime,
    val endDateTime: LocalDateTime,
    val type: ShiftType,
    val isExtra: Boolean = false
)