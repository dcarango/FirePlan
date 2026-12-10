package com.iessanalberto.dam2.fireplan.models

data class Plan (
    // Tienen que ser los mismos de fireStore
    val nombre: String = "Sin nombre",
    val descripcion: String = "Sin descripción",
    val presupuesto: Int = 0,
    val sitio: String = "Sin sitio"
)