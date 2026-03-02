package com.goblin.ai_engine

import com.goblin.data.model.GoblinMood

class SentimentAnalyzer {
    fun detectMood(userText: String): GoblinMood {
        val lowered = userText.lowercase()
        return when {
            listOf("حزين", "متضايق", "خايف").any { it in lowered } -> GoblinMood.SUPPORTIVE
            listOf("هههه", "نكتة", "ضحك").any { it in lowered } -> GoblinMood.FUNNY
            listOf("حلل", "سبب", "منطقي", "فلسفة").any { it in lowered } -> GoblinMood.ANALYTICAL
            listOf("متحمس", "رهيب", "🔥", "جميل").any { it in lowered } -> GoblinMood.EXCITED
            else -> GoblinMood.CALM
        }
    }
}
