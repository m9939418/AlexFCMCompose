package com.alex.yang.fcmcompose.feature.push

import android.util.Log
import com.alex.yang.fcmcompose.feature.push.presentation.PushNotificationPresenter
import com.alex.yang.fcmcompose.feature.push.domain.repository.FcmTokenRepository
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@AndroidEntryPoint
class FcmService : FirebaseMessagingService() {
    @Inject
    lateinit var fcmTokenRepository: FcmTokenRepository
    @Inject
    lateinit var notificationPresenter: PushNotificationPresenter

    override fun onNewToken(token: String) {
        Log.d("DEBUG", "[DEBUG] onNewToken: fcm_token= $token")
        fcmTokenRepository.onNewToken(token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        val data = message.data
        Log.d("DEBUG", "[DEBUG] data = $data")

        val title = message.notification?.title ?: data["title"] ?: "New message"
        val body = message.notification?.body ?: data["body"] ?: ""
        Log.d("DEBUG", "[DEBUG] notification title = $title")
        Log.d("DEBUG", "[DEBUG] notification body = $body")

        notificationPresenter.show(
            title = title,
            body = body,
            data = data
        )
    }
}