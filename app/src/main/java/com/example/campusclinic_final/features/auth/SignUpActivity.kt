package com.example.campusclinic_final.features.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.campusclinic_final.CampusClinicApp
import com.example.campusclinic_final.R
import kotlinx.coroutines.launch
import java.util.UUID

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val name = findViewById<EditText>(R.id.etName)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPassword)
        val confirmPassword = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etConfirmPassword)
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val tvLoginLink = findViewById<TextView>(R.id.tvLoginLink)

        btnSignUp.setOnClickListener {
            val userName = name.text.toString()
            val userEmail = email.text.toString()
            val userPass = password.text.toString()
            val userConfirmPass = confirmPassword.text.toString()

            if (userName.isEmpty() || userEmail.isEmpty() || userPass.isEmpty() || userConfirmPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (userPass != userConfirmPass) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                // 1. Save locally (SharedPreferences)
                val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("email", userEmail)
                editor.putString("password", userPass)
                editor.putString("name", userName)
                editor.apply()

                // 2. Save Online (Firestore)
                val firestoreManager = (application as CampusClinicApp).firestoreManager
                val userId = UUID.randomUUID().toString() // Generate a temporary ID

                lifecycleScope.launch {
                    val success = firestoreManager.saveUserOnline(userId, userName, userEmail)
                    if (success) {
                        Toast.makeText(this@SignUpActivity, "Registration successful & Synced Online", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@SignUpActivity, "Registered locally, but Online sync failed (Check your google-services.json)", Toast.LENGTH_LONG).show()
                    }

                    val intent = Intent(this@SignUpActivity, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }

        tvLoginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}