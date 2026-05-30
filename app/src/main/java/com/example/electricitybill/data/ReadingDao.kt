package com.example.electricitybill.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.electricitybill.model.MeterReading
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadingDao {
    @Query("SELECT * FROM readings WHERE serviceNumber = :serviceNo ORDER BY timestamp DESC LIMIT 3")
    fun getLastThreeReadings(serviceNo: String): Flow<List<MeterReading>>

    @Query("SELECT * FROM readings WHERE serviceNumber = :serviceNo ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestReading(serviceNo: String): MeterReading?

    @Insert
    suspend fun insertReading(reading: MeterReading)
}