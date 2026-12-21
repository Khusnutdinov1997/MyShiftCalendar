package com.example.myshiftcalendar.domain.usecase

data class UseCases(
    val calculateMonthStatsUseCase: CalculateMonthStatsUseCase,
    val generateScheduleUseCase: GenerateScheduleUseCase,
    val saveOrUpdateShiftUseCase: SaveOrUpdateShiftUseCase
)
