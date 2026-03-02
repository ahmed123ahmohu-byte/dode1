package com.goblin.ai_engine

import com.goblin.data.model.ChatMessage
import com.goblin.data.model.GoblinMode

class ContextEngine {
    fun buildContext(messages: List<ChatMessage>, mode: GoblinMode): String {
        val recent = messages.takeLast(12)
            .joinToString("\n") { "${it.role}: ${it.content}" }
        return """
            |MODE: $mode
            |RECENT_CONTEXT:
            |$recent
        """.trimMargin()
    }
}
