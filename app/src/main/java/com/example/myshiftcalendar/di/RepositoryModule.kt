package com.example.myshiftcalendar.di

import com.example.myshiftcalendar.data.repository.SettingsRepositoryImpl
import com.example.myshiftcalendar.data.repository.ShiftRepositoryImpl
import com.example.myshiftcalendar.domain.repository.SettingsRepository
import com.example.myshiftcalendar.domain.repository.ShiftRepository
import com.example.myshiftcalendar.domain.usecase.CalculateMonthStatsUseCase
import com.example.myshiftcalendar.domain.usecase.GenerateScheduleUseCase
import com.example.myshiftcalendar.domain.usecase.SaveOrUpdateShiftUseCase
import com.example.myshiftcalendar.domain.usecase.UseCases
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindsShiftRepository(
        shiftRepositoryImpl: ShiftRepositoryImpl
    ): ShiftRepository

    @Binds
    @Singleton
    abstract fun bindsSettingsRepository(
        settingsRepositoryImpl: SettingsRepositoryImpl
    ): SettingsRepository
}