package com.theustech.tts_test.fruit

val mockFruits: List<Fruit> = buildList {
    val baseFruits = listOf(
        "Maçã",
        "Banana",
        "Laranja",
        "Uva",
        "Manga",
        "Abacaxi",
        "Morango",
        "Melancia",
        "Pera",
        "Kiwi"
    )

    repeat(100) { index ->
        val name = baseFruits[index % baseFruits.size]

        add(
            Fruit(
                id = index + 1,
                name = "$name ${index + 1}",
                description = "Descrição acessível da fruta $name número ${index + 1}.",
                imageUrl = "https://picsum.photos/seed/fruit-${index + 1}/600/400"
            )
        )
    }
}