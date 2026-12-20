package org.sopt.play.auth.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import org.sopt.play.auth.presentation.login.LoginRoute
import org.sopt.play.auth.presentation.register.RegisterRoute
import org.sopt.play.navigation.AppRoute

fun EntryProviderScope<NavKey>.authEntries(
    onLogin: () -> Unit,
    onSignUp: () -> Unit,
    onRegister: () -> Unit
) {
    entry<AppRoute.Login> {
        LoginRoute(
            onLogin = onLogin,
            onSignUp = onSignUp
        )
    }
    entry<AppRoute.Register> {
        RegisterRoute(onRegister = onRegister)
    }
}
