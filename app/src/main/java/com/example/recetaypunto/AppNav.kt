package com.example.recetaypunto

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recetaypunto.auth.AuthUiState
import com.example.recetaypunto.auth.mensajeAuth
import com.example.recetaypunto.data.AuthRepository
import com.example.recetaypunto.ui.auth.LoginScreen
import com.example.recetaypunto.ui.auth.RecuperarScreen
import com.example.recetaypunto.ui.auth.RegistroScreen
import kotlinx.coroutines.launch

@Composable
fun AppNav(
    recetaViewModel: RecetaViewModel = viewModel()
) {
    val repo = remember { AuthRepository() }
    val nav = rememberNavController()
    val scope = rememberCoroutineScope()
    var estado by remember { mutableStateOf<AuthUiState>(AuthUiState.Reposo) }

    val uiState = recetaViewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    // Mensajes del Snackbar (alta, edición y borrado)
    LaunchedEffect(uiState.mensaje) {
        uiState.mensaje?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            recetaViewModel.onMensajeMostrado()
        }
    }

    fun irA(ruta: String) {
        estado = AuthUiState.Reposo
        nav.navigate(ruta)
    }

    // Cambio entre áreas principales (barra inferior y menú lateral)
    val navegarA: (String) -> Unit = { ruta ->
        nav.navigate(ruta) {
            popUpTo(Rutas.MIS_RECETAS) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    // Cierra sesión y vacía la pila para que Atrás no vuelva a una pantalla protegida
    val cerrarSesion: () -> Unit = {
        repo.cerrarSesion()
        estado = AuthUiState.Reposo
        nav.navigate(Rutas.LOGIN) {
            popUpTo(nav.graph.id) { inclusive = true }
        }
    }

    NavHost(
        navController = nav,
        startDestination = if (repo.haySesion) Rutas.MIS_RECETAS else Rutas.LOGIN
    ) {
        // ---------- Acceso ----------
        composable(Rutas.LOGIN) {
            LoginScreen(
                estado = estado,
                onLogin = { email, pass ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.iniciarSesion(email, pass)
                            .onSuccess {
                                estado = AuthUiState.Reposo
                                nav.navigate(Rutas.MIS_RECETAS) {
                                    popUpTo(Rutas.LOGIN) { inclusive = true }
                                }
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onIrRegistro = { irA(Rutas.REGISTRO) },
                onIrRecuperar = { irA(Rutas.RECUPERAR) }
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroScreen(
                estado = estado,
                onRegistrar = { email, pass ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.registrar(email, pass)
                            .onSuccess {
                                estado = AuthUiState.Reposo
                                nav.navigate(Rutas.MIS_RECETAS) {
                                    popUpTo(Rutas.LOGIN) { inclusive = true }
                                }
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onVolver = {
                    estado = AuthUiState.Reposo
                    nav.popBackStack()
                }
            )
        }

        composable(Rutas.RECUPERAR) {
            RecuperarScreen(
                estado = estado,
                onEnviar = { email ->
                    estado = AuthUiState.Cargando
                    scope.launch {
                        repo.recuperarPassword(email)
                            .onSuccess {
                                estado = AuthUiState.Exito(
                                    "Si el correo está registrado, recibirás un mensaje para restablecer tu contraseña."
                                )
                            }
                            .onFailure { estado = AuthUiState.Error(it.mensajeAuth()) }
                    }
                },
                onVolver = {
                    estado = AuthUiState.Reposo
                    nav.popBackStack()
                }
            )
        }

        // ---------- Áreas principales ----------
        composable(Rutas.MIS_RECETAS) {
            ScaffoldPrincipal(
                titulo = "Mis recetas",
                rutaActual = Rutas.MIS_RECETAS,
                usuario = repo.usuarioActual,
                snackbarHostState = snackbarHostState,
                onNavegar = navegarA,
                onCerrarSesion = cerrarSesion,
                accionesExtra = {
                    IconButton(onClick = { recetaViewModel.onAgregarClick() }) {
                        Icon(Icons.Default.Add, contentDescription = "Añadir receta")
                    }
                }
            ) { padding ->
                PantallaPrincipal(
                    recetas = uiState.listaRecetas,
                    onRecetaClick = { receta -> nav.navigate(Rutas.detalle(receta.id)) },
                    modifier = Modifier.padding(padding)
                )
            }
        }

        composable(Rutas.EXPLORAR) {
            ScaffoldPrincipal(
                titulo = "Recetas comunes",
                rutaActual = Rutas.EXPLORAR,
                usuario = repo.usuarioActual,
                snackbarHostState = snackbarHostState,
                onNavegar = navegarA,
                onCerrarSesion = cerrarSesion
            ) { padding ->
                PantallaComunes(
                    recetas = RecetaComunRepository.getRecetas(),
                    onRecetaClick = { receta -> nav.navigate(Rutas.detalleComun(receta.id)) },
                    modifier = Modifier.padding(padding)
                )
            }
        }

        composable(Rutas.PERFIL) {
            ScaffoldPrincipal(
                titulo = "Perfil",
                rutaActual = Rutas.PERFIL,
                usuario = repo.usuarioActual,
                snackbarHostState = snackbarHostState,
                onNavegar = navegarA,
                onCerrarSesion = cerrarSesion
            ) { padding ->
                PantallaPerfil(
                    usuario = repo.usuarioActual,
                    onCerrarSesion = cerrarSesion,
                    modifier = Modifier.padding(padding)
                )
            }
        }

        // ---------- Detalle ----------
        composable(
            route = Rutas.DETALLE,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entrada ->
            val id = entrada.arguments?.getString("id")
            val receta = uiState.listaRecetas.find { it.id == id }

            if (receta != null) {
                PantallaDetalle(
                    receta = receta,
                    snackbarHostState = snackbarHostState,
                    onVolver = { nav.popBackStack() },
                    onEditar = { recetaViewModel.onEditarClick(receta) },
                    onBorrar = { recetaViewModel.onBorrarClick(receta) }
                )
            } else {
                // La receta se acaba de borrar: vuelve a la lista
                LaunchedEffect(Unit) { nav.popBackStack() }
            }
        }
        composable(
            route = Rutas.DETALLE_COMUN,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entrada ->
            val id = entrada.arguments?.getString("id").orEmpty()
            val receta = RecetaComunRepository.getRecetaById(id)

            if (receta != null) {
                PantallaDetalle(
                    receta = receta,
                    snackbarHostState = snackbarHostState,
                    onVolver = { nav.popBackStack() }
                )
            } else {
                LaunchedEffect(Unit) { nav.popBackStack() }
            }
        }
    }


    // Diálogos: se dibujan encima de la pantalla visible
    uiState.recetaABorrar?.let { recetaABorrar ->
        ConfirmDeleteDialog(
            receta = recetaABorrar,
            onDismiss = { recetaViewModel.onCerrarDialogoBorrado() },
            onConfirm = { recetaViewModel.onConfirmarBorrado() }
        )
    }

    if (uiState.dialogoAltaAbierto) {
        AddEditRecetaDialog(
            onDismiss = { recetaViewModel.onCerrarDialogoAlta() },
            onConfirm = { nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen ->
                recetaViewModel.onInsertarReceta(
                    nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen
                )
            }
        )
    }

    uiState.recetaAEditar?.let { recetaAEditar ->
        AddEditRecetaDialog(
            recetaAEditar = recetaAEditar,
            onDismiss = { recetaViewModel.onCerrarDialogoEdicion() },
            onConfirm = { nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen ->
                recetaViewModel.onActualizarReceta(
                    recetaAEditar.id, nombre, categoria, tiempo, dificultad,
                    ingredientes, descripcion, imagen
                )
            }
        )
    }
}