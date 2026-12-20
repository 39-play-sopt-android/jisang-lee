package org.sopt.play.auth.presentation.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle

@Composable
fun RegisterRoute(
    onRegister: () -> Unit
) {
    val viewModel: RegisterViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnRegister by rememberUpdatedState(onRegister)

    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.uiState.collect { state ->
                if (state.isRegistered) {
                    currentOnRegister()
                    viewModel.onIntent(RegisterIntent.RegisterHandled)
                }
            }
        }
    }

    RegisterScreen(
        uiState = uiState,
        name = viewModel.name,
        email = viewModel.email,
        password = viewModel.password,
        passwordConfirm = viewModel.passwordConfirm,
        onRegister = { viewModel.onIntent(RegisterIntent.RegisterClicked) }
    )
}
