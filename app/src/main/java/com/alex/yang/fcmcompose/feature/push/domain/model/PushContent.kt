package com.alex.yang.fcmcompose.feature.push.domain.model

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
data class PushContent(
    val title: String,
    val body: String,
    val data: Map<String, String>
)
