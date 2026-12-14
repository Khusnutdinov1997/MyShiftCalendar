package com.example.myshiftcalendar.domain.repository

import com.example.myshiftcalendar.domain.model.ShiftSettings
import kotlinx.coroutines.flow.Flow
import java.time.LocalTime

interface SettingsRepository {
    val settingsFlow: Flow<ShiftSettings>
    suspend fun updateDayTime(start: LocalTime, end: LocalTime)
    suspend fun updateNightTime(start: LocalTime, end: LocalTime)
}