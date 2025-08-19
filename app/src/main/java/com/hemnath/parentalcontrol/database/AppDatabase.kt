package com.hemnath.parentalcontrol.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hemnath.parentalcontrol.database.model.AppScreenTime
import com.hemnath.parentalcontrol.database.model.AppScreenTimeDao

@Database(entities = [AppScreenTime::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userScreenTimeModel(): AppScreenTimeDao
}
