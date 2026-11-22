package com.example.recetaypunto

data class RecetaUiState(
    val listaRecetas: List<Receta> = emptyList(),
    val recetaSeleccionadaId: String? = null,
    val recetaAEditar: Receta? = null,
    val recetaABorrar: Receta? = null,
    val dialogoAltaAbierto: Boolean = false,
    val mensaje: String? = null
)
