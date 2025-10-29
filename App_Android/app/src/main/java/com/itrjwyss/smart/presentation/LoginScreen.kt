package com.itrjwyss.smart.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.itrjwyss.smart.ui.theme.LocalNavigateAndPopUp
import com.itrjwyss.smart.ui.theme.LocalNavigateToScreenHandler
import org.koin.androidx.compose.koinViewModel

object LoginScreenNavigation {
    const val ROUTE = "login_screen"
}

fun NavGraphBuilder.loginScreen() {
    composable(LoginScreenNavigation.ROUTE) {
        LoginScreen()
    }
}

@Composable
fun LoginScreen(viewModel: LoginViewModel = koinViewModel()) {
    val navigateToScreenHandler = LocalNavigateToScreenHandler.current
    val navigateAndPopUp = LocalNavigateAndPopUp.current
    val uiState by viewModel.uiState.collectAsState()

    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (uiState) {
            is LoginState.Error -> {
                Text(
                    text = (uiState as LoginState.Error).message,
                )
            }

            is LoginState.Success -> {
                Text(
                    text = "Smart Components",
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(modifier = Modifier.size(48.dp))

                OutlinedTextField(
                    value = email.value,
                    onValueChange = { email.value = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.size(16.dp))

                OutlinedTextField(
                    value = password.value,
                    onValueChange = { password.value = it },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.size(24.dp))

                Button(
                    onClick = {
                        viewModel.onLogin(
                            email.value,
                            password.value,
                            {
                                navigateAndPopUp(ComponentsListScreenNavigation.ROUTE)
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.size(16.dp))

                TextButton(
                    onClick = {
                        navigateToScreenHandler(RegisterScreenNavigation.ROUTE)
                    }
                ) {
                    Text("¿No tienes cuenta? Regístrate")
                }
            }

            LoginState.Loading -> CircularProgressIndicator()
        }
    }
}
