package com.iessanalberto.dam2.fireplan.models
import com.google.firebase.firestore.DocumentId

data class Plan (
    // El codigo externo de cada coleccion.
    @DocumentId
    val id: String = "",
    // Tienen que ser los mismos de fireStore.
    val nombre: String = "Sin nombre",
    val descripcion: String = "Sin descripción",
    val presupuesto: String = "",
    val sitio: String = "Sin sitio"
)