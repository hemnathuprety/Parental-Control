package com.hemnath.parentalcontrol.helper

import android.app.usage.UsageStats
import android.app.usage.UsageStatsManager
import android.content.Context
import android.os.Build
import com.hemnath.parentalcontrol.model.UsageRecord
import java.lang.ref.WeakReference
import java.util.Calendar


object UsageStatsHelper {
    data class Result(
        val records: List<UsageRecord> = listOf()
    )

    private var context: WeakReference<Context>? = null

    fun setup(c: Context) {
        context = WeakReference(c)
    }

    const val HOUR_24 = 1000 * 60 * 60 * 24L

    private fun getLatestEvent(
        beginTime: Long,
        endTime: Long
    ): Result {
        val context = context?.get() ?: return Result(records = listOf())
        val records = arrayListOf<UsageRecord>()
        val usageStatsManager =
            context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager

        val lUsageStatsMap: Map<String, UsageStats> =
            usageStatsManager.queryAndAggregateUsageStats(beginTime, endTime)

        lUsageStatsMap.forEach {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                if (it.value.totalTimeInForeground > 0) {
                    records.add(
                        UsageRecord(
                            it.value.packageName,
                            System.currentTimeMillis(),
                            it.value.totalTimeInForeground
                        )
                    )
                }
            }
        }

        return Result(records)
    }

    fun queryIntervalUsage(duration: Long): List<UsageRecord> {
        val currentTime = System.currentTimeMillis()
        val startTime = currentTime - duration
        val result = getLatestEvent(startTime, currentTime)
        return result.records
    }

    fun getTodayUsageTime(): Long {
        val records = queryTodayUsage()
        return records.sumOf { it.duration }
    }

    fun queryTodayUsage(): List<UsageRecord> {
        val c: Calendar = Calendar.getInstance()
        c.set(Calendar.HOUR_OF_DAY, 0)
        c.set(Calendar.MINUTE, 0)
        c.set(Calendar.SECOND, 0)
        val d1 = c.timeInMillis
        val result = getLatestEvent(d1, System.currentTimeMillis())
        return result.records
    }

    fun query24hUsage(): List<UsageRecord> {
        return queryIntervalUsage(HOUR_24).filter { it.starTime >= System.currentTimeMillis() - HOUR_24 }
    }
}
