package com.goblin.memory

import com.goblin.data.model.ChatMessage

class MemoryManager {
    private val pinnedFacts = mutableListOf<String>()

    fun remember(message: ChatMessage) {
        if (message.content.contains("تذكر") || message.content.contains("remember", ignoreCase = true)) {
            pinnedFacts += message.content
        }
    }

    fun recall(): List<String> = pinnedFacts.takeLast(8)
}
