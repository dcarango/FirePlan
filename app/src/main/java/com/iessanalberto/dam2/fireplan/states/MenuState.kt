package com.iessanalberto.dam2.fireplan.states

data class MenuState (
    // TODO Pensarlo mejor
    val nombre: String = "",
    val descripcion: String = "",
    val presupuesto: Int = 0,
    val sitio: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)