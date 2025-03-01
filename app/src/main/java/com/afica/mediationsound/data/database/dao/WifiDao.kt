package com.afica.mediationsound.data.database.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.afica.mediationsound.domain.layer.WifiModel

@Dao
interface WifiDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(wifiModel: WifiModel): Long

    @Query("select * from wifi order by createTime ASC")
    fun getListWifi(): LiveData<List<WifiModel>>

    @Delete
    fun delete(wifiModel: WifiModel): Int
}