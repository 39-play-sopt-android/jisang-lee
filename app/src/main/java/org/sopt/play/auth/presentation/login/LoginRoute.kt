package org.sopt.play.auth.presentation.login

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle

@Composable
fun LoginRoute(
    onLogin: () -> Unit,
    onSignUp: () -> Unit
) {
    val viewModel: LoginViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnLogin by rememberUpdatedState(onLogin)

    LaunchedEffect(viewModel, lifecycleOwner, context) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.uiState.collect { state ->
                if (state.isLoggedIn) {
                    currentOnLogin()
                    viewModel.onIntent(LoginIntent.LoginHandled)
                }

                state.errorMessage?.let { message ->
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    viewModel.onIntent(LoginIntent.ErrorMessageShown)
                }
            }
        }
    }

    LoginScreen(
        uiState = uiState,
        email = viewModel.email,
        password = viewModel.password,
        onLogin = { viewModel.onIntent(LoginIntent.LoginClicked) },
        onSignUp = onSignUp
    )
}
