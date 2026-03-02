package com.goblin.data.repository

import android.content.Context
import com.goblin.ai_engine.RuleBasedBrain
import com.goblin.data.local.SecureStorage
import com.goblin.data.model.ChatMessage
import com.goblin.data.model.ChatState
import com.goblin.data.model.GoblinMood
import com.goblin.data.model.Role
import com.goblin.memory.MemoryManager
import com.goblin.personality.PersonalityManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

class ChatRepository(
    context: Context,
    private val personalityManager: PersonalityManager,
    private val storage: SecureStorage = SecureStorage(context),
    private val brain: RuleBasedBrain = RuleBasedBrain(),
    private val memoryManager: MemoryManager = MemoryManager()
) {
    private val json = Json { ignoreUnknownKeys = true }

    private val _state = MutableStateFlow(ChatState())
    val state: StateFlow<ChatState> = _state.asStateFlow()

    suspend fun bootstrap() {
        val raw = storage.chatHistory.first()
        runCatching {
            json.decodeFromString(ListSerializer(ChatMessage.serializer()), raw)
        }.onSuccess { history ->
            _state.value = _state.value.copy(messages = history)
        }
    }

    suspend fun sendMessage(content: String) {
        val userMessage = ChatMessage(
            id = System.currentTimeMillis(),
            role = Role.USER,
            content = content,
            timestamp = System.currentTimeMillis()
        )

        val current = _state.value.messages + userMessage
        memoryManager.remember(userMessage)
        _state.value = _state.value.copy(messages = current, isTyping = true)

        val mode = personalityManager.mode.value
        val (replyText, mood) = withContext(Dispatchers.Default) {
            brain.respond(content, current, mode)
        }

        delay(500)
        val memorySnippet = memoryManager.recall().joinToString(" | ")
        val goblinMessage = ChatMessage(
            id = System.currentTimeMillis() + 1,
            role = Role.GOBLIN,
            content = "$replyText\n\n🧠 مقتطف ذاكرة: $memorySnippet",
            timestamp = System.currentTimeMillis(),
            mood = mood
        )
        val updated = current + goblinMessage
        _state.value = _state.value.copy(messages = updated, isTyping = false, mood = mood, mode = mode)
        persistHistory(updated)
    }

    private suspend fun persistHistory(history: List<ChatMessage>) {
        val safe = history.takeLast(60)
        val encoded = json.encodeToString(ListSerializer(ChatMessage.serializer()), safe)
        storage.saveChatHistory(encoded)
    }

    fun reset() {
        _state.value = ChatState(
            messages = listOf(
                ChatMessage(
                    id = 1,
                    role = Role.SYSTEM,
                    content = "مرحبًا! أنا جوبلن، صديقك الذكي الأوفلاين.",
                    timestamp = System.currentTimeMillis(),
                    mood = GoblinMood.EXCITED
                )
            )
        )
    }
}
