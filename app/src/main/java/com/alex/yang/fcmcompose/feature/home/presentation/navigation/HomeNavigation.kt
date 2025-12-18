package com.alex.yang.fcmcompose.feature.home.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.alex.yang.fcmcompose.core.navigation.AppRoute
import com.alex.yang.fcmcompose.feature.home.presentation.HomeScreen
import com.alex.yang.fcmcompose.feature.home.presentation.HomeViewModel

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
fun NavGraphBuilder.homeScreen(navController: NavController) {
    composable<AppRoute.Home> {
        val viewModel = hiltViewModel<HomeViewModel>()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        LaunchedEffect(Unit) {
            viewModel.uiEvents.collect { event ->
                when (event) {
                    is HomeViewModel.UiEvent.ToDetail -> {
                        navController.navigate(AppRoute.Detail(event.id))
                    }
                }
            }
        }

        HomeScreen(
            state = uiState,
            onClearClick = viewModel::clearPush
        )
    }
}