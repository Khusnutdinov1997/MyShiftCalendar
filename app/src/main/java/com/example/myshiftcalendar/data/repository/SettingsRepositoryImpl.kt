package com.example.myshiftcalendar.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.myshiftcalendar.domain.model.ShiftSettings
import com.example.myshiftcalendar.domain.repository.SettingsRepository
import com.example.myshiftcalendar.util.SHIFT_SETTINGS
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.time.LocalTime
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = SHIFT_SETTINGS)

class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context // аннотация предоставляет контекст всего приложения
) : SettingsRepository {

    private companion object {
        val DAY_START_KEY = stringPreferencesKey("day_start")
        val DAY_END_KEY = stringPreferencesKey("day_end")
        val NIGHT_START_KEY = stringPreferencesKey("night_start")
        val NIGHT_END_KEY = stringPreferencesKey("night_end")
    }

    override val settingsFlow: Flow<ShiftSettings> = context.dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                ShiftSettings(
                    dayStartTime = preferences[DAY_START_KEY]?.let { LocalTime.parse(it) }
                        ?: LocalTime.of(7, 0),
                    dayEndTime = preferences[DAY_END_KEY]?.let { LocalTime.parse(it) }
                        ?: LocalTime.of(19, 0),
                    nightStartTime = preferences[NIGHT_START_KEY]?.let { LocalTime.parse(it) }
                        ?: LocalTime.of(19, 0),
                    nightEndTime = preferences[NIGHT_END_KEY]?.let { LocalTime.parse(it) }
                        ?: LocalTime.of(7, 0)
                )
            }


    override suspend fun updateDayTime(start: LocalTime, end: LocalTime) {
        context.dataStore.edit { preferences ->
            preferences[DAY_START_KEY] = start.toString()
            preferences[DAY_END_KEY] = end.toString()
        }
    }

    override suspend fun updateNightTime(start: LocalTime, end: LocalTime) {
        context.dataStore.edit { preferences ->
            preferences[NIGHT_START_KEY] = start.toString()
            preferences[NIGHT_END_KEY] = end.toString()
        }
    }
}