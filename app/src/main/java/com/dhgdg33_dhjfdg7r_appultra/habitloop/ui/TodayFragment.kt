package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.dhgdg33_dhjfdg7r_appultra.habitloop.R
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentTodayBinding
import com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel.HabitViewModel
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.AppDatabase
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.HabitRepository

class TodayFragment : Fragment() {

    private var _binding: FragmentTodayBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HabitViewModel by viewModels()

    private lateinit var adapter: HabitTodayAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodayBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.btnAddHabit.setOnClickListener {
            findNavController().navigate(R.id.action_today_to_createHabit)
        }
    }

    private fun setupRecyclerView() {
        adapter = HabitTodayAdapter(
            onItemClick = { habit ->
                val bundle = Bundle().apply {
                    putInt("habitId", habit.id)
                }
                findNavController().navigate(R.id.action_today_to_habitDetail, bundle)
            },
            onUpdateProgress = { habit, newProgress ->
                val updatedHabit = habit.copy(progress = newProgress)
                viewModel.update(updatedHabit)
            }
        )
        binding.rvTodayHabits.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@TodayFragment.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.allHabits.observe(viewLifecycleOwner) { habits ->
            adapter.submitList(habits)
            updateHeatmap(habits)
            
            val streak = viewModel.calculateCurrentStreak()
            binding.tvTodaySubtitle.text = getString(R.string.today_streak_subtitle, streak)
        }
    }

    private fun updateHeatmap(habits: List<com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit>) {
        // Implementation for heatmap grid logic
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
