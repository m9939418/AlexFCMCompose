package com.alex.yang.fcmcompose.feature.detail.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.alex.yang.fcmcompose.core.navigation.AppRoute
import com.alex.yang.fcmcompose.feature.detail.presentation.DetailScreen

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
fun NavGraphBuilder.detailScreen() {
    composable<AppRoute.Detail> { backStackEntry ->
        val id = backStackEntry.toRoute<AppRoute.Detail>().id

        DetailScreen(id = id)
    }
}