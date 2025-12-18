package com.alex.yang.fcmcompose.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.alex.yang.fcmcompose.feature.detail.presentation.navigation.detailScreen
import com.alex.yang.fcmcompose.feature.home.presentation.navigation.homeScreen

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = AppRoute.Home
    ) {
        // 首頁
        homeScreen(navController)

        // 詳細頁
        detailScreen()
    }
}