package com.iessanalberto.dam2.fireplan.views

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.auth
import com.iessanalberto.dam2.fireplan.states.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlin.inc

class LoginViewModel: ViewModel() {
    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    private lateinit var auth: FirebaseAuth
    init {
        auth = Firebase.auth
    }

    // Funciones para actualizar estados -
    fun onUsuarioChanged (usuario: String) {
        _loginState.update { currentState ->
            currentState.copy(usuario = usuario)
        }
    }
    fun clearErrorMessage () {
        _loginState.update { it.copy(errorMessage = "")}
    }
    fun onPasswordChanged(password: String){
        _loginState.update { it.copy(password = password) }
    }

    // Funciones de negocio
    fun conectar () {
        _loginState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val currenState = _loginState.value
            try {
                auth.signInWithEmailAndPassword(currenState.usuario,currenState.password)
                    .await()
                _loginState.update { it.copy(
                    isLogged = true,
                    isLoading = false
                ) }
                // Excepcion que controla que sea un correo
            }  catch (exception: FirebaseAuthInvalidCredentialsException ) {
                _loginState.update { it.copy(
                    isLoading = false,
                    errorMessage = "Usuario/contraseña mal escritos",
                    numIntentos = currenState.numIntentos.inc()
                ) }
                // Excepcion que controla que user y pass los encuentre
            } catch (exception: FirebaseException) {
                _loginState.update { it.copy(
                    isLoading = false,
                    errorMessage = "Usuario/contraseña incorrectos",
                    numIntentos = currenState.numIntentos.inc()
                ) }
            }
                // Excepcion que controla el resto de excepciones
            catch (exception: Exception) {
                Log.e("DANI",exception.toString())
                _loginState.update { it.copy(
                    isLoading = false,
                    errorMessage = "Something is wrong"
                ) }
            }
        }
    }

}