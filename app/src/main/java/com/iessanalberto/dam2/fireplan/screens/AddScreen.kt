package com.iessanalberto.dam2.fireplan.screens

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iessanalberto.dam2.fireplan.states.AddState
import com.iessanalberto.dam2.fireplan.views.AddViewModel

@Composable
fun AddScreen (
    onBackButton: () -> Unit
) {
    // Variables
    var context = LocalContext.current
    // MVVM
    val addViewModel: AddViewModel = viewModel()
    val addState by addViewModel.addState.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        innerPadding ->
        AddBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            addViewModel = addViewModel,
            addState = addState,
            context = context
        )
    }
}

@Composable
fun AddBodyContent (
    modifier: Modifier,
    onBackButton: () -> Unit,
    addViewModel: AddViewModel,
    addState: AddState,
    context: Context
) {
    if (addState.isLoading){
        CircularProgressIndicator()
    } else {
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement =  Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Campos para editar
            OutlinedTextField(
                value = addState.nombre,
                onValueChange = { texto -> addViewModel.onNombreChanged(texto)},
                label = {Text(text = "Nombre")}
            )
            OutlinedTextField(
                value = addState.descripcion,
                onValueChange = { texto -> addViewModel.onDescripcionChanged(texto)},
                label = {Text(text = "Descripción")}
            )
            OutlinedTextField(
                value = addState.sitio,
                onValueChange = { texto -> addViewModel.onSitioChanged(texto)},
                label = {Text(text = "Sitio")}
            )
            OutlinedTextField(
                value = addState.presupuesto,
                onValueChange = { texto -> addViewModel.onPresupuestoChanged(texto)},
                label = {Text(text = "Presupuesto")}
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                enabled = addState.nombre.isNotBlank() && addState.sitio.isNotBlank() && addState.descripcion.isNotBlank() && addState.presupuesto.isNotBlank(),
                onClick = {
                    addViewModel.insertar()
                    onBackButton()
                }
            ) {
                Text(text = "Guardar")
            }
            Button(
                onClick = { onBackButton() }
            ) {
                Text(text = "Cancelar")
            }
        }
    }
}