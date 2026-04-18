package com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.AppDatabase
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.HabitRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HabitViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: HabitRepository
    val allHabits: LiveData<List<Habit>>

    init {
        val habitDao = AppDatabase.getDatabase(application).habitDao()
        repository = HabitRepository(habitDao)
        allHabits = repository.allHabits
    }

    fun insert(habit: Habit) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(habit)
    }

    fun update(habit: Habit) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(habit)
    }

    fun delete(habit: Habit) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(habit)
    }

    suspend fun getHabitById(id: Int): Habit? {
        return repository.getHabitById(id)
    }

    fun calculateCurrentStreak(): Int {
        // Implement your streak calculation logic here based on habits data
        return 0
    }
}
