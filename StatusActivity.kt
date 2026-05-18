package com.nammaraste.reporter.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.nammaraste.reporter.model.UserProfile

class AuthService {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    fun isLoggedIn(): Boolean = auth.currentUser != null

    fun registerUser(
        username: String,
        email: String,
        password: String,
        role: String,
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid.orEmpty()
                val profile = UserProfile(
                    uid = uid,
                    username = username,
                    email = email,
                    role = role
                )

                firestore.collection("users")
                    .document(uid)
                    .set(profile)
                    .addOnSuccessListener { onSuccess(profile) }
                    .addOnFailureListener { exception ->
                        onError(exception.message ?: "Could not save user profile.")
                    }
            }
            .addOnFailureListener { exception ->
                onError(exception.message ?: "Registration failed.")
            }
    }

    fun loginUser(
        email: String,
        password: String,
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid.orEmpty()
                fetchUserProfile(uid, onSuccess, onError)
            }
            .addOnFailureListener { exception ->
                onError(exception.message ?: "Login failed.")
            }
    }

    fun fetchCurrentUserProfile(
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            onError("No logged in user found.")
            return
        }
        fetchUserProfile(uid, onSuccess, onError)
    }

    private fun fetchUserProfile(
        uid: String,
        onSuccess: (UserProfile) -> Unit,
        onError: (String) -> Unit
    ) {
        firestore.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->
                val profile = document.toObject(UserProfile::class.java)
                if (profile != null) {
                    onSuccess(profile)
                } else {
                    onError("User profile not found.")
                }
            }
            .addOnFailureListener { exception ->
                onError(exception.message ?: "Could not load user profile.")
            }
    }

    fun logout() {
        auth.signOut()
    }
}
