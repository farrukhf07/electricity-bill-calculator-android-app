package com.example.electricitybill.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.electricitybill.data.ElectricityRepository
import com.example.electricitybill.model.MeterReading
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainViewModel(private val repository: ElectricityRepository) : ViewModel() {
    var serviceNumber by mutableStateOf("")
    var currentReading by mutableStateOf("")
    var uiState = mutableStateOf<CalculationState>(CalculationState.Idle)

    fun onCalculate() {
        val readingInt = currentReading.toIntOrNull() ?: 0
        viewModelScope.launch {
            val lastReading = repository.getLatest(serviceNumber)

            // Validations [cite: 49, 51, 52]
            if (readingInt < (lastReading?.readingValue ?: 0)) {
                uiState.value = CalculationState.Error("New reading must be higher than previous.")
                return@launch
            }

            val consumption = readingInt - (lastReading?.readingValue ?: 0)
            val cost = repository.calculateCost(consumption)

            val history = repository.getHistory(serviceNumber).first()
            uiState.value = CalculationState.Success(consumption, cost, history)
        }
    }

    fun onSave(cost: Double, consumption: Int) {
        viewModelScope.launch {
            repository.saveReading(MeterReading(
                serviceNumber = serviceNumber,
                readingValue = currentReading.toInt(),
                consumption = consumption,
                totalCost = cost
            ))
            uiState.value = CalculationState.Idle // Reset screen [cite: 48]
        }
    }
}

sealed class CalculationState {
    object Idle : CalculationState()
    data class Success(val consumption: Int, val cost: Double, val history: List<MeterReading>) : CalculationState()
    data class Error(val message: String) : CalculationState()
}