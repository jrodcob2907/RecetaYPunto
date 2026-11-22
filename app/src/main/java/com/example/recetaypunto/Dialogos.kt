package com.example.recetaypunto

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ConfirmDeleteDialog(
    receta: Receta,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Eliminar receta") },
        text = { Text("¿Seguro que quieres eliminar ${receta.nombre}?") },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String? = null,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = singleLine,
        minLines = minLines,
        isError = error != null,
        supportingText = if (error != null) {
            { Text(error) }
        } else {
            null
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun AddEditRecetaDialog(
    recetaAEditar: Receta? = null,
    onDismiss: () -> Unit,
    onConfirm: (
        nombre: String,
        categoria: String,
        tiempo: String,
        dificultad: String,
        ingredientes: String,
        descripcion: String,
        imagen: String
    ) -> Unit
) {
    var nombre by remember { mutableStateOf(recetaAEditar?.nombre ?: "") }
    var categoria by remember { mutableStateOf(recetaAEditar?.categoria ?: "") }
    var tiempo by remember { mutableStateOf(recetaAEditar?.tiempo ?: "") }
    var dificultad by remember { mutableStateOf(recetaAEditar?.dificultad ?: "") }
    var ingredientes by remember { mutableStateOf(recetaAEditar?.ingredientes ?: "") }
    var descripcion by remember { mutableStateOf(recetaAEditar?.descripcion ?: "") }
    var imagen by remember { mutableStateOf(recetaAEditar?.imagen ?: "") }

    var showErrors by remember { mutableStateOf(false) }

    val nombreError = if (nombre.isBlank()) "El nombre es obligatorio" else null
    val categoriaError = if (categoria.isBlank()) "La categoría es obligatoria" else null
    val tiempoError = when {
        tiempo.isBlank() -> "El tiempo es obligatorio"
        tiempo.any { !it.isDigit() } -> "Solo se admiten números"
        tiempo.toIntOrNull() == null || tiempo.toInt() <= 0 -> "Introduce un número mayor que 0"
        else -> null
    }
    val dificultadError = if (dificultad.isBlank()) "La dificultad es obligatoria" else null
    val ingredientesError = if (ingredientes.isBlank()) "Los ingredientes son obligatorios" else null
    val descripcionError = if (descripcion.isBlank()) "La descripción es obligatoria" else null

    val isFormValid = nombreError == null && categoriaError == null &&
        tiempoError == null && dificultadError == null &&
        ingredientesError == null && descripcionError == null

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (recetaAEditar == null) "Nueva receta" else "Editar receta")
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FormField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = "Nombre *",
                    error = if (showErrors) nombreError else null
                )
                FormField(
                    value = categoria,
                    onValueChange = { categoria = it },
                    label = "Categoría (postre, carne...) *",
                    error = if (showErrors) categoriaError else null
                )
                FormField(
                    value = tiempo,
                    onValueChange = { tiempo = it },
                    label = "Tiempo en minutos *",
                    error = if (showErrors) tiempoError else null
                )
                FormField(
                    value = dificultad,
                    onValueChange = { dificultad = it },
                    label = "Dificultad (Fácil, Media, Difícil) *",
                    error = if (showErrors) dificultadError else null
                )
                FormField(
                    value = ingredientes,
                    onValueChange = { ingredientes = it },
                    label = "Ingredientes *",
                    error = if (showErrors) ingredientesError else null,
                    singleLine = false,
                    minLines = 2
                )
                FormField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = "Descripción / preparación *",
                    error = if (showErrors) descripcionError else null,
                    singleLine = false,
                    minLines = 3
                )
                FormField(
                    value = imagen,
                    onValueChange = { imagen = it },
                    label = "URL de la imagen"
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (isFormValid) {
                        onConfirm(
                            nombre.trim(), categoria.trim(), tiempo.trim(), dificultad.trim(),
                            ingredientes.trim(), descripcion.trim(), imagen.trim()
                        )
                    } else {
                        showErrors = true
                    }
                }
            ) {
                Text(if (recetaAEditar == null) "Guardar" else "Actualizar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
