package com.goblin.ai_engine

import com.goblin.data.model.ChatMessage
import com.goblin.data.model.GoblinMode
import com.goblin.data.model.GoblinMood

class RuleBasedBrain(
    private val contextEngine: ContextEngine = ContextEngine(),
    private val sentimentAnalyzer: SentimentAnalyzer = SentimentAnalyzer()
) {
    fun respond(input: String, history: List<ChatMessage>, mode: GoblinMode): Pair<String, GoblinMood> {
        val mood = sentimentAnalyzer.detectMood(input)
        val context = contextEngine.buildContext(history, mode)
        val reply = when {
            isProgrammingRequest(input) -> programmingReply(input, mode)
            isPoliticsRequest(input) -> politicsReply(input)
            isCreativeRequest(input) -> creativeReply(input)
            else -> socialReply(input, mood)
        }
        return "$reply\n\n(ذاكرة جوبلن المحلية مفعّلة ✅)\n$context" to mood
    }

    private fun isProgrammingRequest(input: String): Boolean {
        val keys = listOf("code", "bug", "kotlin", "python", "java", "c++", "javascript", "dart", "debug")
        return keys.any { it in input.lowercase() }
    }

    private fun isPoliticsRequest(input: String): Boolean {
        val keys = listOf("سياسة", "حكومة", "انتخابات", "politics")
        return keys.any { it in input.lowercase() }
    }

    private fun isCreativeRequest(input: String): Boolean {
        val keys = listOf("قصة", "أغنية", "مشروع", "idea", "story", "song")
        return keys.any { it in input.lowercase() }
    }

    private fun programmingReply(input: String, mode: GoblinMode): String = buildString {
        append("يا بطل، خلينا نمسك طلبك التقني خطوة خطوة. ")
        append("أنا شغال في وضع ${mode.name} وبقدر أطلع تصميم Clean Architecture + اختبارات + تحسين أداء.")
        append("\n1) فهم المشكلة: ${input.take(80)}")
        append("\n2) تقسيم الحل لوحدات core/data/ui.")
        append("\n3) إضافة طبقة memory وسيناريوهات debugging.")
        append("\nإذا بدك، أعطيك نسخة موسعة جدًا من الكود مع شرح عربي بسيط.")
    }

    private fun politicsReply(input: String): String =
        "تحليل سياسي سريع: أي نقاش سياسي يحتاج فصل بين (الحقائق، السرد الإعلامي، والمصالح). بناءً على: ${input.take(70)}... أنصح نبدأ بخريطة أطراف + أثر اقتصادي + زاوية الرأي العام."

    private fun creativeReply(input: String): String =
        "أوف! طلب إبداعي ممتاز 🔥 خلّيني أطلع لك 3 أفكار قوية مرتبطة بـ: ${input.take(60)}\n- فكرة MVP\n- فكرة محتوى/قصة\n- فكرة مونيتايزيشن مستقبلية"

    private fun socialReply(input: String, mood: GoblinMood): String =
        "يا صديقي 😄 فهمت عليك: \"${input.take(100)}\". خليني أجاوبك بأسلوب ${mood.name.lowercase()} وبطريقة عملية + لمسة خفيفة من الفكاهة." 
}
