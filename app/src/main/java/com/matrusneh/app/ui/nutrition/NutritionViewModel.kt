package com.matrusneh.app.ui.nutrition

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.app.data.database.NutritionLog
import com.matrusneh.app.data.repository.NutritionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class NutritionViewModel @Inject constructor(
    private val repository: NutritionRepository
) : ViewModel() {

    private val today: String
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    private val _checkedItems = MutableStateFlow<Set<String>>(emptySet())
    val checkedItems: StateFlow<Set<String>> = _checkedItems

    init {
        viewModelScope.launch {
            repository.getLogsForDate(today).collect { logs ->
                _checkedItems.value = logs.map { it.foodItem }.toSet()
            }
        }
    }

    fun toggleFood(foodItem: String, category: String) {
        viewModelScope.launch {
            val current = _checkedItems.value.toMutableSet()
            if (current.contains(foodItem)) {
                current.remove(foodItem)
                _checkedItems.value = current
                repository.clearLogsForDate(today)
                current.forEach { item ->
                    val cat = foodCategories
                        .flatMap { it.items }
                        .find { it.english == item }?.category ?: ""
                    repository.logFood(NutritionLog(
                        date = today,
                        foodItem = item,
                        category = cat
                    ))
                }
            } else {
                current.add(foodItem)
                _checkedItems.value = current
                repository.logFood(NutritionLog(
                    date = today,
                    foodItem = foodItem,
                    category = category
                ))
            }
        }
    }
}