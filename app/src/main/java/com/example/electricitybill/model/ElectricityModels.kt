package com.example.electricitybill.model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class Slab(
    val min: Int,
    val max: Int?, // Null means no upper limit
    val rate: Double
)

@Entity(tableName = "readings")
data class MeterReading(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val serviceNumber: String,
    val readingValue: Int,
    val consumption: Int,
    val totalCost: Double,
    val timestamp: Long = System.currentTimeMillis()
)