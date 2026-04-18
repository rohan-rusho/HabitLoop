package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dhgdg33_dhjfdg7r_appultra.habitloop.data.Habit
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentCreateHabitBinding
import com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel.HabitViewModel

class CreateHabitFragment : Fragment() {

    private var _binding: FragmentCreateHabitBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HabitViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateHabitBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategorySpinner()

        binding.btnSaveHabit.setOnClickListener {
            saveHabit()
        }
    }

    private fun setupCategorySpinner() {
        val categories = arrayOf("Health", "Productivity", "Finance", "Social", "Mindfulness")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        binding.spinnerCategory.setAdapter(adapter)
    }

    private fun saveHabit() {
        val title = binding.etName.text.toString()
        val description = binding.etDescription.text.toString()
        val category = binding.spinnerCategory.text.toString()
        val targetStr = binding.etTarget.text.toString()

        if (title.isBlank() || targetStr.isBlank()) {
            Toast.makeText(requireContext(), "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        val target = targetStr.toIntOrNull() ?: 1
        val habit = Habit(
            title = title,
            description = description,
            category = category,
            target = target
        )

        viewModel.insert(habit)
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
