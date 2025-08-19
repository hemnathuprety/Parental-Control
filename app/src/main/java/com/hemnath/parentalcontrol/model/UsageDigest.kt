package com.hemnath.parentalcontrol.model

import android.content.Context
import android.util.Log
import com.hemnath.parentalcontrol.helper.SerializableToJson
import org.json.JSONArray
import org.json.JSONObject

@Suppress("LiftReturnOrAssignment")
data class UsageDigest(
    val date: String,
    val summaries: List<UsageSummary>,
    val totalTime: Long,
    val unlockCount: Int
) : SerializableToJson {
    override fun toJson(): JSONObject {
        val summaryList = JSONArray()
        for (i in summaries) {
            summaryList.put(i.toJson())
        }
        return JSONObject()
            .put("date", date)
            .put("totalTime", totalTime)
            .put("unlockCount", unlockCount)
            .put("summaryList", summaryList)
    }

    companion object {
        const val TAG = "UsageDigest"

        fun fromJson(json: JSONObject): UsageDigest {
            val summary = arrayListOf<UsageSummary>()
            val summaryJson = json.getJSONArray("summaryList")
            for (i in 0..(summaryJson.length() - 1)) {
                val item = summaryJson.getJSONObject(i)
                try {
                    summary.add(UsageSummary.fromJson(item))
                } catch (e: Exception) {
                    Log.d(TAG, "fromJson failed: i = $i")
                }
            }
            return UsageDigest(
                json.getString("date"),
                summary,
                json.getLong("totalTime"),
                json.getInt("unlockCount")
            )
        }

        fun load(context: Context, days: List<String>): List<UsageDigest> {
            return days.map { load(context, it) }
        }

        fun load(context: Context, day: String): UsageDigest {
            return UsageDigest("", arrayListOf(), System.currentTimeMillis(), 1)
        }

        private fun save(context: Context, digest: UsageDigest) {
            val prefEdit = context.getSharedPreferences(TAG, Context.MODE_PRIVATE).edit()
            prefEdit.putString(digest.date, digest.toJson().toString())
            prefEdit.apply()
        }
    }
}
