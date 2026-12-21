package com.example.myshiftcalendar.presentation.calendar

import com.example.myshiftcalendar.domain.repository.ShiftRepository
import com.example.myshiftcalendar.domain.usecase.GenerateScheduleUseCase
import javax.inject.Inject

class CalendarViewModel @Inject constructor(
    private val shiftRepository: ShiftRepository,
    private val generateScheduleUseCase: GenerateScheduleUseCase
) {
}