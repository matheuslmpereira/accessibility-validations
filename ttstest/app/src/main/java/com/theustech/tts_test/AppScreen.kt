package com.theustech.tts_test

import com.theustech.tts_test.fruit.Fruit

sealed interface AppScreen {
    data object Login : AppScreen
    data object FruitList : AppScreen
    data class FruitDetail(val fruit: Fruit) : AppScreen
}