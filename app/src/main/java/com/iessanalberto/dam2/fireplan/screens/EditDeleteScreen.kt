package com.iessanalberto.dam2.fireplan.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import android.content.Context
import com.iessanalberto.dam2.fireplan.states.EditDeleteState
import com.iessanalberto.dam2.fireplan.views.EditDeleteViewModel

@Composable
fun EditDeleteScreen ( onBackButton: () -> Unit,
                       id: String
) {
    // Variables
    var showDialog by remember { mutableStateOf(false) }
    var context = LocalContext.current
    // MVVM
    val editDeleteViewModel: EditDeleteViewModel = viewModel()
    val editDeleteState by editDeleteViewModel.editDeleteState.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
    bottomBar = {
        BottomAppBar (
            actions = {},
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        showDialog = true
                    },
                    containerColor = BottomAppBarDefaults.bottomAppBarFabColor,
                    elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation()
                ) {
                    Icon(imageVector = Icons.Filled.Delete,
                        contentDescription = "Borrar plan")
                }
            }
        )
    }
    ) { innerPadding ->
        EditDeleteBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            id = id,
            editDeleteState = editDeleteState,
            editDeleteViewModel = editDeleteViewModel,
           context = context ) }

    if (showDialog) {
        AlertDialog(
            icon = {Icon(imageVector = Icons.Filled.Delete,
                contentDescription = "Confirmar borrado")},
            title = {Text(text = "Confirmar borrado")},
            text = {Text(text = "¿Estás seguro? ${editDeleteState.nombre}?")},
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        editDeleteViewModel.eliminar(id)
                        onBackButton()
                    }
                ) {
                    Text(text = "Confirmar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        // Aqui cancelar
                        showDialog = false
                    }
                ) {
                    Text(text = "Cancelar")
                }
            }
        )
    }
}

@Composable
fun EditDeleteBodyContent (
    modifier: Modifier,
    onBackButton: () -> Unit,
    id: String,
    editDeleteViewModel: EditDeleteViewModel,
    editDeleteState: EditDeleteState,
    context: Context
) {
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
                value = editDeleteState.sitio,
                onValueChange = { texto -> editDeleteViewModel.onSitioChanged(texto)},
                label = {Text(text = "Sitio")}
            )
            OutlinedTextField(
                value = editDeleteState.presupuesto,
                onValueChange = { texto -> editDeleteViewModel.onPresupuestoChanged(texto)},
                label = {Text(text = "Presupuesto")}
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = {
                    editDeleteViewModel.actualizar(id)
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

        // Toast con el feedback/errores
        if (editDeleteState.errorMessage.isNotBlank()) {
            Toast.makeText(context,editDeleteState.errorMessage, Toast.LENGTH_SHORT).show()
            editDeleteViewModel.clearErrorMessage()
        }
    }
}