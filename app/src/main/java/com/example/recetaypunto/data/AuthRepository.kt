package com.example.recetaypunto.data

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

data class Usuario(
    val nombre: String,
    val email: String,
    val fotoUrl: String
)

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    val haySesion: Boolean get() = auth.currentUser != null

    val usuarioActual: Usuario?
        get() {
            val user = auth.currentUser ?: return null
            val email = user.email.orEmpty()
            return Usuario(
                nombre = user.displayName?.takeIf { it.isNotBlank() } ?: email.substringBefore("@"),
                email = email,
                // Sin foto en la cuenta, se usa una imagen de relleno (como en las recetas)
                fotoUrl = user.photoUrl?.toString() ?: "https://picsum.photos/seed/$email/200/200"
            )
        }

    suspend fun registrar(email: String, pass: String): Result<Unit> =
        runCatching { auth.createUserWithEmailAndPassword(email, pass).await(); Unit }

    suspend fun iniciarSesion(email: String, pass: String): Result<Unit> =
        runCatching { auth.signInWithEmailAndPassword(email, pass).await(); Unit }

    suspend fun recuperarPassword(email: String): Result<Unit> =
        runCatching { auth.sendPasswordResetEmail(email).await(); Unit }

    fun cerrarSesion() = auth.signOut()
}