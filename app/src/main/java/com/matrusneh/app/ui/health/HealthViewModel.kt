package com.matrusneh.app.ui.health

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.BpLog
import com.matrusneh.app.data.database.WeightLog
import com.matrusneh.app.data.repository.BpRepository
import com.matrusneh.app.data.repository.WeightRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HealthViewModel @Inject constructor(
    private val weightRepository: WeightRepository,
    private val bpRepository: BpRepository
) : ViewModel() {

    val weightLogs: StateFlow<List<WeightLog>> = weightRepository.getAllWeightLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bpLogs: StateFlow<List<BpLog>> = bpRepository.getAllBpLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Weight dialog
    private val _showWeightDialog = MutableStateFlow(false)
    val showWeightDialog: StateFlow<Boolean> = _showWeightDialog

    private val _weightInput = MutableStateFlow("")
    val weightInput: StateFlow<String> = _weightInput

    // BP dialog
    private val _showBpDialog = MutableStateFlow(false)
    val showBpDialog: StateFlow<Boolean> = _showBpDialog

    private val _systolicInput = MutableStateFlow("")
    val systolicInput: StateFlow<String> = _systolicInput

    private val _diastolicInput = MutableStateFlow("")
    val diastolicInput: StateFlow<String> = _diastolicInput

    fun openWeightDialog() { _showWeightDialog.value = true }
    fun closeWeightDialog() {
        _showWeightDialog.value = false
        _weightInput.value = ""
    }

    fun onWeightChange(v: String) { _weightInput.value = v }

    fun saveWeight() {
        val w = _weightInput.value.toFloatOrNull() ?: return
        viewModelScope.launch {
            weightRepository.insertWeight(WeightLog(weightKg = w))
            closeWeightDialog()
        }
    }

    fun deleteWeight(log: WeightLog) {
        viewModelScope.launch { weightRepository.deleteWeight(log) }
    }

    fun openBpDialog() { _showBpDialog.value = true }
    fun closeBpDialog() {
        _showBpDialog.value = false
        _systolicInput.value = ""
        _diastolicInput.value = ""
    }

    fun onSystolicChange(v: String) { _systolicInput.value = v }
    fun onDiastolicChange(v: String) { _diastolicInput.value = v }

    fun saveBp() {
        val s = _systolicInput.value.toIntOrNull() ?: return
        val d = _diastolicInput.value.toIntOrNull() ?: return
        viewModelScope.launch {
            bpRepository.insertBp(BpLog(systolic = s, diastolic = d))
            closeBpDialog()
        }
    }

    fun deleteBp(log: BpLog) {
        viewModelScope.launch { bpRepository.deleteBp(log) }
    }

    fun bpStatus(systolic: Int, diastolic: Int): Triple<String, String, Long> {
        return when {
            systolic >= 140 || diastolic >= 90 ->
                Triple("ಅಧಿಕ ರಕ್ತದೊತ್ತಡ", "High BP — Visit PHC", 0xFFE53935)
            systolic >= 130 || diastolic >= 80 ->
                Triple("ಸ್ವಲ್ಪ ಹೆಚ್ಚು", "Elevated", 0xFFF57C00)
            else ->
                Triple("ಸಾಮಾನ್ಯ", "Normal", 0xFF4CAF50)
        }
    }
}