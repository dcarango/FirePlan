package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun RememberPasswordScreen (
    onBackButton: () -> Unit
) {
    Scaffold() { innerPadding ->
        RememberPasswordBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton )
    }
}

@Composable
fun RememberPasswordBodyContent (
    modifier: Modifier,
    onBackButton: () -> Unit
) {

}