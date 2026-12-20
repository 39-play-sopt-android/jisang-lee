package org.sopt.play.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import org.sopt.play.auth.navigation.authEntries
import org.sopt.play.main.presentation.HomeIntent
import org.sopt.play.main.presentation.HomeViewModel
import org.sopt.play.main.presentation.MainScreen
import org.sopt.play.post.presentation.PostRoute

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(AppRoute.Login)
    val appViewModel: AppViewModel = hiltViewModel()
    val user by appViewModel.currentUser.collectAsStateWithLifecycle()
    val currentRoute = backStack.lastOrNull()

    LaunchedEffect(currentRoute, user) {
        if ((currentRoute == AppRoute.Main || currentRoute == AppRoute.Post) && user == null) {
            backStack.clear()
            backStack.add(AppRoute.Login)
        }
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier.fillMaxSize(),
        transitionSpec = { EnterTransition.None togetherWith ExitTransition.None },
        popTransitionSpec = { EnterTransition.None togetherWith ExitTransition.None },
        predictivePopTransitionSpec = { EnterTransition.None togetherWith ExitTransition.None },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            authEntries(
                onLogin = {
                    backStack.clear()
                    backStack.add(AppRoute.Main)
                },
                onSignUp = {
                    if (backStack.lastOrNull() != AppRoute.Register) {
                        backStack.add(AppRoute.Register)
                    }
                },
                onRegister = {
                    backStack.remove(AppRoute.Register)
                }
            )
            entry<AppRoute.Main> {
                user?.let { currentUser ->
                    val homeViewModel: HomeViewModel = hiltViewModel()
                    val homeUiState by homeViewModel.uiState.collectAsStateWithLifecycle()

                    MainScreen(
                        name = currentUser.name,
                        homeUiState = homeUiState,
                        onSearchClick = {
                            if (backStack.lastOrNull() != AppRoute.Post) {
                                backStack.add(AppRoute.Post)
                            }
                        },
                        onMenuSelected = { menu ->
                            homeViewModel.onIntent(HomeIntent.MenuSelected(menu))
                        },
                        onCategorySelected = { category ->
                            homeViewModel.onIntent(HomeIntent.CategorySelected(category))
                        },
                        onFavoriteChanged = { productId, isFavorite ->
                            homeViewModel.onIntent(HomeIntent.FavoriteChanged(productId, isFavorite))
                        }
                    )
                }
            }
            entry<AppRoute.Post> {
                PostRoute()
            }
        }
    )
}
