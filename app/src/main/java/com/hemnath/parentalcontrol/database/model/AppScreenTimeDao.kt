package com.hemnath.parentalcontrol.database.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface AppScreenTimeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppScreenTime(userInfo: AppScreenTime)

    @Update(entity = AppScreenTime::class)
    fun updateAppScreenTime(appScreenTime: AppScreenTime)

    @Query("DELETE FROM appscreentime WHERE sid LIKE :uid")
    suspend fun deleteAppScreenTime(uid: String)

    @Query("SELECT * FROM appscreentime WHERE packageName LIKE :packageName")
    suspend fun getAppScreenTimeByPackage(packageName: String): AppScreenTime?

    @Query("SELECT * FROM appscreentime ORDER BY sid DESC LIMIT 10")
    suspend fun getAppScreenTimes(): List<AppScreenTime>

    @Query("DELETE FROM appscreentime")
    suspend fun nukeTable()

    @Query("SELECT COUNT(sid) FROM appscreentime")
    suspend fun getTotalCount(): Int
}