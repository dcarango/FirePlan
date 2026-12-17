package com.iessanalberto.dam2.fireplan.screens

import android.widget.Toast
import androidx.compose.foundation.content.contentReceiver
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iessanalberto.dam2.fireplan.views.LoginViewModel
import kotlin.compareTo


/**
 * Author: Daniel Cardona.
 * Date: 04/12/26
 * Nombre: FireApp
 * Description: Aplicación gestionar planes y quedadas.
 *
 * A tener en cuenta:
 * Se utiliza Firebase para la autentificación de usuarios, importate agregar
 * los imports del build.gradle a nivel de proyect y module, además del google.json
 */

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, onRegisterButton: () -> Unit, onPasswordForget: () -> Unit) {
    Scaffold() {innerPadding ->
        LoginBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onLoginSuccess = onLoginSuccess,
            onRegisterButton = onRegisterButton,
            onPasswordForget = onPasswordForget
            )
    }
}

@Composable
fun LoginBodyContent(
    modifier: Modifier,
    onLoginSuccess: () -> Unit,
    onRegisterButton: () -> Unit,
    onPasswordForget: () -> Unit
) {

    val context = LocalContext.current
    val loginViewModel: LoginViewModel = viewModel()
    val loginState by loginViewModel.loginState.collectAsState()

    LaunchedEffect(loginState.isLogged) {
        if (loginState.isLogged) {
            onLoginSuccess()
        }
    }

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        // Logo

        // Letra de "FirePlan"
        // TODO

        OutlinedTextField(
            value = loginState.usuario,
            label = { Text(text = "Introduce usuario") },
            onValueChange = {loginViewModel.onUsuarioChanged(usuario = it)}
        )
        OutlinedTextField(
            value = loginState.password,
            label = { Text(text = "Introduce contraseña") },
            onValueChange = {loginViewModel.onPasswordChanged(password = it)}
        )
        Spacer(modifier = Modifier.height(20.dp))

        if (loginState.isLoading) { // Si está cargado, muestra el circular progress, si no botón conectar
            CircularProgressIndicator()
        } else {
            Row(
                modifier = Modifier.padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Btn conectar
                Button(
                    enabled = loginState.usuario.isNotBlank() && loginState.password.isNotBlank(), // el boton se habilita solo si tiene campos
                    onClick = {
                        loginViewModel.conectar()
                    }) {
                    Text(text = "Conectar")
                }
                // Btn registrar
                Button(
                    onClick = {
                        onRegisterButton()
                    }) {
                    Text(text = "Registrar")
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            TextButton(
                onClick = { onPasswordForget() }
            ) {
                Text(text = "¿Olvidaste tu contraseña?")
            }

        }
        if (loginState.errorMessage.isNotBlank()) {
            Toast.makeText(context,loginState.errorMessage, Toast.LENGTH_SHORT).show()
            loginViewModel.clearErrorMessage() // Una vez mostrado lo limpiamos
            if (loginState.numIntentos >=100) { // TODO num intentos
                Toast.makeText(context,"Has superado el número de intentos", Toast.LENGTH_SHORT).show()
                System.exit(10)
            }
        }
    }

}