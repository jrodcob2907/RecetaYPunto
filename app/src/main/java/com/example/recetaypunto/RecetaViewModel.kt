package com.example.recetaypunto

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

private const val IMAGEN_POR_DEFECTO = "https://picsum.photos/id/1043/300/300"

class RecetaViewModel : ViewModel() {

    var uiState by mutableStateOf(RecetaUiState())
        private set

    init {
        uiState = uiState.copy(listaRecetas = RecetaRepository.getRecetas())
    }

    // ---------- Navegación entre lista y detalle ----------

    fun onRecetaClick(receta: Receta) {
        uiState = uiState.copy(recetaSeleccionadaId = receta.id)
    }

    fun onVolverALista() {
        uiState = uiState.copy(recetaSeleccionadaId = null)
    }

    // ---------- Alta ----------

    fun onAgregarClick() {
        uiState = uiState.copy(dialogoAltaAbierto = true)
    }

    fun onCerrarDialogoAlta() {
        uiState = uiState.copy(dialogoAltaAbierto = false)
    }

    fun onInsertarReceta(
        nombre: String,
        categoria: String,
        tiempo: String,
        dificultad: String,
        ingredientes: String,
        descripcion: String,
        imagen: String
    ) {
        val nueva = Receta(
            nombre = nombre,
            categoria = categoria,
            tiempo = tiempo,
            dificultad = dificultad,
            ingredientes = ingredientes,
            descripcion = descripcion,
            imagen = imagen.ifBlank { IMAGEN_POR_DEFECTO }
        )
        RecetaRepository.addReceta(nueva)
        uiState = uiState.copy(
            listaRecetas = RecetaRepository.getRecetas(),
            dialogoAltaAbierto = false,
            mensaje = "Receta '${nueva.nombre}' añadida correctamente"
        )
    }

    // ---------- Edición ----------

    fun onEditarClick(receta: Receta) {
        uiState = uiState.copy(recetaAEditar = receta)
    }

    fun onCerrarDialogoEdicion() {
        uiState = uiState.copy(recetaAEditar = null)
    }

    fun onActualizarReceta(
        id: String,
        nombre: String,
        categoria: String,
        tiempo: String,
        dificultad: String,
        ingredientes: String,
        descripcion: String,
        imagen: String
    ) {
        val existente = RecetaRepository.getRecetaById(id) ?: return
        val actualizada = existente.copy(
            nombre = nombre,
            categoria = categoria,
            tiempo = tiempo,
            dificultad = dificultad,
            ingredientes = ingredientes,
            descripcion = descripcion,
            imagen = imagen.ifBlank { IMAGEN_POR_DEFECTO }
        )
        RecetaRepository.updateReceta(actualizada)
        uiState = uiState.copy(
            listaRecetas = RecetaRepository.getRecetas(),
            recetaAEditar = null,
            mensaje = "Receta actualizada"
        )
    }

    // ---------- Borrado con confirmación ----------

    fun onBorrarClick(receta: Receta) {
        uiState = uiState.copy(recetaABorrar = receta)
    }

    fun onCerrarDialogoBorrado() {
        uiState = uiState.copy(recetaABorrar = null)
    }

    fun onConfirmarBorrado() {
        val objetivo = uiState.recetaABorrar ?: return
        RecetaRepository.deleteReceta(objetivo.id)
        uiState = uiState.copy(
            listaRecetas = RecetaRepository.getRecetas(),
            recetaABorrar = null,
            recetaSeleccionadaId = null,
            mensaje = "Receta '${objetivo.nombre}' borrada"
        )
    }

    // ---------- Mensajes ----------

    fun onMensajeMostrado() {
        uiState = uiState.copy(mensaje = null)
    }
}
