package com.example.recetaypunto

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

object Rutas {
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR = "recuperar"
    const val MIS_RECETAS = "mis_recetas"
    const val EXPLORAR = "explorar"
    const val PERFIL = "perfil"
    const val DETALLE = "detalle/{id}"

    fun detalle(id: String) = "detalle/$id"
}

data class DestinoPrincipal(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

// Áreas principales: barra inferior y menú lateral
val destinosPrincipales = listOf(
    DestinoPrincipal(Rutas.MIS_RECETAS, "Mis recetas", Icons.Default.Home),
    DestinoPrincipal(Rutas.EXPLORAR, "Explorar", Icons.Default.Search),
    DestinoPrincipal(Rutas.PERFIL, "Perfil", Icons.Default.Person)
)