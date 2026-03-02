package com.goblin.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goblin.data.model.ChatState
import com.goblin.data.model.GoblinMode
import com.goblin.data.repository.ChatRepository
import com.goblin.personality.PersonalityManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel(
    private val repository: ChatRepository,
    private val personalityManager: PersonalityManager
) : ViewModel() {
    val state: StateFlow<ChatState> = repository.state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ChatState()
    )

    init {
        repository.reset()
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            repository.sendMessage(text.trim())
        }
    }

    fun setMode(mode: GoblinMode) {
        personalityManager.setMode(mode)
    }

    fun clear() {
        repository.reset()
    }
}
