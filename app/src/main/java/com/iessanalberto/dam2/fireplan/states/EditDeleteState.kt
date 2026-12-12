package com.iessanalberto.dam2.fireplan.states

data class EditDeleteState (
    val nombre: String = "",
    val descripcion: String = "",
    val presupuesto: String = "",
    val sitio: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)