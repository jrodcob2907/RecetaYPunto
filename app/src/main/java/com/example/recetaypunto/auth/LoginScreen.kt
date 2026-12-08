package com.example.recetaypunto.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.recetaypunto.auth.AuthUiState
import com.example.recetaypunto.auth.emailValido

@Composable
fun LoginScreen(
    estado: AuthUiState,
    onLogin: (String, String) -> Unit,
    onIrRegistro: () -> Unit,
    onIrRecuperar: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var errorLocal by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correo") }, singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = pass, onValueChange = { pass = it },
            label = { Text("Contraseña") }, singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        (errorLocal ?: (estado as? AuthUiState.Error)?.mensaje)?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        if (estado is AuthUiState.Cargando) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    errorLocal = when {
                        email.isBlank() || pass.isBlank() -> "Rellena todos los campos."
                        !emailValido(email.trim()) -> "El correo no es válido."
                        else -> null
                    }
                    if (errorLocal == null) onLogin(email.trim(), pass)
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Entrar") }
        }
        TextButton(onClick = onIrRegistro) { Text("Crear cuenta") }
        TextButton(onClick = onIrRecuperar) { Text("¿Olvidaste tu contraseña?") }
    }
}