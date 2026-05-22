package com.example.campusclinic_final.features.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campusclinic_final.CampusClinicApp
import com.example.campusclinic_final.databinding.FragmentChatBinding

class ChatFragment : Fragment() {
    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        checkSyncMessage()
        setupChatListeners()
        updateLastMessages()
    }

    private fun updateLastMessages() {
        val prefManager = (requireActivity().application as CampusClinicApp).prefManager
        
        // Update Dr. Maria Santos
        val history1 = prefManager.getString("chat_history_Dr. Maria Santos", "") ?: ""
        binding.chatSubtitle1.text = formatLastMessage(history1) ?: "Hello! How are you feeling today?"
        binding.unreadCount1.visibility = if (history1.contains("SENT:")) View.GONE else View.VISIBLE
        
        // Update Dr. Jose Rizal
        val history2 = prefManager.getString("chat_history_Dr. Jose Rizal", "") ?: ""
        binding.chatSubtitle2.text = formatLastMessage(history2) ?: "The prescription has been sent."
        
        // Update Makati Medical Center
        val history3 = prefManager.getString("chat_history_Makati Medical Center", "") ?: ""
        binding.chatSubtitle3.text = formatLastMessage(history3) ?: "Your appointment is confirmed."
    }

    private fun formatLastMessage(history: String): String? {
        if (history.isEmpty()) return null
        val lastEntry = history.split("||").lastOrNull() ?: return null
        return if (lastEntry.startsWith("SENT:")) {
            "You: ${lastEntry.substring(5)}"
        } else if (lastEntry.startsWith("RCVD:")) {
            lastEntry.substring(5)
        } else {
            null
        }
    }

    private fun checkSyncMessage() {
        val prefManager = (requireActivity().application as CampusClinicApp).prefManager
        val needsSync = prefManager.getBoolean("needs_sync_message", false)
        if (needsSync) {
            val lastBooking = prefManager.getString("lastBookingName", "Clinic")
            Toast.makeText(context, "New message: Your booking with $lastBooking is confirmed!", Toast.LENGTH_LONG).show()
            
            // Clear the flag so it only shows once
            prefManager.edit().putBoolean("needs_sync_message", false).apply()
        }
    }

    private fun setupChatListeners() {
        binding.chatItem1.setOnClickListener {
            openChat("Dr. Maria Santos")
        }
        
        binding.chatItem2.setOnClickListener {
            openChat("Dr. Jose Rizal")
        }
        
        binding.chatItem3.setOnClickListener {
            openChat("Makati Medical Center")
        }
    }

    private fun openChat(name: String) {
        val action = ChatFragmentDirections.actionNavChatToChatDetailFragment(name)
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}