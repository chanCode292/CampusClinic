package com.example.campusclinic_final.features.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campusclinic_final.databinding.FragmentChatDetailBinding

class ChatDetailFragment : Fragment() {
    private var _binding: FragmentChatDetailBinding? = null
    private val binding get() = _binding!!
    private val args: ChatDetailFragmentArgs by navArgs()
    
    private val messages = mutableListOf<Message>()
    private lateinit var adapter: ChatAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.chatTitle.text = args.chatName
        
        setupRecyclerView()
        setupListeners()
        loadChatHistory()
    }

    private fun setupRecyclerView() {
        adapter = ChatAdapter(messages)
        binding.messageRecyclerView.apply {
            layoutManager = LinearLayoutManager(context).apply {
                stackFromEnd = true
            }
            adapter = this@ChatDetailFragment.adapter
        }
    }

    private fun setupListeners() {
        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }
        
        binding.sendButton.setOnClickListener {
            val text = binding.messageEditText.text.toString()
            if (text.isNotBlank()) {
                sendMessage(text)
                binding.messageEditText.text.clear()
            }
        }
    }

    private fun sendMessage(text: String) {
        val newMessage = Message(text, true)
        messages.add(newMessage)
        adapter.notifyItemInserted(messages.size - 1)
        binding.messageRecyclerView.scrollToPosition(messages.size - 1)
        
        // Persist the message so it shows up next time we open the chat
        saveMessage(newMessage)
    }

    private fun saveMessage(message: Message) {
        val prefManager = (requireActivity().application as com.example.campusclinic_final.CampusClinicApp).prefManager
        val key = "chat_history_${args.chatName}"
        val currentHistory = prefManager.getString(key, "") ?: ""
        val entry = if (message.isSentByUser) "SENT:${message.text}" else "RCVD:${message.text}"
        val newHistory = if (currentHistory.isEmpty()) entry else "$currentHistory||$entry"
        
        prefManager.edit().apply {
            putString(key, newHistory)
            apply()
        }
    }

    private fun loadChatHistory() {
        val prefManager = (requireActivity().application as com.example.campusclinic_final.CampusClinicApp).prefManager
        val key = "chat_history_${args.chatName}"
        val history = prefManager.getString(key, "") ?: ""
        
        messages.clear()
        if (history.isNotEmpty()) {
            val entries = history.split("||")
            for (entry in entries) {
                if (entry.startsWith("SENT:")) {
                    messages.add(Message(entry.substring(5), true))
                } else if (entry.startsWith("RCVD:")) {
                    messages.add(Message(entry.substring(5), false))
                }
            }
        } else {
            // Default first message if no history
            val initialMsg = Message("Hello! How are you feeling today?", false)
            messages.add(initialMsg)
            saveMessage(initialMsg)
        }
        adapter.notifyDataSetChanged()
        binding.messageRecyclerView.scrollToPosition(messages.size - 1)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}