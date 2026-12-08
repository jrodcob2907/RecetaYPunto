package com.example.recetaypunto.data

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    val haySesion: Boolean get() = auth.currentUser != null

    suspend fun registrar(email: String, pass: String): Result<Unit> =
        runCatching { auth.createUserWithEmailAndPassword(email, pass).await(); Unit }

    suspend fun iniciarSesion(email: String, pass: String): Result<Unit> =
        runCatching { auth.signInWithEmailAndPassword(email, pass).await(); Unit }

    suspend fun recuperarPassword(email: String): Result<Unit> =
        runCatching { auth.sendPasswordResetEmail(email).await(); Unit }

    fun cerrarSesion() = auth.signOut()
}