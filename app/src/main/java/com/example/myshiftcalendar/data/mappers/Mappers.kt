package com.example.myshiftcalendar.data.mappers

import com.example.myshiftcalendar.data.local.ShiftEntity
import com.example.myshiftcalendar.domain.model.Shift

fun ShiftEntity.toDomain(): Shift {
    return Shift(
        id = id,
        startDateTime = startDateTime,
        endDateTime = endDateTime,
        type = type,
        isExtra = isExtra
    )
}

fun Shift.toEntity(): ShiftEntity{
    return ShiftEntity(
        id =id,
        startDateTime = startDateTime,
        endDateTime = endDateTime,
        type = type,
        isExtra = isExtra
    )
}