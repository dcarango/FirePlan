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
    fun clearErrorMessage() {
        _editDeleteState.update { it.copy(errorMessage = "") }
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
                    errorMessage = "Error al cargar el plan selecionado: ${exception.message}",
                    isLoading = false
                  ) }
            }
        }
    }

    fun actualizar(id: String) {
        _editDeleteState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                var state = _editDeleteState.value
                val plan = Plan(
                    id = id,
                    nombre = state.nombre,
                    descripcion = state.descripcion,
                    sitio = state.sitio,
                    presupuesto = state.presupuesto
                )

                db.collection("Planes").document(id)
                    .set(plan)
                    .await()
                /**
                 * .set = recibe un objeto, lo sobre escribe y en caso de no existir lo crea.
                 * .update = actualiza campos en especifico, no recibe objetos, lanza excepciones.
                 */
                _editDeleteState.update {
                    it.copy(
                        errorMessage = "Plan actualizado correctamente.",
                        isLoading = false
                        )
                }
            } catch (exception: Exception) {
                _editDeleteState.update {
                    it.copy(
                        errorMessage = "Error al actualizar plan: {${exception.message}}",
                        isLoading = false
                       )
                }
            }
        }
    }

    fun eliminar(id: String) {
        _editDeleteState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                var state = _editDeleteState.value
                db.collection("Planes").document(id)
                    .delete()
                    .await()

                _editDeleteState.update {
                    it.copy( isLoading = false )
                }
            } catch (exception: Exception) {
                _editDeleteState.update {
                    it.copy(
                        errorMessage = "Error al eliminar plan: {${exception.message}}",
                        isLoading = false
                        )
                }
            }
        }
    }
}