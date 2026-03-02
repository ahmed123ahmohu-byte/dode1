package com.goblin.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.goblin.data.model.GoblinMode
import com.goblin.ui.chat.ChatViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: ChatViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("إعدادات جوبلن") })
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("اختر الشخصية")
            GoblinMode.entries.forEach { mode ->
                androidx.compose.foundation.layout.Row {
                    RadioButton(
                        selected = state.mode == mode,
                        onClick = { viewModel.setMode(mode) }
                    )
                    Text(mode.name)
                }
            }
            Button(onClick = viewModel::clear) {
                Text("إعادة ضبط المحادثة")
            }
            Button(onClick = onBack) {
                Text("رجوع")
            }
        }
    }
}
