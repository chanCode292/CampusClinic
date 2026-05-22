package com.example.campusclinic_final.features.bookings

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campusclinic_final.R
import com.example.campusclinic_final.databinding.FragmentBookingsBinding

class BookingsFragment : Fragment() {
    private var _binding: FragmentBookingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadBookingData()
        setupTabListeners()
        setupActionListeners()
    }

    private fun loadBookingData() {
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val lastBooking = sharedPref.getString("lastBookingName", null)

        if (lastBooking != null) {
            binding.bookingTargetName1.text = lastBooking
            binding.bookingCard1.visibility = View.VISIBLE
        }
    }

    private fun setupTabListeners() {
        binding.tabUpcoming.setOnClickListener {
            updateTabs(isUpcoming = true)
        }

        binding.tabHistory.setOnClickListener {
            updateTabs(isUpcoming = false)
        }
    }

    private fun setupActionListeners() {
        binding.btnCancelBooking.setOnClickListener {
            showCancelDialog()
        }

        binding.btnRescheduleBooking.setOnClickListener {
            navigateToReschedule()
        }
        
        // Secondary card (Pending)
        binding.bookingCard2.setOnClickListener {
            Toast.makeText(context, "Viewing Booking Details...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showCancelDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Cancel Appointment")
            .setMessage("Are you sure you want to cancel your appointment with Dr. Maria Santos?")
            .setPositiveButton("Yes, Cancel") { _, _ ->
                binding.bookingCard1.visibility = View.GONE
                Toast.makeText(context, "Appointment Cancelled", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("No", null)
            .show()
    }

    private fun navigateToReschedule() {
        val bundle = Bundle().apply {
            putString("targetName", "Dr. Maria Santos")
        }
        findNavController().navigate(R.id.bookingDetailFragment, bundle)
        Toast.makeText(context, "Select a new date/time", Toast.LENGTH_SHORT).show()
    }

    private fun updateTabs(isUpcoming: Boolean) {
        if (isUpcoming) {
            binding.tabUpcoming.setTextColor(resources.getColor(R.color.brand_blue, null))
            binding.tabUpcoming.setTypeface(null, android.graphics.Typeface.BOLD)
            binding.tabHistory.setTextColor(resources.getColor(android.R.color.darker_gray, null))
            binding.tabHistory.setTypeface(null, android.graphics.Typeface.NORMAL)
            
            binding.bookingsContainer.visibility = View.VISIBLE
            
            // Move indicator
            val params = binding.tabIndicator.layoutParams as androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            params.horizontalBias = 0.0f
            binding.tabIndicator.layoutParams = params
        } else {
            binding.tabHistory.setTextColor(resources.getColor(R.color.brand_blue, null))
            binding.tabHistory.setTypeface(null, android.graphics.Typeface.BOLD)
            binding.tabUpcoming.setTextColor(resources.getColor(android.R.color.darker_gray, null))
            binding.tabUpcoming.setTypeface(null, android.graphics.Typeface.NORMAL)
            
            binding.bookingsContainer.visibility = View.GONE
            Toast.makeText(context, "No history found", Toast.LENGTH_SHORT).show()
            
            // Move indicator
            val params = binding.tabIndicator.layoutParams as androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            params.horizontalBias = 1.0f
            binding.tabIndicator.layoutParams = params
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}