package com.hemnath.parentalcontrol.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
class AppScreenTime(
    var packageName: String,
    var hrs: Int,
    var mins: Int,
) {
    @PrimaryKey(autoGenerate = true)
    var sid: Int = 0
}
