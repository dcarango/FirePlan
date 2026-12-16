package com.iessanalberto.dam2.fireplan.states

import com.iessanalberto.dam2.fireplan.models.Plan

data class MenuState (
    // TODO Pensarlo mejor
    val listaPlanes: List<Plan> = emptyList(),
    val nombre: String = "",
    val descripcion: String = "",
    val presupuesto: String = "",
    val sitio: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)