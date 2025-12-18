package com.alex.yang.fcmcompose.feature.push.domain.repository

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
interface FcmTokenRepository {
    fun onNewToken(token: String)
}