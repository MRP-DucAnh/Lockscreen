package com.afica.mediationsound.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.afica.mediationsound.data.database.dao.WifiDao
import com.afica.mediationsound.domain.layer.WifiModel


@Database(entities = arrayOf(WifiModel::class), version = 1, exportSchema = true)


abstract class AppDatabase : RoomDatabase() {
    companion object {
        const val DATABASE_NAME = "WifiPasswordShow"
    }

    abstract fun wifiDao(): WifiDao

}