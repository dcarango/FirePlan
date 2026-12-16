package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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
import com.iessanalberto.dam2.fireplan.components.PlanCard
import com.iessanalberto.dam2.fireplan.views.MenuViewModel

@Composable
fun MainScreen( onBackButton: () -> Unit, onCardPress: (String) -> Unit ){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton( onClick = { /**Nav***/ }) {
                Icon(imageVector = Icons.Filled.AddCircle , contentDescription = "Nuevo plan")
            }
        }
    ) { innerPadding ->
        MainScreenBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            onCardPress = onCardPress
        )
    }
}

@Composable
fun MainScreenBodyContent(
    modifier: Modifier,
    onBackButton: () -> Unit,
    onCardPress: (String) -> Unit ) {

    val menuViewModel: MenuViewModel = viewModel()
    val menuState by menuViewModel.menuState.collectAsState()

    LaunchedEffect(Unit) {
        menuViewModel.buscar()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = menuState.nombre,
            onValueChange = {menuViewModel.onNombreChanged(nombre = it)},
            label = {Text(text = "Introduce nombre")}
        )
        Spacer(modifier = Modifier.height(30.dp))

        // CircularProgress
        if (menuState.isLoading) {
            CircularProgressIndicator()
        } else {
            // Mensaj en caso de estar vacío
            if (menuState.listaPlanes.isEmpty()) {
                Spacer(modifier = Modifier.height(32.dp))
                Text(text = menuState.errorMessage)
            } else {
                // LazyColum
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(menuState.listaPlanes) {
                            plan ->
                        PlanCard(plan = plan, onClick = {onCardPress(plan.id)})
                    }
                }
            }
        }
    }
}