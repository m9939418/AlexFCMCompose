package com.alex.yang.fcmcompose

import android.app.Application
import com.alex.yang.fcmcompose.core.notification.NotificationChannelInitializer
import dagger.hilt.android.HiltAndroidApp

/**
 * Created by AlexYang on 2025/12/17.
 *
 *
 */
@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationChannelInitializer().init(this)
    }
}