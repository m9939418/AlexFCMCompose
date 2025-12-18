package com.alex.yang.fcmcompose.feature.push.presentation

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.alex.yang.fcmcompose.MainActivity
import com.alex.yang.fcmcompose.R
import com.alex.yang.fcmcompose.core.notification.NotificationChannels
import com.alex.yang.fcmcompose.feature.push.domain.model.PushIntentKeys
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/12/17.
 *
 *
 */
class PushNotificationPresenter @Inject constructor(
    private val context: Context
) {
    fun show(title: String, body: String, data: Map<String, String>) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(PushIntentKeys.EXTRA_PUSH_TITLE, title)
            putExtra(PushIntentKeys.EXTRA_PUSH_BODY, body)
            putExtra(PushIntentKeys.EXTRA_PUSH_DATA, HashMap(data))
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, NotificationChannels.DEFAULT_ID)
            .setDefaults(Notification.DEFAULT_SOUND or Notification.DEFAULT_LIGHTS)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)    // 在所有鎖屏上完整顯示此通知
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSmallIcon(R.drawable.ic_push_white)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        NotificationManagerCompat.from(context)
            .notify(System.currentTimeMillis().toInt(), notification)
    }
}