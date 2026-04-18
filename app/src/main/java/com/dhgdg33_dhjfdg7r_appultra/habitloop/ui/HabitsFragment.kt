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
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentHabitsBinding
import com.dhgdg33_dhjfdg7r_appultra.habitloop.viewmodel.HabitViewModel

class HabitsFragment : Fragment() {

    private var _binding: FragmentHabitsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HabitViewModel by viewModels()
    private lateinit var adapter: HabitMainAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHabitsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.btnQuickAdd.setOnClickListener {
            // Quick add logic or navigate to create
            findNavController().navigate(R.id.action_habits_to_createHabit)
        }
    }

    private fun setupRecyclerView() {
        adapter = HabitMainAdapter(
            onCheckedChange = { habit, isChecked ->
                val updatedHabit = habit.copy(isCompletedToday = isChecked)
                viewModel.update(updatedHabit)
            },
            onDeleteClick = { habit ->
                viewModel.delete(habit)
            },
            onItemClick = { habit ->
                val bundle = Bundle().apply {
                    putInt("habitId", habit.id)
                }
                findNavController().navigate(R.id.action_habits_to_habitDetail, bundle)
            }
        )
        binding.rvHabitsList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@HabitsFragment.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.allHabits.observe(viewLifecycleOwner) { habits ->
            adapter.submitList(habits)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
