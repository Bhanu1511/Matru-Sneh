package com.matrusneh.app.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.UserProfile
import com.matrusneh.app.data.repository.UserProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val repository: UserProfileRepository
) : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _edd = MutableStateFlow("")
    val edd: StateFlow<String> = _edd

    private val _gravida = MutableStateFlow(1)
    val gravida: StateFlow<Int> = _gravida

    private val _para = MutableStateFlow(0)
    val para: StateFlow<Int> = _para

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved

    private val _dateError = MutableStateFlow("")
    val dateError: StateFlow<String> = _dateError

    fun onNameChange(value: String) { _name.value = value }

    fun onEddChange(value: String) {
        _edd.value = value
        _dateError.value = ""
    }

    fun increaseGravida() { if (_gravida.value < 20) _gravida.value++ }
    fun decreaseGravida() { if (_gravida.value > 1) _gravida.value-- }
    fun increasePara() { if (_para.value < 20) _para.value++ }
    fun decreasePara() { if (_para.value > 0) _para.value-- }

    fun saveProfile() {
        val eddMillis = parseDate(_edd.value)
        if (eddMillis == 0L) {
            _dateError.value = "ದಿನಾಂಕ ಸರಿಯಾಗಿ ನಮೂದಿಸಿ · Enter valid date DD/MM/YYYY"
            return
        }
        viewModelScope.launch {
            repository.saveUserProfile(
                UserProfile(
                    motherName = _name.value.trim(),
                    expectedDeliveryDate = eddMillis,
                    gravida = _gravida.value,
                    para = _para.value
                )
            )
            _saved.value = true
        }
    }

    fun parseDate(dateStr: String): Long {
        return try {
            // strip everything except digits
            val digits = dateStr.filter { it.isDigit() }
            if (digits.length != 8) return 0L

            val day   = digits.substring(0, 2).toInt()
            val month = digits.substring(2, 4).toInt()
            val year  = digits.substring(4, 8).toInt()

            if (day < 1 || day > 31)   return 0L
            if (month < 1 || month > 12) return 0L
            if (year < 2024 || year > 2035) return 0L

            val cal = Calendar.getInstance()
            cal.set(Calendar.YEAR,         year)
            cal.set(Calendar.MONTH,        month - 1)
            cal.set(Calendar.DAY_OF_MONTH, day)
            cal.set(Calendar.HOUR_OF_DAY,  0)
            cal.set(Calendar.MINUTE,       0)
            cal.set(Calendar.SECOND,       0)
            cal.set(Calendar.MILLISECOND,  0)
            cal.timeInMillis
        } catch (e: Exception) {
            0L
        }
    }
}