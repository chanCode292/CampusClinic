package com.example.campusclinic_final.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreManager {
    private val db = FirebaseFirestore.getInstance()
    private val usersCollection = db.collection("users")
    private val appointmentsCollection = db.collection("appointments")

    // Save user data online after registration
    suspend fun saveUserOnline(userId: String, name: String, email: String): Boolean {
        return try {
            val userMap = hashMapOf(
                "uid" to userId,
                "name" to name,
                "email" to email,
                "createdAt" to System.currentTimeMillis()
            )
            usersCollection.document(userId).set(userMap).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    // Save appointment online
    suspend fun saveAppointmentOnline(appointment: Appointment): Boolean {
        return try {
            val appointmentMap = hashMapOf(
                "hospitalName" to appointment.hospitalName,
                "doctorName" to appointment.doctorName,
                "date" to appointment.date,
                "time" to appointment.time,
                "status" to appointment.status
            )
            appointmentsCollection.add(appointmentMap).await()
            true
        } catch (e: Exception) {
            false
        }
    }
}
