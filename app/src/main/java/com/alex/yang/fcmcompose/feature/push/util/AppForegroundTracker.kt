package com.alex.yang.fcmcompose.feature.push.util

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Singleton

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Singleton
class AppForegroundTracker {
    private val foreground = AtomicBoolean(false)

    init {
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    super.onStart(owner)
                    foreground.set(true)
                }

                override fun onStop(owner: LifecycleOwner) {
                    super.onStop(owner)
                    foreground.set(false)
                }
            }
        )
    }
}