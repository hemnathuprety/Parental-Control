package com.hemnath.parentalcontrol.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hemnath.parentalcontrol.database.model.AppScreenTime
import com.hemnath.parentalcontrol.database.model.AppScreenTimeDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppScreenViewModel @Inject constructor(private val dao: AppScreenTimeDao) : ViewModel() {

    fun saveAppTime(packageName: String, hrs: Int, mins: Int) {
        viewModelScope.launch {
            val dbData = dao.getAppScreenTimeByPackage(packageName)
            val data = AppScreenTime(packageName, hrs, mins)
            if (dbData?.packageName != null) {
                data.sid = dbData.sid
                dao.updateAppScreenTime(data)
            } else {
                dao.insertAppScreenTime(data)
            }
        }
    }

    fun getAppTimeList() {
        viewModelScope.launch {
            val list = dao.getAppScreenTimes()
            Log.d("TAG", "saveAppTime: ${list.size}}")
        }
    }
}