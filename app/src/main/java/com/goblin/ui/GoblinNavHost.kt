package com.goblin.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.goblin.ui.chat.ChatScreen
import com.goblin.ui.chat.ChatViewModel
import com.goblin.ui.settings.SettingsScreen
import com.goblin.ui.splash.SplashScreen

@Composable
fun GoblinNavHost(chatViewModel: ChatViewModel) {
    val navController = rememberNavController()
    var ready by remember { mutableStateOf(false) }

    AnimatedContent(targetState = ready, transitionSpec = { fadeIn() togetherWith fadeOut() }, label = "readyTransition") { isReady ->
        if (!isReady) {
            SplashScreen(onFinished = { ready = true })
        } else {
            NavHost(
                modifier = Modifier.fillMaxSize(),
                navController = navController,
                startDestination = "chat"
            ) {
                composable("chat") {
                    ChatScreen(
                        viewModel = chatViewModel,
                        onNavigateSettings = { navController.navigate("settings") }
                    )
                }
                composable("settings") {
                    SettingsScreen(
                        viewModel = chatViewModel,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
