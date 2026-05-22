package com.example.campusclinic_final.features.bookings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.campusclinic_final.CampusClinicApp
import com.example.campusclinic_final.R
import com.example.campusclinic_final.databinding.FragmentBookingDetailBinding

class BookingDetailFragment : Fragment() {
    private var _binding: FragmentBookingDetailBinding? = null
    private val binding get() = _binding!!
    private val args: BookingDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookingDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val targetName = args.targetName
        binding.bookingTargetName.text = targetName

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnConfirmBooking.setOnClickListener {
            saveBooking(targetName)
            Toast.makeText(context, "Booking Confirmed at $targetName!", Toast.LENGTH_LONG).show()
            findNavController().navigate(R.id.nav_bookings)
        }
    }

    private fun saveBooking(name: String) {
        val prefManager = (requireActivity().application as CampusClinicApp).prefManager
        prefManager.edit().apply {
            putString("lastBookingName", name)
            putBoolean("needs_sync_message", true)
            apply()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}