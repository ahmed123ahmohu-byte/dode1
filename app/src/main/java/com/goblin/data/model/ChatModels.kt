package com.goblin.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ChatMessage(
    val id: Long,
    val role: Role,
    val content: String,
    val timestamp: Long,
    val mood: GoblinMood = GoblinMood.CALM
)

@Serializable
enum class Role {
    USER,
    GOBLIN,
    SYSTEM
}

@Serializable
enum class GoblinMood {
    CALM,
    EXCITED,
    ANALYTICAL,
    FUNNY,
    SUPPORTIVE
}

@Serializable
enum class GoblinMode {
    FRIEND,
    PROGRAMMING_EXPERT,
    POLITICAL_ANALYST
}

@Serializable
data class UserProfile(
    val nickname: String = "صديقي",
    val expertisePoints: Int = 0,
    val preferredMode: GoblinMode = GoblinMode.FRIEND,
    val darkModeEnabled: Boolean = true
)

@Serializable
data class ChatState(
    val messages: List<ChatMessage> = emptyList(),
    val isTyping: Boolean = false,
    val mood: GoblinMood = GoblinMood.CALM,
    val mode: GoblinMode = GoblinMode.FRIEND,
    val userProfile: UserProfile = UserProfile()
)
