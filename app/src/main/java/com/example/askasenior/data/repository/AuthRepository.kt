
package com.example.askasenior.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {

    suspend fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password).await()
    }

    suspend fun register(
        collegeId: String,
        fullName: String,
        email: String,
        password: String,
        academicYear: String
    ) {
        val authResult = auth.createUserWithEmailAndPassword(
            email,
            password
        ).await()

        val user = authResult.user
            ?: throw Exception("Unable to create user account.")

        val userProfile = hashMapOf(
            "uid" to user.uid,
            "collegeId" to collegeId,
            "fullName" to fullName,
            "email" to email,
            "academicYear" to academicYear,
            "role" to "junior",
            "profilePictureUrl" to null,
            "createdAt" to FieldValue.serverTimestamp()
        )

        try {
            firestore.collection("users")
                .document(user.uid)
                .set(userProfile)
                .await()
        } catch (exception: Exception) {
            try {
                user.delete().await()
            } catch (_: Exception) {
                // Ignore cleanup failure.
            }

            throw exception
        }
    }
    suspend fun getCurrentUserRole(): String {
        val user = auth.currentUser
            ?: throw Exception("No authenticated user found.")

        val document = firestore.collection("users")
            .document(user.uid)
            .get()
            .await()

        if (!document.exists()) {
            throw Exception("User profile not found.")
        }

        val role = document.getString("role")
            ?: throw Exception("User role not found.")

        if (role !in listOf("junior", "senior", "admin")) {
            throw Exception("Invalid user role.")
        }

        return role
    }

    fun logout() {
        auth.signOut()
    }

    fun getCurrentUser() = auth.currentUser
}
