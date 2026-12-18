package com.iessanalberto.dam2.fireplan.views

import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.iessanalberto.dam2.fireplan.states.RegisterState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RegisterViewModel: ViewModel() {
    private val _registerState = MutableStateFlow(RegisterState())
    val registerState: StateFlow<RegisterState> = _registerState.asStateFlow()

    private lateinit var auth: FirebaseAuth
    init {
        auth = Firebase.auth
    }

    // Funciones para actualizar estados -
    fun onUsuarioChanged (usuario: String) {
        _registerState.update { currentState ->
            currentState.copy(usuario = usuario)
        }
    }
    fun onEmailChanged (email: String) {
        _registerState.update { currentState ->
            currentState.copy(email = email)
        }
    }
    fun onPasswordChanged (password: String) {
        _registerState.update { currentState ->
            currentState.copy(password = password)
        }
    }
    fun onConfirmPasswordChanged (confirmPassword: String) {
        _registerState.update { currentState ->
            currentState.copy(confirmPassword = confirmPassword)
        }
    }
    fun clearErrorMessage () {
        _registerState.update { it.copy(errorMessage = "")}
    }
}