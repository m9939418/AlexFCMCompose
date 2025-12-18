package com.alex.yang.fcmcompose.feature.push.util

import android.content.Intent
import android.os.Build
import com.alex.yang.fcmcompose.feature.push.domain.model.PushContent
import com.alex.yang.fcmcompose.feature.push.domain.model.PushIntentKeys
import javax.inject.Inject

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
class PushIntentParser @Inject constructor() {
    fun parse(intent: Intent?): PushContent? = intent?.run {
        val title = getStringExtra(PushIntentKeys.EXTRA_PUSH_TITLE)
        val body = getStringExtra(PushIntentKeys.EXTRA_PUSH_BODY)
        val data = getStringMapExtra(PushIntentKeys.EXTRA_PUSH_DATA)

        if (title == null && body == null && data == null) null
        else PushContent(
            title = title.orEmpty(),
            body = body.orEmpty(),
            data = data?.toMap().orEmpty()
        )
    }

    fun clear(intent: Intent?) {
        intent?.removeExtras(
            PushIntentKeys.EXTRA_PUSH_TITLE,
            PushIntentKeys.EXTRA_PUSH_BODY,
            PushIntentKeys.EXTRA_PUSH_DATA
        )
    }
}

private fun Intent.getStringMapExtra(key: String): HashMap<String, String>? =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        getSerializableExtra(key, HashMap::class.java) as? HashMap<String, String>
    } else {
        @Suppress("DEPRECATION")
        getSerializableExtra(key) as? HashMap<String, String>
    }

private fun Intent.removeExtras(vararg keys: String) {
    keys.forEach(::removeExtra)
}