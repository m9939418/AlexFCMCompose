package com.alex.yang.fcmcompose.feature.push.util

import com.alex.yang.fcmcompose.feature.push.domain.model.PushContent
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Singleton
class PushEventBus @Inject constructor() {
    private val _event = MutableSharedFlow<PushContent>(
        replay = 1,
        extraBufferCapacity = Int.MAX_VALUE,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val events: SharedFlow<PushContent> = _event

    fun tryEmit(event: PushContent) {
        _event.tryEmit(event)
    }
}