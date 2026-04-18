package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentStatsBinding
import com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel.HabitViewModel

class StatsFragment : Fragment() {

    private var _binding: FragmentStatsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HabitViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.allHabits.observe(viewLifecycleOwner) { habits ->
            val totalHabits = habits.size
            if (totalHabits > 0) {
                val completedHabits = habits.count { it.progress >= 100 }
                val weeklyCompletion = (completedHabits * 100 / totalHabits)
                
                binding.tvWeeklyCompletion.text = "$weeklyCompletion%"
                binding.tvTotalDone.text = "$completedHabits"
            } else {
                binding.tvWeeklyCompletion.text = "0%"
                binding.tvTotalDone.text = "0"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
