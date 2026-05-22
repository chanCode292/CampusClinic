package com.example.campusclinic_final

import android.app.Application
import android.content.Context

class CampusClinicApp : Application() {

    // This property matches the 'prefManager' used in your example image
    val prefManager by lazy { 
        getSharedPreferences("UserPrefs", Context.MODE_PRIVATE) 
    }

    val firestoreManager by lazy {
        com.example.campusclinic_final.data.FirestoreManager()
    }

    companion object {
        lateinit var app: CampusClinicApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        app = this

        // Note: The code below belongs in a Fragment (like HomeFragment), not here.
        // It is included here as a reference for you:
        // val app = requireActivity().application as CampusClinicApp
        // val email = app.prefManager.getString("email", "")
    }
}