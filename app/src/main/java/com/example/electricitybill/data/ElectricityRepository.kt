package com.example.electricitybill.data

import com.example.electricitybill.constants.AppConstants
import com.example.electricitybill.model.MeterReading

class ElectricityRepository(private val dao: ReadingDao) {
    fun getHistory(serviceNo: String) = dao.getLastThreeReadings(serviceNo)
    suspend fun getLatest(serviceNo: String) = dao.getLatestReading(serviceNo)
    suspend fun saveReading(reading: MeterReading) = dao.insertReading(reading)

    // Algorithm to calculate cost based on configurable slabs [cite: 15, 57]
    fun calculateCost(units: Int): Double {
        var remainingUnits = units
        var totalCost = 0.0

        for (slab in AppConstants.SLAB_CONFIG) {
            if (remainingUnits <= 0) break

            val slabRange = if (slab.max == null) remainingUnits
            else (slab.max - slab.min + 1)

            val unitsInSlab = minOf(remainingUnits, slabRange)
            totalCost += unitsInSlab * slab.rate
            remainingUnits -= unitsInSlab
        }
        return totalCost
    }
}