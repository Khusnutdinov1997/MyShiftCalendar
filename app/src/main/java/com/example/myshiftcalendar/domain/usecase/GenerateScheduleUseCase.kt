package com.example.myshiftcalendar.domain.usecase

import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.domain.repository.SettingsRepository
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit
import javax.inject.Inject

class GenerateScheduleUseCase @Inject constructor(
    private val shiftRepository: ShiftRepository,
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(
        yearMonth: YearMonth,
        anchorDayShiftDate: LocalDate,
        overwriteExtra: Boolean = false
    ) {
        val settings = settingsRepository.settingsFlow.first()
        val firstDay = yearMonth.atDay(1)
        val lastDay = yearMonth.atEndOfMonth()

        val generatedShifts = mutableListOf<Shift>()
        var currentDate = firstDay

        while (!currentDate.isAfter(lastDay)) {
            val daysDiff = ChronoUnit.DAYS.between(anchorDayShiftDate, currentDate)
            val cycleIndex = Math.floorMod(daysDiff, 4L).toInt()

            when (cycleIndex) {
                0 -> {
                    generatedShifts.add(
                        Shift.create(
                            date = currentDate,
                            startTime = settings.dayStartTime,
                            endTime = settings.dayEndTime,
                            type = ShiftType.DAY,
                            isExtra = false
                        )
                    )
                }

                1 -> {
                    generatedShifts.add(
                        Shift.create(
                            date = currentDate,
                            startTime = settings.nightStartTime,
                            endTime = settings.nightEndTime,
                            type = ShiftType.NIGHT,
                            isExtra = false
                        )
                    )
                }
            }
            currentDate = currentDate.plusDays(1)
        }
        shiftRepository.replaceSchedule(
            start = firstDay.atStartOfDay(),
            endExclusive = yearMonth.plusMonths(1).atDay(1).atStartOfDay(),
            shifts = generatedShifts,
            overwriteExtra = overwriteExtra
        )
    }
}