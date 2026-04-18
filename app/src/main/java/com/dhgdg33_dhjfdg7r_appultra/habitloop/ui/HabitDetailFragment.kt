package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.dhgdg33_dhjfdg7r_appultra.habitloop.R
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentHabitDetailBinding
import com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel.HabitViewModel
import kotlinx.coroutines.launch

class HabitDetailFragment : Fragment() {

    private var _binding: FragmentHabitDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HabitViewModel by viewModels()
    private var habitId: Int = -1
    private var habit: Habit? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHabitDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        habitId = arguments?.getInt("habitId") ?: -1

        loadHabitData()

        binding.btnEditHabit.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("habitId", habitId)
            }
            findNavController().navigate(R.id.action_habitDetail_to_editHabit, bundle)
        }

        binding.btnDeleteHabit.setOnClickListener {
            showDeleteConfirmation()
        }
    }

    private fun loadHabitData() {
        viewLifecycleOwner.lifecycleScope.launch {
            habit = viewModel.getHabitById(habitId)
            habit?.let { h ->
                updateUI(h)
            }
        }
    }

    private fun updateUI(h: Habit) {
        binding.tvDetailName.text = h.title
        binding.tvDetailDescription.text = h.description
        binding.tvDetailStreak.text = "${h.streak} Days"
        binding.tvDetailProgress.text = "${h.progress}%"
        binding.progressLine.progress = h.progress
        
        binding.btnPlus.setOnClickListener {
            val newProgress = (h.progress + 10).coerceAtMost(100)
            val updated = h.copy(progress = newProgress)
            viewModel.update(updated)
            habit = updated
            updateUI(updated)
        }
        
        binding.btnMinus.setOnClickListener {
            val newProgress = (h.progress - 10).coerceAtLeast(0)
            val updated = h.copy(progress = newProgress)
            viewModel.update(updated)
            habit = updated
            updateUI(updated)
        }
    }

    private fun showDeleteConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Habit")
            .setMessage("Are you sure you want to delete this habit?")
            .setPositiveButton("Delete") { _, _ ->
                habit?.let { 
                    viewModel.delete(it)
                    findNavController().popBackStack()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
