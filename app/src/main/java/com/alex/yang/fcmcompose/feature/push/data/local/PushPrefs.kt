package com.alex.yang.fcmcompose.feature.push.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
private val Context.dataStore by preferencesDataStore(name = "com.alex.yang.push")

@Singleton
class PushPrefs @Inject constructor(
    private val context: Context
) {
    private val KEY_FCM_TOKEN = stringPreferencesKey("fcm_token")

    val fcmTokenFlow = context.dataStore.data
        .map { prefs -> prefs[KEY_FCM_TOKEN].orEmpty() }

    suspend fun saveFcmToken(token: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_FCM_TOKEN] = token
        }
    }
}