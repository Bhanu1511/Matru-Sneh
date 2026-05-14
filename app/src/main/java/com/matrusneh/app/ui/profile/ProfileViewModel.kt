package com.matrusneh.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.*
import com.matrusneh.app.data.repository.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val kickRepository: KickRepository,
    private val nutritionRepository: NutritionRepository,
    private val checkupRepository: CheckupRepository,
    private val dangerSignRepository: DangerSignRepository,
    private val weightRepository: WeightRepository,
    private val bpRepository: BpRepository
) : ViewModel() {

    val userProfile: StateFlow<UserProfile?> = userProfileRepository.getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val allKicks: StateFlow<List<KickEvent>> = kickRepository.getAllKicks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allKickCount: StateFlow<Int> = allKicks.map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val allCheckups: StateFlow<List<Checkup>> = checkupRepository.getUpcomingCheckups()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDangerLogs: StateFlow<List<DangerSignLog>> = dangerSignRepository.getAllLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allWeights: StateFlow<List<WeightLog>> = weightRepository.getAllWeightLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allBpLogs: StateFlow<List<BpLog>> = bpRepository.getAllBpLogs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Today's kick count
    val todayKickCount: StateFlow<Int> = allKicks.map { kicks ->
        val todayStart = System.currentTimeMillis() - (24 * 60 * 60 * 1000)
        kicks.count { it.timestamp >= todayStart }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Days using app
    val daysUsingApp: StateFlow<Int> = allKicks.map { kicks ->
        if (kicks.isEmpty()) 1
        else {
            val firstKick = kicks.minOf { it.timestamp }
            val diff = System.currentTimeMillis() - firstKick
            maxOf(1, (diff / (1000 * 60 * 60 * 24)).toInt())
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1)
}