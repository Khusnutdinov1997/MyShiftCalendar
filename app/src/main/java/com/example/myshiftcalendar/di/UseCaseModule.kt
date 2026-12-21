package com.example.myshiftcalendar.di

import com.example.myshiftcalendar.domain.repository.SettingsRepository
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import com.example.myshiftcalendar.domain.usecase.CalculateMonthStatsUseCase
import com.example.myshiftcalendar.domain.usecase.GenerateScheduleUseCase
import com.example.myshiftcalendar.domain.usecase.SaveOrUpdateShiftUseCase
import com.example.myshiftcalendar.domain.usecase.UseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideUseCase(
        shiftRepository: ShiftRepository,
        settingsRepository: SettingsRepository,
    ): UseCases {
        return UseCases(
            calculateMonthStatsUseCase = CalculateMonthStatsUseCase(),
            generateScheduleUseCase = GenerateScheduleUseCase(
                shiftRepository = shiftRepository,
                settingsRepository = settingsRepository
            ),
            saveOrUpdateShiftUseCase = SaveOrUpdateShiftUseCase(
                shiftRepository = shiftRepository
            )
        )
    }
}