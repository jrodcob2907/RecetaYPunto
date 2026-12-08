package com.example.recetaypunto.auth

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

sealed interface AuthUiState {
    data object Reposo : AuthUiState
    data object Cargando : AuthUiState
    data class Error(val mensaje: String) : AuthUiState
    data class Exito(val mensaje: String) : AuthUiState
}

fun emailValido(email: String) =
    android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

fun Throwable.mensajeAuth(): String = when (this) {
    is FirebaseAuthInvalidUserException,
    is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos."
    is FirebaseAuthUserCollisionException -> "Ya existe una cuenta con ese correo."
    is FirebaseAuthWeakPasswordException -> "La contraseña debe tener al menos 6 caracteres."
    is FirebaseNetworkException -> "Sin conexión. Revisa tu red e inténtalo de nuevo."
    else -> "No se pudo completar la operación. Inténtalo más tarde."
}