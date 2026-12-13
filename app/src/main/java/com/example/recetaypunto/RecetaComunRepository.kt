package com.example.recetaypunto

object RecetaComunRepository {
    private val recetas = listOf(
        Receta(
            id = "comun-1",
            nombre = "Gazpacho andaluz",
            categoria = "Entrante",
            tiempo = "15",
            dificultad = "Fácil",
            ingredientes = "1 kg de tomates, 1 pepino, 1 pimiento verde, 1 diente de ajo, aceite, vinagre y sal",
            descripcion = "Tritura todas las verduras con el aceite, el vinagre y la sal hasta obtener una crema fina. Cuélalo si quieres y sírvelo muy frío.",
            imagen = "https://picsum.photos/id/102/300/300"
        ),
        Receta(
            id = "comun-2",
            nombre = "Gambas al ajillo",
            categoria = "Tapa",
            tiempo = "15",
            dificultad = "Fácil",
            ingredientes = "400 g de gambas, 4 dientes de ajo, 1 guindilla, aceite de oliva y perejil",
            descripcion = "Dora los ajos laminados con la guindilla en abundante aceite. Añade las gambas y cocínalas un par de minutos. Termina con perejil y sirve en la misma cazuela.",
            imagen = "https://picsum.photos/id/292/300/300"
        ),
        Receta(
            id = "comun-3",
            nombre = "Huevos a la flamenca",
            categoria = "Plato principal",
            tiempo = "35",
            dificultad = "Media",
            ingredientes = "4 huevos, tomate frito, guisantes, chorizo, jamón y pimiento rojo",
            descripcion = "Reparte el sofrito de tomate con los guisantes, el chorizo y el jamón en cazuelitas de barro. Casca un huevo en cada una y hornea hasta que cuaje la clara.",
            imagen = "https://picsum.photos/id/312/300/300"
        ),
        Receta(
            id = "comun-4",
            nombre = "Pescaíto frito",
            categoria = "Plato principal",
            tiempo = "30",
            dificultad = "Media",
            ingredientes = "500 g de pescado variado, harina de trigo, aceite de oliva y sal",
            descripcion = "Enharina el pescado limpio y fríelo en aceite muy caliente por tandas. Escúrrelo sobre papel y sírvelo enseguida con limón.",
            imagen = "https://picsum.photos/id/425/300/300"
        ),
        Receta(
            id = "comun-5",
            nombre = "Torrijas",
            categoria = "Postre",
            tiempo = "40",
            dificultad = "Fácil",
            ingredientes = "8 rebanadas de pan, 500 ml de leche, canela, 2 huevos, azúcar y aceite",
            descripcion = "Empapa el pan en leche con canela, pásalo por huevo batido y fríelo. Escúrrelo y reboza las torrijas en azúcar y canela.",
            imagen = "https://picsum.photos/id/429/300/300"
        ),
        Receta(
            id = "comun-6",
            nombre = "Arroz con leche",
            categoria = "Postre",
            tiempo = "60",
            dificultad = "Fácil",
            ingredientes = "150 g de arroz, 1 l de leche, 1 rama de canela, piel de limón y 100 g de azúcar",
            descripcion = "Cuece el arroz en agua unos minutos y escúrrelo. Añade la leche, la canela y el limón y cocina a fuego suave removiendo. Endulza al final y deja enfriar.",
            imagen = "https://picsum.photos/id/493/300/300"
        )
    )

    fun getRecetas(): List<Receta> = recetas

    fun getRecetaById(id: String): Receta? = recetas.find { it.id == id }
}