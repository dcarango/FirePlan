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

        var plan: Plan
        var listaAux = mutableListOf<Plan>()

        _menuState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val documents = db.collection("Planes")
                .whereEqualTo("nombre",_menuState.value.nombre)
                .get()
                .await()

            //listaAux = documents.toObjects<Plan>() as MutableList<Plan>

            for (document in documents) {
                plan = Plan()
                plan = document.toObject(Plan::class.java)
                listaAux.add(plan)
            }

            if (documents.isEmpty) {
               _menuState.update { it.copy(errorMessage = "No hay planes para mostrar.") }
            }

            _menuState.update { it.copy(
                isLoading = false,
                listaPlanes = listaAux
            ) }
        }
    }

}