package com.fpfomento.repasoexamen.login.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.hilt.navigation.compose.hiltViewModel
import com.fpfomento.repasoexamen.R

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    onNavigateToMain: () -> Unit
) {
    val state by viewModel.loginState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.navigateToMain.collect {
            onNavigateToMain()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.snackbarMessage.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    LoginContent(state, snackbarHostState) { user, password ->
        viewModel.onLoginChanged(user, password)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginContent(
    state: LoginState,
    snackbarHostState: SnackbarHostState,
    onLoginChanged: (String, String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { TopAppBarTitle() })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxWidth(), contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.logo_repaso),
                    contentDescription = null,
                )

                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                var isLoginEnabled by remember { mutableStateOf(false) }

                if (email.isNotEmpty() && password.isNotEmpty()) {
                    isLoginEnabled = true
                }
                TextField(
                    value = email, onValueChange = {
                        email = it
                    })
                TextField(
                    value = password, onValueChange = {
                        password = it
                    }, visualTransformation = PasswordVisualTransformation()

                )
                Button(
                    onClick = { onLoginChanged(email, password) }, enabled = isLoginEnabled
                ) {
                    Text("Enviar")
                }

                LazyColumn {
                    items(state.permissionsList) { permission ->
                        Text(text = permission)
                    }
                }
            }
        }
    }
}

@Composable
private fun TopAppBarTitle() {
    Text("Top App Bar title")
}

