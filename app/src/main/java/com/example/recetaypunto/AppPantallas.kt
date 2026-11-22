package com.example.recetaypunto

import androidx.activity.compose.BackHandler
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppPantallas(
    viewModel: RecetaViewModel = viewModel()
) {
    val uiState = viewModel.uiState
    val snackbarHostState = remember { SnackbarHostState() }

    // Mensajes del Snackbar
    LaunchedEffect(uiState.mensaje) {
        uiState.mensaje?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.onMensajeMostrado()
        }
    }

    // Receta cuyo detalle se muestra (null = se muestra la lista)
    val receta = uiState.listaRecetas.find { it.id == uiState.recetaSeleccionadaId }

    // Atrás desde el detalle vuelve a la lista sin cerrar la app
    BackHandler(enabled = receta != null) {
        viewModel.onVolverALista()
    }

    if (receta == null) {
        PantallaPrincipal(
            recetas = uiState.listaRecetas,
            snackbarHostState = snackbarHostState,
            onRecetaClick = { viewModel.onRecetaClick(it) },
            onAddClick = { viewModel.onAgregarClick() }
        )
    } else {
        PantallaDetalle(
            receta = receta,
            snackbarHostState = snackbarHostState,
            onVolver = { viewModel.onVolverALista() },
            onEditar = { viewModel.onEditarClick(receta) },
            onBorrar = { viewModel.onBorrarClick(receta) }
        )
    }

    // Diálogos: se dibujan encima de la pantalla visible
    uiState.recetaABorrar?.let { recetaABorrar ->
        ConfirmDeleteDialog(
            receta = recetaABorrar,
            onDismiss = { viewModel.onCerrarDialogoBorrado() },
            onConfirm = { viewModel.onConfirmarBorrado() }
        )
    }

    if (uiState.dialogoAltaAbierto) {
        AddEditRecetaDialog(
            onDismiss = { viewModel.onCerrarDialogoAlta() },
            onConfirm = { nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen ->
                viewModel.onInsertarReceta(nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen)
            }
        )
    }

    uiState.recetaAEditar?.let { recetaAEditar ->
        AddEditRecetaDialog(
            recetaAEditar = recetaAEditar,
            onDismiss = { viewModel.onCerrarDialogoEdicion() },
            onConfirm = { nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen ->
                viewModel.onActualizarReceta(
                    recetaAEditar.id, nombre, categoria, tiempo, dificultad, ingredientes, descripcion, imagen
                )
            }
        )
    }
}
