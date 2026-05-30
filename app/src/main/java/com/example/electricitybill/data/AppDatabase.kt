package com.example.electricitybill.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.electricitybill.model.MeterReading

@Database(entities = [MeterReading::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun readingDao(): ReadingDao
}