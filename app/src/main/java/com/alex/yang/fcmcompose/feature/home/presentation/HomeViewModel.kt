package com.alex.yang.fcmcompose.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alex.yang.fcmcompose.feature.push.data.local.PushPrefs
import com.alex.yang.fcmcompose.feature.push.domain.model.PushContent
import com.alex.yang.fcmcompose.feature.push.util.NewsIdExtractor
import com.alex.yang.fcmcompose.feature.push.util.PushEventBus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    val prefs: PushPrefs,
    val pushEventBus: PushEventBus
) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private val _uiEvents = MutableSharedFlow<UiEvent>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val uiEvents = _uiEvents.asSharedFlow()

    init {
        refreshFcmToken()
        observablePushEvents()
    }

    fun refreshFcmToken() {
        viewModelScope.launch {
            prefs.fcmTokenFlow.collect { token ->
                _uiState.update {
                    it.copy(fcmToken = token)
                }
            }
        }
    }

    fun observablePushEvents() {
        viewModelScope.launch {
            pushEventBus.events.collect { content ->
                // 1. 先更新 Home UI
                onPushOpened(content)

                // 2. 從 url 解析 newsId
                val newsId = NewsIdExtractor.extract(content.data["url"])

                // 3. delay 1 秒再導頁
                if (!newsId.isNullOrBlank()) {
                    delay(1000)

                    _uiEvents.emit(UiEvent.ToDetail(newsId))
                }
            }
        }
    }

    fun onPushOpened(content: PushContent) {
        _uiState.update { it.copy(pushContent = content) }
    }

    fun clearPush() {
        _uiState.update { it.copy(pushContent = null) }
    }

    data class UiState(
        val pushContent: PushContent? = null,
        val fcmToken: String = "",
        val tokenError: String? = null
    )

    sealed interface UiEvent {
        data class ToDetail(val id: String) : UiEvent
    }
}