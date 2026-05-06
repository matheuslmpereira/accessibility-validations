package com.theustech.tts_test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.theustech.tts_test.fruit.FruitListScreen
import com.theustech.tts_test.fruit.mockFruits
import com.theustech.tts_test.fruitdetail.FruitDetailScreen
import com.theustech.tts_test.login.LoginScreen
import com.theustech.tts_test.login.LoginViewModel
import com.theustech.tts_test.ui.theme.TtstestTheme
import kotlin.getValue


class MainActivity : ComponentActivity() {

    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TtstestTheme {
                var currentScreen by remember {
                    mutableStateOf<AppScreen>(AppScreen.Login)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when (val screen = currentScreen) {
                        AppScreen.Login -> {
                            LoginScreen(
                                viewModel = loginViewModel,
                                onNavigateToHome = {
                                    currentScreen = AppScreen.FruitList
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        AppScreen.FruitList -> {
                            FruitListScreen(
                                fruits = mockFruits,
                                onFruitClick = { fruit ->
                                    currentScreen = AppScreen.FruitDetail(fruit)
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                        is AppScreen.FruitDetail -> {
                            FruitDetailScreen(
                                fruit = screen.fruit,
                                onBackClick = {
                                    currentScreen = AppScreen.FruitList
                                },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}
