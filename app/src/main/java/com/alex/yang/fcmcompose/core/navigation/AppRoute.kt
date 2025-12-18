package com.alex.yang.fcmcompose.core.navigation

import kotlinx.serialization.Serializable

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Serializable
sealed class AppRoute {
    @Serializable
    object Home

    @Serializable
    data class Detail(val id: String) : AppRoute()
}