package com.example.campusclinic_final.features.explore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campusclinic_final.databinding.FragmentExploreBinding

class ExploreFragment : Fragment() {
    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.exploreHospital1.setOnClickListener {
            navigateToBooking("St. Luke's Medical Center")
        }
        
        binding.exploreHospital2.setOnClickListener {
            navigateToBooking("Makati Medical Center")
        }
        
        binding.exploreHospital3.setOnClickListener {
            navigateToBooking("Philippine General Hospital")
        }
    }

    private fun navigateToBooking(name: String) {
        val action = ExploreFragmentDirections.actionExploreToBookingDetail(name)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}