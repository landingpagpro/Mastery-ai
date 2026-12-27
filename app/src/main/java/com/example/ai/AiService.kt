package com.example.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.audio.ensureWavBytes
import com.example.audio.sanitizeEnglishSpeech
import com.example.data.AiVideoLesson
import com.example.data.ChatMessage
import com.example.data.StructuredResearchBreakdown
import com.example.data.VideoCategory
import com.example.data.VideoScene
import com.example.data.VisualStageType
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.SpeechMetadata
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.Voice
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiService"
private const val FAST_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val TTS_PRIMARY_MODEL = "gemini-3.8-flash-tts"
private const val TTS_FALLBACK_MODEL = "gemini-3.8-flash-lite-tts"
private const val FAST_TIMEOUT_MS = 15_000L
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val TTS_PRIMARY_TIMEOUT_MS = 14_000L
private const val TTS_FALLBACK_TIMEOUT_MS = 10_000L
private const val TTS_CACHE_MAX_ENTRIES = 24
private const val ORATOR_SPEECH_STYLE =
    "Speak in clear, articulate American English like an acclaimed documentary narrator: warm resonance, measured authoritative poise, natural vocal emphasis on key ideas, and thoughtful pauses between clauses."

enum class OratorVoice(
    val id: String,
    val label: String
) {
    CHARON("Charon", "Composed Narrator"),
    ORUS("Orus", "Resonant Speaker"),
    SULAFAT("Sulafat", "Warm Storyteller")
}

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class AiService {

    private val tutorInstruction: Content = content {
        text(
            """
            You are a thoughtful, articulate AI educator and writer who pairs clear prose with deep technical mastery.
            Write every response the way great teachers speak to thoughtful readers:
            1. Open straight with the core idea in a vivid, engaging sentence—never start with robotic fillers like "Sure!", "Great question!", "In today's fast-paced world", or "In conclusion".
            2. Explain ideas in crisp, well-paced English paragraphs using concrete everyday analogies rather than stiff numbered templates (unless step-by-step instructions are explicitly requested).
            3. Make concepts effortless for complete beginners while staying accurate and rewarding for experienced builders.
            4. Leave the reader with one practical takeaway they can apply right away.
            """.trimIndent()
        )
    }

    private fun createTutorModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                maxOutputTokens = 2048
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = tutorInstruction
        )

    private val fastTutorModel by lazy {
        createTutorModel(modelName = FAST_MODEL, level = ThinkingLevel.MINIMAL)
    }

    private val smartTutorFallbackModel by lazy {
        createTutorModel(modelName = PRIMARY_MODEL, level = ThinkingLevel.LOW)
    }

    private val researchBreakdownSchema = Schema.obj(
        properties = mapOf(
            "headline" to Schema.string(
                description = "A clear, compelling plain-English headline summarizing the research or news"
            ),
            "simpleExplanation" to Schema.string(
                description = "A plain-English explanation in 3 to 4 sentences that a non-technical reader easily understands"
            ),
            "everydayAnalogy" to Schema.string(
                description = "One concrete everyday analogy that makes the idea click immediately"
            ),
            "whyItMatters" to Schema.string(
                description = "How this development affects everyday life, work, or the near future"
            ),
            "keyTerms" to Schema.array(
                items = Schema.string(),
                description = "List of 3 short key terms mentioned in the topic, each with a one-line explanation"
            ),
            "reliabilityTip" to Schema.string(
                description = "A brief practical tip on limitations or what to verify when hearing claims about this tech"
            )
        )
    )

    private fun createResearchConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = researchBreakdownSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val researchInstruction: Content = content {
        text(
            """
            You are a seasoned science editor skilled at translating complex AI research from dry lab jargon into vivid, accurate plain English.
            Craft every field in grounded, human prose—free of hype, clichés, or robotic templates—anchored by a realistic everyday image.
            """.trimIndent()
        )
    }

    private val primaryResearchModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = createResearchConfig(ThinkingLevel.LOW),
            systemInstruction = researchInstruction
        )
    }

    private val fallbackResearchModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = createResearchConfig(ThinkingLevel.MINIMAL),
            systemInstruction = researchInstruction
        )
    }

    private val videoLessonSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "A clear, engaging English title for the visual lesson"),
            "summary" to Schema.string(description = "A two-sentence summary of what the viewer will learn"),
            "scenes" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "sceneTitle" to Schema.string(description = "Short title for the scene"),
                        "narration" to Schema.string(
                            description = "Clear, engaging English narration (2 to 3 sentences) displayed as subtitles"
                        ),
                        "spokenText" to Schema.string(
                            description = "The same narration polished for natural spoken delivery with acronyms spelled out clearly"
                        ),
                        "visualCaption" to Schema.string(
                            description = "A very short on-screen banner caption (3 to 6 words)"
                        ),
                        "stageType" to Schema.enumeration(
                            values = listOf("NEURAL_NODES", "TOKEN_FLOW", "PROMPT_TO_ANSWER", "AGENT_PIPELINE"),
                            description = "The visual animation style best suited to this scene"
                        )
                    )
                ),
                description = "A sequence of 4 educational scenes explaining the topic from scratch"
            )
        )
    )

    private fun createVideoConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = videoLessonSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val videoInstruction: Content = content {
        text(
            """
            You are a documentary scriptwriter creating short, vivid visual-and-audio lessons in crisp, natural English.
            1. Write as if narrating to an intelligent general audience—fluid, exact, and free of hype or filler.
            2. Open each scene with a striking visual thought and transition smoothly from one idea to the next.
            3. Use natural punctuation and rhythm suited for expressive voice narration.
            """.trimIndent()
        )
    }

    private val primaryVideoModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = createVideoConfig(ThinkingLevel.LOW),
            systemInstruction = videoInstruction
        )
    }

    private val fallbackVideoModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = createVideoConfig(ThinkingLevel.MINIMAL),
            systemInstruction = videoInstruction
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel = fastTutorModel,
        fallback: GenerativeModel = smartTutorFallbackModel,
        primaryTimeoutMs: Long = FAST_TIMEOUT_MS,
        fallbackTimeoutMs: Long = PRIMARY_TIMEOUT_MS,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(primaryTimeoutMs) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${primaryTimeoutMs}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(fallbackTimeoutMs) { block(fallback) }
    }

    suspend fun streamChatReply(
        historyMessages: List<ChatMessage>,
        userPrompt: String,
        attachedBitmap: Bitmap?,
        onChunk: (String) -> Unit
    ): String {
        val sdkHistory: List<Content> = historyMessages
            .filter { !it.isError && it.text.isNotBlank() }
            .map { msg ->
                content(role = if (msg.isUser) "user" else "model") {
                    if (msg.attachedImage != null && msg.isUser) {
                        image(msg.attachedImage)
                    }
                    text(msg.text)
                }
            }

        val outgoingContent: Content = content("user") {
            if (attachedBitmap != null) {
                image(attachedBitmap)
            }
            text(userPrompt.ifBlank { "Explain this image clearly in plain English." })
        }

        return runWithFallback { model ->
            val chat = model.startChat(history = sdkHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream(outgoingContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun streamSimpleExplanation(
        prompt: String,
        onChunk: (String) -> Unit
    ): String {
        return runWithFallback { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun analyzeResearchTopicStructured(topicOrAbstract: String): StructuredResearchBreakdown {
        val prompt = """
            Break down this AI topic, research paper, or news item in plain English for a curious beginner:
            $topicOrAbstract
        """.trimIndent()

        val jsonString = runWithFallback(
            primary = primaryResearchModel,
            fallback = fallbackResearchModel,
            primaryTimeoutMs = PRIMARY_TIMEOUT_MS,
            fallbackTimeoutMs = FALLBACK_TIMEOUT_MS
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("The model did not return any analysis data.")
        }

        val json = JSONObject(jsonString)
        val keyTermsArray = json.optJSONArray("keyTerms")
        val terms = if (keyTermsArray != null) {
            (0 until keyTermsArray.length()).mapNotNull { idx ->
                keyTermsArray.optString(idx).takeIf { it.isNotBlank() }
            }
        } else {
            emptyList()
        }

        return StructuredResearchBreakdown(
            headline = json.getString("headline"),
            simpleExplanation = json.getString("simpleExplanation"),
            everydayAnalogy = json.getString("everydayAnalogy"),
            whyItMatters = json.getString("whyItMatters"),
            keyTerms = terms,
            reliabilityTip = json.getString("reliabilityTip")
        )
    }

    suspend fun generateVideoLesson(topic: String): AiVideoLesson {
        val prompt = """
            Write a short 4-scene educational documentary script in clear, natural English on this topic:
            $topic
            Make the narration warm, vivid, and memorable—avoid robotic lists—and ensure spokenText reads smoothly aloud.
        """.trimIndent()

        val jsonString = runWithFallback(
            primary = primaryVideoModel,
            fallback = fallbackVideoModel,
            primaryTimeoutMs = PRIMARY_TIMEOUT_MS,
            fallbackTimeoutMs = FALLBACK_TIMEOUT_MS
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("The model did not return a video script.")
        }

        val json = JSONObject(jsonString)
        val scenesJson = json.getJSONArray("scenes")
        val scenes = (0 until scenesJson.length()).map { idx ->
            val obj = scenesJson.getJSONObject(idx)
            val stageStr = obj.optString("stageType", "NEURAL_NODES")
            val stage = VisualStageType.entries.firstOrNull { it.name == stageStr }
                ?: VisualStageType.NEURAL_NODES
            val narration = obj.getString("narration")
            val spoken = obj.optString("spokenText").takeIf { it.isNotBlank() } ?: narration
            VideoScene(
                sceneTitle = obj.getString("sceneTitle"),
                narration = narration,
                visualCaption = obj.getString("visualCaption"),
                stageType = stage,
                spokenText = spoken
            )
        }

        if (scenes.isEmpty()) {
            throw IllegalStateException("No scenes were generated for this lesson.")
        }

        return AiVideoLesson(
            id = "custom_vid_${System.currentTimeMillis()}",
            title = json.getString("title"),
            creator = "AI Mastery Narration",
            durationLabel = "${scenes.size} scenes · Visual & Voice",
            languageBadge = "Custom",
            category = VideoCategory.ARABIC,
            summary = json.getString("summary"),
            scenes = scenes
        )
    }

    private val speechCacheMutex = Mutex()
    private val speechCache = object : LinkedHashMap<String, ByteArray>(TTS_CACHE_MAX_ENTRIES, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, ByteArray>?): Boolean {
            return size > TTS_CACHE_MAX_ENTRIES
        }
    }
    private val inFlightSpeech = mutableMapOf<String, CompletableDeferred<ByteArray?>>()

    @OptIn(PublicPreviewAPI::class)
    private fun createTtsModel(modelName: String, voice: OratorVoice): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
                speechConfig = SpeechConfig(
                    voice = Voice(voice.id),
                    languageCode = "en-US"
                )
            }
        )

    @OptIn(PublicPreviewAPI::class)
    suspend fun synthesizeOratorSpeech(
        rawText: String,
        voice: OratorVoice = OratorVoice.CHARON
    ): ByteArray? {
        val cleanText = sanitizeEnglishSpeech(rawText)
        if (cleanText.isBlank()) return null

        val cacheKey = "${voice.id}:${cleanText.length}:${cleanText.hashCode()}"
        var ownedDeferred: CompletableDeferred<ByteArray?>? = null
        val waitDeferred: CompletableDeferred<ByteArray?>

        speechCacheMutex.withLock {
            speechCache[cacheKey]?.let { return it }
            val existing = inFlightSpeech[cacheKey]
            if (existing != null) {
                waitDeferred = existing
            } else {
                val created = CompletableDeferred<ByteArray?>()
                inFlightSpeech[cacheKey] = created
                ownedDeferred = created
                waitDeferred = created
            }
        }

        if (ownedDeferred == null) {
            return waitDeferred.await()
        }

        val deferred = ownedDeferred!!
        return try {
            val wavBytes = runWithFallback(
                primary = createTtsModel(TTS_PRIMARY_MODEL, voice),
                fallback = createTtsModel(TTS_FALLBACK_MODEL, voice),
                primaryTimeoutMs = TTS_PRIMARY_TIMEOUT_MS,
                fallbackTimeoutMs = TTS_FALLBACK_TIMEOUT_MS
            ) { ttsModel ->
                val prompt = content {
                    text(cleanText, SpeechMetadata(style = ORATOR_SPEECH_STYLE))
                }
                val response = ttsModel.generateContent(prompt)
                val audioPart = response.candidates
                    .firstOrNull()
                    ?.content
                    ?.parts
                    ?.filterIsInstance<InlineDataPart>()
                    ?.firstOrNull { part ->
                        part.inlineData.isNotEmpty() &&
                            (part.mimeType.startsWith("audio/") || part.mimeType.isBlank())
                    }
                    ?: throw IllegalStateException("The audio model did not return playable audio.")

                ensureWavBytes(audioPart.inlineData)
            }

            speechCacheMutex.withLock {
                speechCache[cacheKey] = wavBytes
                inFlightSpeech.remove(cacheKey)
            }
            deferred.complete(wavBytes)
            wavBytes
        } catch (e: CancellationException) {
            speechCacheMutex.withLock {
                inFlightSpeech.remove(cacheKey)
            }
            deferred.cancel(e)
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Orator TTS unavailable; falling back to device TTS", e)
            speechCacheMutex.withLock {
                inFlightSpeech.remove(cacheKey)
            }
            deferred.complete(null)
            null
        }
    }

    suspend fun prefetchOratorSpeech(
        rawText: String,
        voice: OratorVoice = OratorVoice.CHARON
    ) {
        try {
            synthesizeOratorSpeech(rawText, voice)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Silent best-effort prefetch
        }
    }
}
