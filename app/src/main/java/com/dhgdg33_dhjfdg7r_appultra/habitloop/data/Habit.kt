package com.dhgdg33_dhjfdg7r_appultra.habitloop.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val category: String,
    val target: Int,
    val streak: Int = 0,
    val progress: Int = 0,
    val isCompletedToday: Boolean = false
)
