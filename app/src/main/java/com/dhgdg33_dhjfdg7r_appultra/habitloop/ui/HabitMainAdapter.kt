package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.ItemHabitMainBinding

class HabitMainAdapter(
    private val onCheckedChange: (Habit, Boolean) -> Unit,
    private val onDeleteClick: (Habit) -> Unit,
    private val onItemClick: (Habit) -> Unit
) : ListAdapter<Habit, HabitMainAdapter.HabitViewHolder>(HabitDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitMainBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = getItem(position)
        holder.bind(habit)
    }

    inner class HabitViewHolder(private val binding: ItemHabitMainBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(habit: Habit) {
            binding.tvHabitTitle.text = habit.title
            binding.tvHabitStreak.text = "${habit.target} Units • ${habit.streak} day streak"
            binding.cbHabitDone.isChecked = habit.isCompletedToday
            
            binding.cbHabitDone.setOnCheckedChangeListener { _, isChecked ->
                onCheckedChange(habit, isChecked)
            }
            
            binding.btnDeleteHabit.setOnClickListener {
                onDeleteClick(habit)
            }

            binding.root.setOnClickListener {
                onItemClick(habit)
            }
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
