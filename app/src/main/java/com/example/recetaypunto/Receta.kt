package com.example.recetaypunto

data class Receta(
    val id: String = java.util.UUID.randomUUID().toString(),
    val nombre: String,
    val categoria: String,
    val tiempo: String,        // minutos
    val dificultad: String,
    val ingredientes: String,
    val descripcion: String,
    val imagen: String         // URL de la imagen
)
