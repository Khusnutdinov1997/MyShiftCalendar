package com.example.myshiftcalendar.domain.usecase

import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.domain.repository.SettingsRepository
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.LocalDateTime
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

        shiftRepository.deleteShiftsInRange(
            start = firstDay.atStartOfDay(),
            end = yearMonth.plusMonths(1)
                .atDay(1)
                .atStartOfDay(),
            onlyMain = !overwriteExtra
        )
        val generatedShifts = mutableListOf<Shift>()
        var currentDate = firstDay

        while (!currentDate.isAfter(lastDay)) {
            val daysDiff = ChronoUnit.DAYS.between(anchorDayShiftDate, currentDate)
            val cycleIndex = Math.floorMod(daysDiff, 4L).toInt()

            when (cycleIndex) {
                0 -> {
                    generatedShifts.add(
                        Shift(
                            type = ShiftType.DAY,
                            startDateTime = LocalDateTime.of(currentDate, settings.dayStartTime),
                            endDateTime = LocalDateTime.of(currentDate, settings.dayEndTime),
                            isExtra = false
                        )
                    )
                }

                1 -> {
                    val endDate = if (!settings.nightEndTime.isAfter(settings.dayStartTime)) {
                        currentDate.plusDays(1)
                    }else{
                        currentDate
                    }
                    generatedShifts.add(
                        Shift(
                            type = ShiftType.NIGHT,
                            startDateTime = LocalDateTime.of(currentDate, settings.dayStartTime),
                            endDateTime = LocalDateTime.of(currentDate, settings.nightEndTime),
                            isExtra = false
                        )
                    )
                }
            }
            currentDate = currentDate.plusDays(1)
        }
        shiftRepository.insertShifts(generatedShifts)
    }
}