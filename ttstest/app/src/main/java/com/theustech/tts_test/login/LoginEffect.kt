package com.theustech.tts_test.login

sealed interface LoginEffect {
    data object NavigateToHome : LoginEffect
    data class ShowMessage(val message: String) : LoginEffect
}