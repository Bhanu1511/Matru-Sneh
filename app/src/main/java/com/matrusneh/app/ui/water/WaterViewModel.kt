package com.matrusneh.app.ui.water

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.WaterLog
import com.matrusneh.app.data.repository.WaterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class WaterViewModel @Inject constructor(
    private val repository: WaterRepository
) : ViewModel() {

    private val today: String
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    val targetGlasses = 8

    private val _glassesConsumed = MutableStateFlow(0)
    val glassesConsumed: StateFlow<Int> = _glassesConsumed

    val allWaterLogs: StateFlow<List<WaterLog>> = repository.getAllWaterLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        // Load today's water count from database
        viewModelScope.launch {
            repository.getWaterLogForDate(today).collect { log ->
                _glassesConsumed.value = log?.glasses ?: 0
            }
        }
    }

    fun addGlass() {
        if (_glassesConsumed.value < targetGlasses) {
            _glassesConsumed.value++
            saveToDatabase()
        }
    }

    fun removeGlass() {
        if (_glassesConsumed.value > 0) {
            _glassesConsumed.value--
            saveToDatabase()
        }
    }

    private fun saveToDatabase() {
        viewModelScope.launch {
            repository.saveWaterLog(
                WaterLog(
                    glasses = _glassesConsumed.value,
                    date = today,
                    loggedAt = System.currentTimeMillis()
                )
            )
        }
    }
}