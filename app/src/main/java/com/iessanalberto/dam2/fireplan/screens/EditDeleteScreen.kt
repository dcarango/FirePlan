package com.iessanalberto.dam2.fireplan.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.iessanalberto.dam2.probandologinfirebase.navigation.AppScreens

@Composable
fun EditDeleteScreen ( onBackButton: () -> Unit ) {
    Scaffold() { innerPadding ->
        EditDeleteBodyContent(
            modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton,
        )
    }
}

@Composable
fun EditDeleteBodyContent (
    modifier: Modifier,
    onBackButton: () -> Unit
) {

}