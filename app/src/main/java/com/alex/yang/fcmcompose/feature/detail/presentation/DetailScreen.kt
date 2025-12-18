package com.alex.yang.fcmcompose.feature.detail.presentation

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alex.yang.fcmcompose.ui.theme.AlexFCMComposeTheme

/**
 * Created by AlexYang on 2025/12/18.
 *
 *
 */
@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    id: String,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 80.dp)
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    style = MaterialTheme.typography.titleMedium,
                    text = "ID"
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    style = MaterialTheme.typography.headlineMedium,
                    text = id
                )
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
fun DetailScreenPreview() {
    AlexFCMComposeTheme {
        DetailScreen(
            id = "5334"
        )
    }
}