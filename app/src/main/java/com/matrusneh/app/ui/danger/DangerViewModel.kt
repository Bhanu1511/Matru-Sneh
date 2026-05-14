package com.matrusneh.app.ui.danger

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.repository.DangerSignRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DangerViewModel @Inject constructor(
    private val repository: DangerSignRepository
) : ViewModel() {

    private val _selectedSymptoms = MutableStateFlow<Set<String>>(emptySet())
    val selectedSymptoms: StateFlow<Set<String>> = _selectedSymptoms

    private val _alertVisible = MutableStateFlow(false)
    val alertVisible: StateFlow<Boolean> = _alertVisible

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved

    fun toggleSymptom(symptom: String) {
        val current = _selectedSymptoms.value.toMutableSet()
        if (current.contains(symptom)) current.remove(symptom)
        else current.add(symptom)
        _selectedSymptoms.value = current
        if (current.isNotEmpty()) _alertVisible.value = true
    }

    fun saveAndAlert() {
        viewModelScope.launch {
            _selectedSymptoms.value.forEach { symptom ->
                repository.logDangerSign(symptom)
            }
            _saved.value = true
        }
    }

    fun dismissAlert() {
        _alertVisible.value = false
        _selectedSymptoms.value = emptySet()
        _saved.value = false
    }
}