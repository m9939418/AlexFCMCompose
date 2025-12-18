package com.alex.yang.fcmcompose.feature.push.presentation.di

import android.content.Context
import com.alex.yang.fcmcompose.feature.push.presentation.PushNotificationPresenter
import com.alex.yang.fcmcompose.feature.push.data.local.PushPrefs
import com.alex.yang.fcmcompose.feature.push.data.repository.FcmTokenRepositoryImpl
import com.alex.yang.fcmcompose.feature.push.domain.repository.FcmTokenRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Module
@InstallIn(SingletonComponent::class)
object PushModule {
    @Provides
    @Singleton
    fun providePushPrefs(@ApplicationContext context: Context) = PushPrefs(context)

    @Provides
    @Singleton
    fun providePushNotificationPresenter(@ApplicationContext context: Context) =
        PushNotificationPresenter(context)

    @Provides
    @Singleton
    fun provideFcmTokenRepository(prefs: PushPrefs): FcmTokenRepository =
        FcmTokenRepositoryImpl(prefs)
}