package com.example.myshiftcalendar.domain.usecase

import com.example.myshiftcalendar.domain.model.MonthStats
import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftType
import java.time.Duration
import java.time.YearMonth
import javax.inject.Inject

class CalculateMonthStatsUseCase @Inject constructor() {
    operator fun invoke(
        yearMonth: YearMonth,
        shifts: List<Shift>
    ): MonthStats {
        val monthStart = yearMonth.atDay(1).atStartOfDay()
        val monthEnd = yearMonth.plusMonths(1).atDay(1).atStartOfDay()

        var totalMinutes = 0L
        var mainMinutes = 0L
        var extraMinutes = 0L
        var dayShiftCount = 0
        var nightShiftCount = 0

        for (shift in shifts) {
            val effectiveStart = maxOf(shift.startDateTime, monthStart)
            val effectiveEnd = minOf(shift.endDateTime, monthEnd)
            if (effectiveStart.isBefore(effectiveEnd)){
                val minutes = Duration.between(effectiveStart, effectiveEnd).toMinutes()
                totalMinutes += minutes
                if (shift.isExtra){
                    extraMinutes += minutes
                }else{
                    mainMinutes += minutes
                }
                when(shift.type){
                    ShiftType.DAY -> dayShiftCount++
                    ShiftType.NIGHT -> nightShiftCount++
                }
            }
        }
        return MonthStats(
            totalHours = totalMinutes / 60.0,
            totalMainHours = mainMinutes / 60.0,
            totalPartTimeJobHours = extraMinutes / 60.0,
            dayShift = dayShiftCount,
            nightShift = nightShiftCount
        )
    }
}