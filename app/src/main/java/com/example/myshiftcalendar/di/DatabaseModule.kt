package com.example.myshiftcalendar.di

import android.content.Context
import androidx.room.Room
import com.example.myshiftcalendar.data.local.AppDatabase
import com.example.myshiftcalendar.data.local.ShiftDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase{
        return Room.databaseBuilder(
            context = context,
            klass = AppDatabase::class.java,
            name = "app_database.db"
        ).build()
    }

    @Provides
    fun providesShiftDao(db: AppDatabase): ShiftDao{
        return db.shiftDao()
    }
}