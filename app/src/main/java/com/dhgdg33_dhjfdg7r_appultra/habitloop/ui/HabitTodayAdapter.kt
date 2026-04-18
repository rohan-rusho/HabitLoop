package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.ItemHabitTodayBinding

class HabitTodayAdapter(
    private val onItemClick: (Habit) -> Unit,
    private val onUpdateProgress: (Habit, Int) -> Unit
) :
    ListAdapter<Habit, HabitTodayAdapter.HabitViewHolder>(HabitDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitTodayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = getItem(position)
        holder.bind(habit)
    }

    inner class HabitViewHolder(private val binding: ItemHabitTodayBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(habit: Habit) {
            binding.tvHabitTitle.text = habit.title
            binding.tvHabitDescription.text = habit.description
            binding.tvCategory.text = habit.category.uppercase()
            binding.tvStreakBadge.text = "🔥 ${habit.streak} days"
            binding.tvProgressPercentage.text = "${habit.progress}%"
            binding.progressBar.progress = habit.progress
            
            binding.btnPlus.setOnClickListener {
                val newProgress = (habit.progress + 10).coerceAtMost(100)
                onUpdateProgress(habit, newProgress)
            }
            binding.btnMinus.setOnClickListener {
                val newProgress = (habit.progress - 10).coerceAtLeast(0)
                onUpdateProgress(habit, newProgress)
            }
            
            binding.root.setOnClickListener { onItemClick(habit) }
        }
    }

    class HabitDiffCallback : DiffUtil.ItemCallback<Habit>() {
        override fun areItemsTheSame(oldItem: Habit, newItem: Habit): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Habit, newItem: Habit): Boolean {
            return oldItem == newItem
        }
    }
}
