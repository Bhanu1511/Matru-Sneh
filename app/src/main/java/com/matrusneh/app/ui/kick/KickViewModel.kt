package com.matrusneh.app.ui.kick

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.repository.KickRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class KickViewModel @Inject constructor(
    private val repository: KickRepository
) : ViewModel() {

    private val _sessionId = MutableStateFlow(UUID.randomUUID().toString())

    private val _kickCount = MutableStateFlow(0)
    val kickCount: StateFlow<Int> = _kickCount

    private val _lastKickTime = MutableStateFlow(0L)

    private val _sessionActive = MutableStateFlow(false)
    val sessionActive: StateFlow<Boolean> = _sessionActive

    private val _warningVisible = MutableStateFlow(false)
    val warningVisible: StateFlow<Boolean> = _warningVisible

    fun startSession() {
        _sessionId.value = UUID.randomUUID().toString()
        _kickCount.value = 0
        _sessionActive.value = true
        _warningVisible.value = false
    }

    fun stopSession() {
        _sessionActive.value = false
        if (_kickCount.value < 10) {
            _warningVisible.value = true
        }
    }

    fun recordKick() {
        val now = System.currentTimeMillis()
        // Debounce — ignore taps within 500ms
        if (now - _lastKickTime.value < 500) return
        _lastKickTime.value = now
        _kickCount.value++
        viewModelScope.launch {
            repository.recordKick(_sessionId.value)
        }
    }

    fun dismissWarning() {
        _warningVisible.value = false
    }

    val recentKicks = repository.getAllKicks()
        .map { kicks ->
            kicks.take(50)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}