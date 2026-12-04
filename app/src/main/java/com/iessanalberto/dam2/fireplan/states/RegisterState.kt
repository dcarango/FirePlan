package com.iessanalberto.dam2.fireplan.states

data class RegisterState(
    // TODO Pensarlo mejor
    val usuario: String = "",
    val password: String = "",
    val errroMessage: String = "",
)
