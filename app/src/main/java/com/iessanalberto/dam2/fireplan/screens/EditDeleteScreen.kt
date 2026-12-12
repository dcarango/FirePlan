package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iessanalberto.dam2.fireplan.views.EditDeleteViewModel
import com.iessanalberto.dam2.probandologinfirebase.navigation.AppScreens

@Composable
fun EditDeleteScreen ( onBackButton: () -> Unit,
                       id: String
) {
    Scaffold() { innerPadding ->
        EditDeleteBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            id = id
        )
    }
}

@Composable
fun EditDeleteBodyContent (
    modifier: Modifier,
    onBackButton: () -> Unit,
    id: String
) {

    // MVVM
    val editDeleteViewModel: EditDeleteViewModel = viewModel()
    val editDeleteState by editDeleteViewModel.editDeleteState.collectAsState()

    LaunchedEffect(Unit) {
        editDeleteViewModel.buscarPlan(id)
    }

    if (editDeleteState.isLoading) {
        CircularProgressIndicator()
    } else {
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            // Campos para editar
            OutlinedTextField(
                value = editDeleteState.nombre,
                onValueChange = { texto -> editDeleteViewModel.onNombreChanged(texto)},
                label = {Text(text = "Nombre")}
            )
            OutlinedTextField(
                value = editDeleteState.descripcion,
                onValueChange = { texto -> editDeleteViewModel.onDescripcionChanged(texto)},
                label = {Text(text = "Descripción")}
            )
            OutlinedTextField(
                value = editDeleteState.presupuesto,
                onValueChange = { texto -> editDeleteViewModel.onPresupuestoChanged(texto)},
                label = {Text(text = "Presupuesto")}
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {}
        ) {
            Text(text = "Guardar")
        }
        Button(
            onClick = {}
        ) {
            Text(text = "Cancelar")
        }
    }
}