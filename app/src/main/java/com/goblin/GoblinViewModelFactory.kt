package com.goblin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.goblin.data.repository.ChatRepository
import com.goblin.personality.PersonalityManager
import com.goblin.ui.chat.ChatViewModel

class GoblinViewModelFactory(
    private val chatRepository: ChatRepository,
    private val personalityManager: PersonalityManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChatViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ChatViewModel(chatRepository, personalityManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
