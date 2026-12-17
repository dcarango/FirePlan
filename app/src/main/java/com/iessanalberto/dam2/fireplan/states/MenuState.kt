package com.iessanalberto.dam2.fireplan.states

import com.iessanalberto.dam2.fireplan.models.Plan
import com.iessanalberto.dam2.fireplan.models.User

data class MenuState (
    val listaPlanes: List<Plan> = emptyList(),
    val user: String = "Usuario no registrado",
    val nombre: String = "",
    val descripcion: String = "Sin descripción",
    val presupuesto: String = "Sin presupuesto",
    val sitio: String = "Sin sitio",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)