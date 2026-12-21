package com.example.myshiftcalendar.presentation.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myshiftcalendar.domain.model.Shift
import com.example.myshiftcalendar.domain.model.ShiftType
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import com.example.myshiftcalendar.domain.usecase.UseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val shiftRepository: ShiftRepository,
    private val useCases: UseCases
) : ViewModel() {
    private val _currentMonth = MutableStateFlow(YearMonth.now())

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<CalendarUiState> = _currentMonth.flatMapLatest { month ->
        shiftRepository
            .getShiftsInRange(
                month
                    .atDay(1)
                    .atStartOfDay(),
                month.plusMonths(1)
                    .atDay(1)
                    .atStartOfDay()
            )
            .map { shifts ->
                CalendarUiState(
                    currentMonth = month,
                    shifts = shifts,
                    monthStats = useCases.calculateMonthStatsUseCase(
                        yearMonth = month,
                        shifts = shifts
                    ),
                    isLoading = false
                )
            }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CalendarUiState(isLoading = true)
    )

    fun nextMonth() {
        _currentMonth.update { it.plusMonths(1) }
    }

    fun prevMonth() {
        _currentMonth.update { it.minusMonths(1) }
    }

    fun generateSchedule(
        anchorDayShiftDate: LocalDate,
        overwriteExtra: Boolean = false
    ) {
        viewModelScope.launch {
            useCases.generateScheduleUseCase(
                _currentMonth.value,
                anchorDayShiftDate,
                overwriteExtra
            )
        }
    }

    fun saveShift(
        id: Long = 0L,
        date: LocalDate,
        startTime: LocalTime,
        endTime: LocalTime,
        type: ShiftType,
        isExtra: Boolean = false
    ) {
        viewModelScope.launch {
            useCases.saveOrUpdateShiftUseCase(
                id = id,
                date = date,
                startTime = startTime,
                endTime = endTime,
                type = type,
                isExtra = isExtra
            )
        }
    }

    fun deleteShift(shift: Shift){
        viewModelScope.launch {
            shiftRepository.deleteShift(shift)
        }
    }
}