package com.example.recetaypunto

object RecetaRepository {
    private val recetas = mutableListOf(
        Receta(
            nombre = "Tortilla de patatas",
            categoria = "Plato principal",
            tiempo = "40",
            dificultad = "Media",
            ingredientes = "5 patatas, 6 huevos, 1 cebolla, aceite de oliva y sal",
            descripcion = "Pela y corta las patatas y la cebolla en láminas finas. Fríelas a fuego medio hasta que estén tiernas. Mézclalas con los huevos batidos y sal, y cuaja la tortilla por ambos lados en la sartén.",
            imagen = "https://picsum.photos/id/1060/300/300"
        ),
        Receta(
            nombre = "Salmorejo cordobés",
            categoria = "Entrante",
            tiempo = "15",
            dificultad = "Fácil",
            ingredientes = "1 kg de tomates maduros, 200 g de pan, 1 diente de ajo, 100 ml de aceite y sal",
            descripcion = "Tritura los tomates con el ajo y la sal. Añade el pan y vuelve a triturar. Incorpora el aceite poco a poco hasta emulsionar y sirve frío con jamón y huevo cocido.",
            imagen = "https://picsum.photos/id/1011/300/300"
        ),
        Receta(
            nombre = "Lentejas de la abuela",
            categoria = "Plato principal",
            tiempo = "50",
            dificultad = "Media",
            ingredientes = "300 g de lentejas, 1 chorizo, 2 zanahorias, 1 cebolla y 1 hoja de laurel",
            descripcion = "Sofríe la cebolla y la zanahoria. Añade las lentejas, el chorizo y el laurel, cubre con agua y cuece unos 40 minutos. Rectifica de sal y deja reposar antes de servir.",
            imagen = "https://picsum.photos/id/1025/300/300"
        ),
        Receta(
            nombre = "Tarta de queso",
            categoria = "Postre",
            tiempo = "70",
            dificultad = "Media",
            ingredientes = "600 g de queso crema, 200 ml de nata, 4 huevos, 150 g de azúcar y 1 cucharada de harina",
            descripcion = "Mezcla todos los ingredientes hasta obtener una crema lisa y viértela en un molde forrado con papel de horno. Hornea a 200 °C durante 35-40 minutos y deja enfriar en la nevera unas horas.",
            imagen = "https://picsum.photos/id/1040/300/300"
        )
    )

    fun getRecetas(): List<Receta> = recetas.toList()

    fun getRecetaById(id: String): Receta? = recetas.find { it.id == id }

    fun addReceta(receta: Receta) {
        recetas.add(receta)
    }

    fun updateReceta(receta: Receta) {
        val index = recetas.indexOfFirst { it.id == receta.id }
        if (index != -1) {
            recetas[index] = receta
        }
    }

    fun deleteReceta(id: String) {
        recetas.removeAll { it.id == id }
    }
}
