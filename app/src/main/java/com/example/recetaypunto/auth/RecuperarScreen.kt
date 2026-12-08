package com.example.recetaypunto.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recetaypunto.auth.AuthUiState
import com.example.recetaypunto.auth.emailValido

@Composable
fun RecuperarScreen(
    estado: AuthUiState,
    onEnviar: (String) -> Unit,
    onVolver: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var errorLocal by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correo") }, singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        errorLocal?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        when (estado) {
            is AuthUiState.Error -> {
                Spacer(Modifier.height(8.dp))
                Text(estado.mensaje, color = MaterialTheme.colorScheme.error)
            }
            is AuthUiState.Exito -> {
                Spacer(Modifier.height(8.dp))
                Text(estado.mensaje)
            }
            else -> {}
        }

        Spacer(Modifier.height(16.dp))
        if (estado is AuthUiState.Cargando) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    errorLocal = when {
                        email.isBlank() -> "Escribe tu correo."
                        !emailValido(email.trim()) -> "El correo no es válido."
                        else -> null
                    }
                    if (errorLocal == null) onEnviar(email.trim())
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Enviar correo de recuperación") }
        }
        TextButton(onClick = onVolver) { Text("Volver") }
    }
}