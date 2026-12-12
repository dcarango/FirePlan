package com.iessanalberto.dam2.fireplan.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObjects
import com.iessanalberto.dam2.fireplan.models.Plan
import com.iessanalberto.dam2.fireplan.states.MenuState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class MenuViewModel: ViewModel() {
    private val _menuState = MutableStateFlow(MenuState())
    val menuState: StateFlow<MenuState> = _menuState.asStateFlow()

    val db = Firebase.firestore

    // Funciones para actualizar estados -
    fun onNombreChanged (nombre: String ) {
        _menuState.update { it.copy(nombre = nombre)  }
    }
    // TODO el resto de estados para la busqueda.

    // Funciones de negocio
    fun buscar() {
        _menuState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            try {
                val documents = if (_menuState.value.nombre.isBlank()) {
                    db.collection("Planes").get().await()
                } else {
                    db.collection("Planes").whereEqualTo("nombre",_menuState.value.nombre).get().await()
                }

                val listaAux = documents.toObjects<Plan>()
                _menuState.update { it.copy(
                    isLoading = false,
                    listaPlanes = listaAux,
                    errorMessage = if (listaAux.isEmpty()) "No hay planes para mostrar." else ""
                ) }
                //if (listaAux.isEmpty()) {
                //    _menuState.update { it.copy(errorMessage = "No hay planes para mostrar.") }
                //}
            } catch (excepcion: Exception) {
                _menuState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al buscar planes: ${excepcion.message}"
                    )
                }
            }
        }
    }
}