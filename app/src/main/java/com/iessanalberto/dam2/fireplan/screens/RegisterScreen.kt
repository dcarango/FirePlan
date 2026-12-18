package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun RegisterScreen( onRegisterSuccess: () -> Unit, onBackButton: () -> Unit
) {
    Scaffold() { innerPadding ->
        RegisterScreenBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            onRegisterSuccess = onRegisterSuccess,
        )
    }
}

@Composable
fun RegisterScreenBodyContent(
    modifier: Modifier,
    onBackButton: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    val context = LocalContext.current
    val re
}