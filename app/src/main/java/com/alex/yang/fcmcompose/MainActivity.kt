package com.alex.yang.fcmcompose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.alex.yang.fcmcompose.core.navigation.AppNavGraph
import com.alex.yang.fcmcompose.feature.home.presentation.component.RequestPostNotificationsPermissionOnce
import com.alex.yang.fcmcompose.feature.push.util.PushIntentParser
import com.alex.yang.fcmcompose.feature.push.util.PushEventBus
import com.alex.yang.fcmcompose.ui.theme.AlexFCMComposeTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var pushIntentParser: PushIntentParser
    @Inject
    lateinit var pushEventBus: PushEventBus

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        handlePushIntent(intent)

        setContent {
            AlexFCMComposeTheme {
                val navController = rememberNavController()

                RequestPostNotificationsPermissionOnce()

                AppNavGraph(navController = navController)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handlePushIntent(intent)
    }

    private fun handlePushIntent(intent: Intent?) {
        val content = pushIntentParser.parse(intent) ?: return
        pushEventBus.tryEmit(content)
        pushIntentParser.clear(intent)
    }
}