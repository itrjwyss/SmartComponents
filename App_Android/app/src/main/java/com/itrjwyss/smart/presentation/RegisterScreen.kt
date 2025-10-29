package com.itrjwyss.smart.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

object RegisterScreenNavigation {
    const val ROUTE = "register_screen"
}

fun NavGraphBuilder.registerScreen() {
    composable(route = RegisterScreenNavigation.ROUTE) {
        RegisterScreen()
    }
}

@Composable
fun RegisterScreen() {

}
