package com.example.myshiftcalendar.domain.model

class ShiftNotFoundException(
    id: Long
) : Exception("Смена с id=$id не найдена")