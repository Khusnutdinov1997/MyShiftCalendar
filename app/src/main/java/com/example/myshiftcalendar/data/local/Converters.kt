package com.example.myshiftcalendar.data.local

import androidx.room.TypeConverter
import com.example.myshiftcalendar.domain.model.ShiftType
import java.time.LocalDateTime

class Converters {
    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): String?{
        return value?.toString()
    }

    @TypeConverter
    fun fromString(value: String?): LocalDateTime?{
        return value?.let{ LocalDateTime.parse(it) }
    }

    @TypeConverter
    fun fromEnum(value: ShiftType?): String?{
        return value?.name
    }

    @TypeConverter
    fun toShiftType(value: String?): ShiftType?{
        return value?.let { ShiftType.valueOf(it) }
    }
}