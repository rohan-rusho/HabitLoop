package com.dhgdg33_dhjfdg7r_appultra.habitloop.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.dhgdg33_dhjfdg7r_appultra.habitloop.R
import com.dhgdg33_dhjfdg7r_appultra.habitloop.databinding.FragmentSettingsBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Edit Username
        binding.btnEditName.setOnClickListener {
            val editText = EditText(requireContext())
            editText.setText(binding.tvUserName.text)
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Edit Name")
                .setView(editText)
                .setPositiveButton("Save") { _, _ ->
                    binding.tvUserName.text = editText.text.toString()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // Reset All Data
        binding.btnResetData.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Reset All Data")
                .setMessage("Are you sure you want to delete all your progress? This action cannot be undone.")
                .setPositiveButton("Reset") { _, _ ->
                    // TODO: Implement your actual delete logic here (e.g., viewModel.deleteAllData())
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
