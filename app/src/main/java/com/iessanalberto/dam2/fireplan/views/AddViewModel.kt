package com.iessanalberto.dam2.fireplan.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.iessanalberto.dam2.fireplan.models.Plan
import com.iessanalberto.dam2.fireplan.states.AddState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AddViewModel: ViewModel() {
    private val _addState = MutableStateFlow(AddState())
    val addState: StateFlow<AddState> = _addState.asStateFlow()

    val db = Firebase.firestore

    // Funciones para actualizar estados -
    fun onNombreChanged (nombre: String) {
        _addState.update { it.copy(nombre = nombre) }
    }
    fun onDescripcionChanged (descripcion: String) {
        _addState.update { it.copy(descripcion = descripcion) }
    }
    fun onSitioChanged (sitio: String) {
        _addState.update { it.copy(sitio = sitio) }
    }
    fun onPresupuestoChanged (presupuesto: String) {
        _addState.update { it.copy(presupuesto=presupuesto) }
    }
    fun clearErrorMessage() {
        _addState.update { it.copy(errorMessage = "") }
    }

    // Funciones de negocio
    fun insertar() {
        _addState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                var state = _addState.value
                val plan = Plan(
                    nombre = state.nombre,
                    descripcion = state.descripcion,
                    sitio = state.sitio,
                    presupuesto = state.presupuesto
                )
                db.collection("Planes").add(plan).await()
                _addState.update { it.copy(isLoading = false) }
            } catch (exception: Exception) {
                _addState.update { it.copy(errorMessage = "Algo fue mal ${exception.message}",
                    isLoading = false) }
            }
        }
    }
}