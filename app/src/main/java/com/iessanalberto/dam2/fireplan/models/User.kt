package com.iessanalberto.dam2.fireplan.models

import com.google.firebase.firestore.DocumentId

data class User(
    @DocumentId
    val uid: String = "",
    val email: String = "",
    val password: String = ""
)