package com.example.recetaypunto

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recetaypunto.auth.AuthUiState
import com.example.recetaypunto.auth.mensajeAuth
import com.example.recetaypunto.data.AuthRepository
import com.example.recetaypunto.ui.auth.LoginScreen
import com.example.recetaypunto.ui.auth.RecuperarScreen
import com.example.recetaypunto.ui.auth.RegistroScreen
import kotlinx.coroutines.launch

@Composable
fun AppNav() {
    val repo = remember { AuthRepository() }
    val nav = rememberNavController()
    val scope = rememberCoroutineScope()
    var estado by remember { mutableStateOf<AuthUiState>(AuthUiState.Reposo) }

    fun irA(ruta: String) {
        estado = AuthUiState.Reposo
        nav.navigate(ruta)
    }

    NavHost(
        navController = nav,
        startDestination = if (repo.haySesion) "principal" else "login"
    ) {
        composable("login") {
            LoginScreen(
                estado = estado,
                onLogin = { e, p ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.iniciarSesion(e, p)
                            .onSuccess {
                                estado = AuthUiState.Reposo
                                nav.navigate("principal") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onIrRegistro = { irA("registro") },
                onIrRecuperar = { irA("recuperar") }
            )
        }

        composable("registro") {
            RegistroScreen(
                estado = estado,
                onRegistrar = { e, p ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.registrar(e, p)
                            .onSuccess {
                                estado = AuthUiState.Reposo
                                nav.navigate("principal") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onVolver = { estado = AuthUiState.Reposo; nav.popBackStack() }
            )
        }

        composable("recuperar") {
            RecuperarScreen(
                estado = estado,
                onEnviar = { e ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.recuperarPassword(e)
                            .onSuccess {
                                estado = AuthUiState.Exito(
                                    "Si el correo está registrado, recibirás un mensaje para restablecer tu contraseña."
                                )
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onVolver = { estado = AuthUiState.Reposo; nav.popBackStack() }
            )
        }

        composable("principal") {
            // Aquí va tu pantalla principal y el CRUD de la 1.2
            PantallaPrincipal(
                onCerrarSesion = {
                    repo.cerrarSesion()
                    estado = AuthUiState.Reposo
                    nav.navigate("login") {
                        popUpTo("principal") { inclusive = true }
                    }
                }
            )
        }
    }
}