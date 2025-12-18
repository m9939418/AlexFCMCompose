package com.alex.yang.fcmcompose.feature.home.presentation

import android.content.ClipData
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alex.yang.fcmcompose.feature.push.domain.model.PushContent
import com.alex.yang.fcmcompose.ui.theme.AlexFCMComposeTheme
import kotlinx.coroutines.launch

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeViewModel.UiState,
    onClearClick: () -> Unit = {}
) {
    val clipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Token Card
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    style = MaterialTheme.typography.titleMedium,
                    text = "FCM Token"
                )

                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                        .padding(16.dp),
                    text = state.fcmToken.ifBlank { "(empty)" }
                )

                Spacer(Modifier.height(8.dp))

                Row {
                    OutlinedButton(
                        enabled = state.fcmToken.isNotBlank(),
                        onClick = {
                            scope.launch {
                                val clipData = ClipData.newPlainText("fcm_token", state.fcmToken)
                                clipboard.setClipEntry(ClipEntry(clipData))
                            }
                        }
                    ) { Text(text = "Copy") }

                    Spacer(Modifier.height(8.dp))
                }
            }
        }

        state.pushContent?.let { push ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        style = MaterialTheme.typography.titleMedium,
                        text = "Title"
                    )
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                            .padding(16.dp),
                        text = push.title
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        style = MaterialTheme.typography.titleMedium,
                        text = "Body"
                    )
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                            .padding(16.dp),
                        text = push.body
                    )

                    Spacer(Modifier.height(16.dp))

                    if (push.data.isNotEmpty()) {
                        Text(
                            style = MaterialTheme.typography.titleMedium,
                            text = "Data"
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = Color.White,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(16.dp)
                        ) {
                            push.data.forEach { (k, v) ->
                                Text(
                                    modifier = Modifier.fillMaxWidth(),
                                    text = "- $k = $v"
                                )
                                Spacer(Modifier.height(4.dp))
                            }
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    Button(onClick = onClearClick) {
                        Text(text = "Clear")
                    }
                }
            }
        }

    }
}

@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Light Mode"
)
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode"
)
@Composable
fun HomeScreenPreview() {
    AlexFCMComposeTheme {
        HomeScreen(
            state = HomeViewModel.UiState(
                pushContent = PushContent(
                    title = "Sample Push Title",
                    body = "This is a sample push notification body.",
                    data = mapOf(
                        "key1" to "value1",
                        "key2" to "value2"
                    )
                )
            )
        )
    }
}