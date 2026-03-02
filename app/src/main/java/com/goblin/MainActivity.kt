package com.goblin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.goblin.core.GoblinApp
import com.goblin.ui.GoblinNavHost
import com.goblin.ui.chat.ChatViewModel
import com.goblin.ui.theme.GoblinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GoblinRoot((application as GoblinApp))
        }
    }
}

@Composable
private fun GoblinRoot(app: GoblinApp) {
    val factory = remember { GoblinViewModelFactory(app.appContainer.chatRepository, app.appContainer.personalityManager) }
    val chatViewModel: ChatViewModel = viewModel(factory = factory)

    GoblinTheme {
        GoblinNavHost(chatViewModel = chatViewModel)
    }
}
