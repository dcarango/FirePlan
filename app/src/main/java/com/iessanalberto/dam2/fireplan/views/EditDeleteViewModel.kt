package com.iessanalberto.dam2.fireplan.views

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject
import com.iessanalberto.dam2.fireplan.models.Plan
import com.iessanalberto.dam2.fireplan.states.EditDeleteState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class EditDeleteViewModel: ViewModel() {
    private val _editDeleteState = MutableStateFlow(EditDeleteState())
    val editDeleteState: StateFlow<EditDeleteState> = _editDeleteState.asStateFlow()

    val db = Firebase.firestore

    // Funciones para actualizar estados -
    fun onNombreChanged (nombre: String) {
        _editDeleteState.update { it.copy(nombre = nombre) }
    }
    fun onDescripcionChanged (descripcion: String) {
        _editDeleteState.update { it.copy(descripcion = descripcion) }
    }
    fun onSitioChanged (sitio: String) {
        _editDeleteState.update { it.copy(sitio = sitio) }
    }
    fun onPresupuestoChanged (presupuesto: String) {
        _editDeleteState.update { it.copy(presupuesto=presupuesto) }
    }

    // Funciones de negocio
    // - Función que busca una cita por su id en Firebase, el id se pasa de la ventana
    fun buscarPlan (id: String) {
        _editDeleteState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val document =db.collection("Planes")
                    .document(id)
                    .get()
                    .await()

                val plan = document.toObject<Plan>()
                if (plan != null) {
                    _editDeleteState.update {
                        it.copy(
                            isLoading = false,
                            nombre = plan.nombre,
                            descripcion = plan.descripcion,
                            presupuesto = plan.presupuesto,
                            sitio = plan.sitio
                        )
                    }
                }
            } catch (exception: Exception) {
                _editDeleteState.update { it.copy(
                    isLoading = false,
                    errorMessage = "Error al cargar el plan selecionado: ${exception.message}") }
            }
        }
    }


    fun actualizar() {

        _editDeleteState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                var state = _editDeleteState.value


            } catch (exception: Exception) {

            }
        }
    }
}