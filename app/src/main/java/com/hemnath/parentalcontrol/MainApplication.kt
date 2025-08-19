package com.hemnath.parentalcontrol

import android.app.Application
import com.hemnath.parentalcontrol.helper.UsageStatsHelper
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        UsageStatsHelper.setup(applicationContext)
    }
}

