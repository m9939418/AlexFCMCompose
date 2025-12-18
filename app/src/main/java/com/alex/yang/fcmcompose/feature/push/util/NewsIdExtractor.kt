package com.alex.yang.fcmcompose.feature.push.util

import android.net.Uri

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
object NewsIdExtractor {
    fun extract(url: String?): String? {
        val input = url?.trim().takeUnless { it.isNullOrEmpty() } ?: return null

        val last = runCatching { Uri.parse(input).lastPathSegment.orEmpty() }
            .getOrDefault("")
            .trim()

        val id = last.takeWhile(Char::isDigit)
        return id.ifEmpty { null }
    }
}