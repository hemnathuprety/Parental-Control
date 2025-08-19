package com.hemnath.parentalcontrol.database.di

import android.content.Context
import androidx.room.Room
import com.hemnath.parentalcontrol.database.AppDatabase
import com.hemnath.parentalcontrol.database.model.AppScreenTimeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext appContext: Context): AppDatabase {
        return Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            "app_screen_timer"
        ).build()
    }

    @Provides
    fun provideScreenTimeModelDao(appDatabase: AppDatabase): AppScreenTimeDao {
        return appDatabase.userScreenTimeModel()
    }
}