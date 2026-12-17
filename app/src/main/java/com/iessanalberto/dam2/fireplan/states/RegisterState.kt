package com.iessanalberto.dam2.fireplan.states

data class RegisterState(
    val usuario: String = "",
    val email: String = "",
    val password: String = "",
    val errroMessage: String = "",
)
