package com.matrusneh.app.ui.checkup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.Checkup
import com.matrusneh.app.data.repository.CheckupRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CheckupViewModel @Inject constructor(
    private val repository: CheckupRepository
) : ViewModel() {

    val checkups: StateFlow<List<Checkup>> = repository.getUpcomingCheckups()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _showAddDialog = MutableStateFlow(false)
    val showAddDialog: StateFlow<Boolean> = _showAddDialog

    private val _newTitle = MutableStateFlow("")
    val newTitle: StateFlow<String> = _newTitle

    private val _newDate = MutableStateFlow("")
    val newDate: StateFlow<String> = _newDate

    fun openAddDialog() { _showAddDialog.value = true }
    fun closeAddDialog() {
        _showAddDialog.value = false
        _newTitle.value = ""
        _newDate.value = ""
    }

    fun onTitleChange(value: String) { _newTitle.value = value }
    fun onDateChange(value: String) { _newDate.value = value }

    fun addCheckup() {
        viewModelScope.launch {
            val dateMillis = parseDate(_newDate.value)
            repository.addCheckup(
                Checkup(
                    title = _newTitle.value.trim(),
                    scheduledDate = dateMillis
                )
            )
            closeAddDialog()
        }
    }

    fun markDone(checkup: Checkup) {
        viewModelScope.launch {
            repository.updateCheckup(checkup.copy(isCompleted = true))
        }
    }

    fun deleteCheckup(checkup: Checkup) {
        viewModelScope.launch {
            repository.deleteCheckup(checkup)
        }
    }

    private fun parseDate(dateStr: String): Long {
        return try {
            val parts = dateStr.split("/")
            if (parts.size != 3) return 0L
            val day = parts[0].toInt()
            val month = parts[1].toInt() - 1
            val year = parts[2].toInt()
            val cal = java.util.Calendar.getInstance()
            cal.set(year, month, day, 0, 0, 0)
            cal.timeInMillis
        } catch (e: Exception) { 0L }
    }

    fun daysUntil(dateMillis: Long): Long {
        val now = System.currentTimeMillis()
        val diff = dateMillis - now
        return if (diff < 0) 0L else diff / (1000 * 60 * 60 * 24)
    }
}