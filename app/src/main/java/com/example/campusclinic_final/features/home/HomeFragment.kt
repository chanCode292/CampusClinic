package com.example.campusclinic_final.features.home

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campusclinic_final.R
import com.example.campusclinic_final.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserData()
        setupClickListeners()
    }

    private fun loadUserData() {
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val name = sharedPref.getString("name", "John Doe")
        binding.userName.text = "Hi, $name"
    }

    private fun setupClickListeners() {
        binding.locationPicker.setOnClickListener {
            Toast.makeText(context, "Location Picker Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.notificationIcon.setOnClickListener {
            Toast.makeText(context, "Notifications Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.filterIcon.setOnClickListener {
            Toast.makeText(context, "Filter Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.seeAllSchedule.setOnClickListener {
            Toast.makeText(context, "See All Schedule Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.scheduleCard.setOnClickListener {
            navigateToBooking("Dr. Maria Santos")
        }

        binding.callDoctor.setOnClickListener {
            Toast.makeText(context, "Calling Doctor...", Toast.LENGTH_SHORT).show()
        }

        binding.seeAllSpeciality.setOnClickListener {
            Toast.makeText(context, "See All Specialities Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.specialityDentist.setOnClickListener {
            Toast.makeText(context, "Dentist Specialty Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.specialityCardio.setOnClickListener {
            Toast.makeText(context, "Cardiology Specialty Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.specialityOrtho.setOnClickListener {
            Toast.makeText(context, "Orthopaedic Specialty Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.specialityNeuro.setOnClickListener {
            Toast.makeText(context, "Neurology Specialty Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.seeAllHospitals.setOnClickListener {
            Toast.makeText(context, "See All Hospitals Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.hospitalCard1.setOnClickListener {
            navigateToBooking("St. Luke's Medical Center")
        }

        binding.hospitalCard2.setOnClickListener {
            navigateToBooking("Makati Medical Center")
        }

        binding.hospitalCard3.setOnClickListener {
            navigateToBooking("Philippine General Hospital")
        }

        binding.seeAllSpecialists.setOnClickListener {
            Toast.makeText(context, "See All Specialists Clicked", Toast.LENGTH_SHORT).show()
        }

        binding.specialistCard1.setOnClickListener {
            navigateToBooking("Dr. Jose Rizal")
        }

        binding.favoriteDoctor1.setOnClickListener {
            Toast.makeText(context, "Added Dr. Jose Rizal to Favorites", Toast.LENGTH_SHORT).show()
        }

        binding.btnMakeAppointment1.setOnClickListener {
            navigateToBooking("Dr. Jose Rizal")
        }

        binding.specialistCard2.setOnClickListener {
            navigateToBooking("Dr. Juan Dela Cruz")
        }

        binding.favoriteDoctor2.setOnClickListener {
            Toast.makeText(context, "Added Dr. Juan Dela Cruz to Favorites", Toast.LENGTH_SHORT).show()
        }

        binding.btnMakeAppointment2.setOnClickListener {
            navigateToBooking("Dr. Juan Dela Cruz")
        }
    }

    private fun navigateToBooking(name: String) {
        val action = HomeFragmentDirections.actionHomeToBookingDetail(name)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}