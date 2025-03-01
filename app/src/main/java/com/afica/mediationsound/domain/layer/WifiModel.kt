package com.afica.mediationsound.domain.layer

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("wifi")
data class WifiModel(@PrimaryKey val createTime:Long= System.currentTimeMillis())
