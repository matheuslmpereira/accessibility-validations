package com.theustech.tts_test.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    private val _effect = Channel<LoginEffect>()
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.EmailChanged -> {
                _state.update {
                    it.copy(
                        email = intent.value,
                        emailError = null
                    )
                }
            }

            is LoginIntent.PasswordChanged -> {
                _state.update {
                    it.copy(
                        password = intent.value,
                        passwordError = null
                    )
                }
            }

            LoginIntent.SubmitClicked -> submit()
        }
    }

    private fun submit() {
        val current = _state.value

        val emailError = if (current.email.isBlank()) {
            "Informe o e-mail"
        } else null

        val passwordError = if (current.password.isBlank()) {
            "Informe a senha"
        } else null

        if (emailError != null || passwordError != null) {
            _state.update {
                it.copy(
                    emailError = emailError,
                    passwordError = passwordError
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            delay(800)

            _state.update { it.copy(isLoading = false) }
            _effect.send(LoginEffect.NavigateToHome)
        }
    }
}