package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun MainScreen( onBackButton: () -> Unit, onCardPress: () -> Unit ){
    Scaffold() { innerPadding ->
        MainScreenBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
            onCardPress = onCardPress,
        )
    }
}

fun MainScreenBodyContent(
    modifier: Modifier,
    onBackButton: () -> Unit,
    onCardPress: () -> Unit ) {
}