package com.iessanalberto.dam2.fireplan.states

data class EditDeleteState (
    val nombre: String = "Sin nombre",
    val descripcion: String = "Sin descripción",
    val presupuesto: String = "Sin presupuesto",
    val sitio: String = "Sin sitio",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)