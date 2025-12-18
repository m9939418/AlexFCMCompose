package com.alex.yang.fcmcompose.feature.push.data.repository

import com.alex.yang.fcmcompose.feature.push.data.local.PushPrefs
import com.alex.yang.fcmcompose.feature.push.domain.repository.FcmTokenRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
class FcmTokenRepositoryImpl @Inject constructor(
    private val prefs: PushPrefs
): FcmTokenRepository {

    override fun onNewToken(token: String) {
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            // 1. save token to DataStore
            prefs.saveFcmToken(token)

            // 2. fetch token to server
            // TODO:
        }
    }
}