package com.aftab.archive.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

class ArchiveRepository {
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(35, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

    private fun JSONObject.safeStr(key: String, fallback: String = ""): String {
        return if (!has(key) || isNull(key)) fallback else optString(key, fallback)
    }

    private fun Request.Builder.supabaseHeaders(bearerToken: String = AppConfig.SUPABASE_ANON_KEY): Request.Builder {
        return this
            .header("apikey", AppConfig.SUPABASE_ANON_KEY)
            .header("Authorization", "Bearer $bearerToken")
            .header("Content-Type", "application/json")
    }

    suspend fun fetchPublicEssays(): List<Essay> = withContext(Dispatchers.IO) {
        runCatching {
            val url = "${AppConfig.SUPABASE_URL}/rest/v1/archive_articles?select=*&visibility=eq.public&order=created_at.desc"
            val req = Request.Builder().url(url).get().supabaseHeaders().build()
            client.newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@runCatching emptyList()
                val raw = res.body?.string().orEmpty()
                val arr = JSONArray(raw)
                buildList {
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val title = obj.safeStr("title")
                        val desc = obj.safeStr("description")
                        val body = obj.safeStr("body")
                        val credit = obj.safeStr("credit")
                        val wordCount = body.split(Regex("\\s+")).filter { it.isNotBlank() }.size
                        val mins = (wordCount / 180).coerceAtLeast(2)
                        add(
                            Essay(
                                id = obj.safeStr("id"),
                                category = obj.safeStr("category", "My Own Theories & Thoughts"),
                                status = obj.safeStr("status", "Personal perspective"),
                                author = "Aftab Khan",
                                date = obj.safeStr("created_at").take(10),
                                readTime = "$mins min read",
                                references = credit,
                                credit = credit,
                                titleDefault = title,
                                summaryDefault = desc,
                                bodyDefault = body,
                                titleEn = title,
                                summaryEn = desc,
                                bodyEn = body,
                                titleHi = title,
                                summaryHi = desc,
                                bodyHi = body,
                                isUniversal = obj.optBoolean("is_universal", false),
                                aiApproved = !obj.has("ai_approved") || obj.isNull("ai_approved") || obj.optBoolean("ai_approved", true),
                                isFromCloud = true
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    suspend fun fetchVoiceEpisodes(): List<VoiceEpisode> = withContext(Dispatchers.IO) {
        runCatching {
            val url = "${AppConfig.SUPABASE_URL}/rest/v1/voice_entries?select=*&order=created_at.desc"
            val req = Request.Builder().url(url).get().supabaseHeaders().build()
            client.newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@runCatching emptyList()
                val raw = res.body?.string().orEmpty()
                val arr = JSONArray(raw)
                buildList {
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        add(
                            VoiceEpisode(
                                id = obj.safeStr("id"),
                                title = obj.safeStr("title"),
                                category = obj.safeStr("category", "Philosophy & Existence"),
                                duration = obj.safeStr("duration", "00:00").ifBlank { "00:00" },
                                date = obj.safeStr("created_at").take(10),
                                mediaUrl = obj.safeStr("media_url"),
                                mediaType = obj.safeStr("media_type", "audio"),
                                description = "Aftab Khan · Published Recording",
                                transcript = obj.safeStr("transcript"),
                                isFromCloud = true
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    suspend fun fetchGalleryItems(): List<GalleryArtifact> = withContext(Dispatchers.IO) {
        runCatching {
            val url = "${AppConfig.SUPABASE_URL}/rest/v1/gallery_items?select=*&order=created_at.desc"
            val req = Request.Builder().url(url).get().supabaseHeaders().build()
            client.newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@runCatching emptyList()
                val raw = res.body?.string().orEmpty()
                val arr = JSONArray(raw)
                buildList {
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val gTitle = obj.safeStr("title")
                        val gCaption = obj.safeStr("caption")
                        add(
                            GalleryArtifact(
                                id = obj.safeStr("id"),
                                category = obj.safeStr("category", "Cosmology").ifBlank { "Cosmology" },
                                credit = obj.safeStr("credit", "The Aftab Archive").ifBlank { "The Aftab Archive" },
                                imageUrl = obj.safeStr("image_url").takeIf { it.isNotBlank() },
                                artType = "deepfield",
                                titleDefault = gTitle,
                                descDefault = gCaption,
                                factDefault = gCaption,
                                titleEn = gTitle,
                                descEn = gCaption,
                                factEn = gCaption,
                                titleHi = gTitle,
                                descHi = gCaption,
                                factHi = gCaption,
                                isFromCloud = true
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    suspend fun signUp(name: String, email: String, password: String): AuthResult = withContext(Dispatchers.IO) {
        runCatching {
            val payload = JSONObject().apply {
                put("email", email)
                put("password", password)
                put("data", JSONObject().apply {
                    put("full_name", name.ifBlank { email.substringBefore('@') })
                })
            }
            val req = Request.Builder()
                .url("${AppConfig.SUPABASE_URL}/auth/v1/signup")
                .post(payload.toString().toRequestBody(jsonMediaType))
                .supabaseHeaders()
                .build()

            client.newCall(req).execute().use { res ->
                val bodyStr = res.body?.string().orEmpty()
                val json = runCatching { JSONObject(bodyStr) }.getOrNull()
                if (!res.isSuccessful) {
                    val errMsg = json?.safeStr("msg")
                        ?.ifBlank { json.safeStr("error_description") }
                        ?.ifBlank { json.safeStr("message") }
                        ?.ifBlank { "Sign up failed (${res.code})" }
                        ?: "Sign up failed (${res.code})"
                    return@runCatching AuthResult.Error(errMsg)
                }

                val accessToken = json?.safeStr("access_token").orEmpty()
                val userObj = json?.optJSONObject("user")
                if (accessToken.isNotBlank() && userObj != null) {
                    AuthResult.Authenticated(parseSession(json, email, name))
                } else {
                    AuthResult.EmailConfirmationRequired(
                        "Verification email bheja gaya hai. Confirm karke Sign In karo."
                    )
                }
            }
        }.getOrElse { e ->
            AuthResult.Error(e.localizedMessage ?: "Network error during sign up")
        }
    }

    suspend fun signIn(email: String, password: String): AuthResult = withContext(Dispatchers.IO) {
        runCatching {
            val payload = JSONObject().apply {
                put("email", email)
                put("password", password)
            }
            val req = Request.Builder()
                .url("${AppConfig.SUPABASE_URL}/auth/v1/token?grant_type=password")
                .post(payload.toString().toRequestBody(jsonMediaType))
                .supabaseHeaders()
                .build()

            client.newCall(req).execute().use { res ->
                val bodyStr = res.body?.string().orEmpty()
                val json = runCatching { JSONObject(bodyStr) }.getOrNull()
                if (!res.isSuccessful || json == null) {
                    val errMsg = json?.safeStr("error_description")
                        ?.ifBlank { json.safeStr("msg") }
                        ?.ifBlank { json.safeStr("message") }
                        ?.ifBlank { "Invalid credentials (${res.code})" }
                        ?: "Sign in failed (${res.code})"
                    return@runCatching AuthResult.Error(errMsg)
                }

                val accessToken = json.safeStr("access_token")
                if (accessToken.isBlank()) {
                    return@runCatching AuthResult.Error("No session token received.")
                }
                AuthResult.Authenticated(parseSession(json, email, null))
            }
        }.getOrElse { e ->
            AuthResult.Error(e.localizedMessage ?: "Network error during sign in")
        }
    }

    suspend fun refreshSession(refreshToken: String): UserSession? = withContext(Dispatchers.IO) {
        if (refreshToken.isBlank()) return@withContext null
        runCatching {
            val payload = JSONObject().apply { put("refresh_token", refreshToken) }
            val req = Request.Builder()
                .url("${AppConfig.SUPABASE_URL}/auth/v1/token?grant_type=refresh_token")
                .post(payload.toString().toRequestBody(jsonMediaType))
                .supabaseHeaders()
                .build()

            client.newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@runCatching null
                val json = JSONObject(res.body?.string().orEmpty())
                if (json.safeStr("access_token").isBlank()) return@runCatching null
                parseSession(json, null, null)
            }
        }.getOrNull()
    }

    private fun parseSession(json: JSONObject, fallbackEmail: String?, fallbackName: String?): UserSession {
        val userObj = json.optJSONObject("user")
        val metaObj = userObj?.optJSONObject("user_metadata")
        val email = userObj?.safeStr("email")?.ifBlank { fallbackEmail ?: "" } ?: (fallbackEmail ?: "")
        val userId = userObj?.safeStr("id").orEmpty()
        val metaName = metaObj?.safeStr("full_name").orEmpty()
        val resolvedName = metaName.ifBlank { fallbackName ?: email.substringBefore('@') }
        return UserSession(
            accessToken = json.safeStr("access_token"),
            refreshToken = json.safeStr("refresh_token"),
            userId = userId,
            email = email,
            name = resolvedName
        )
    }

    suspend fun fetchChatMessages(userId: String, accessToken: String): Result<List<ChatMessage>> =
        withContext(Dispatchers.IO) {
            runCatching {
                val encodedId = URLEncoder.encode(userId, "UTF-8")
                val url = "${AppConfig.SUPABASE_URL}/rest/v1/chat_messages?select=*&user_id=eq.$encodedId&order=created_at.asc"
                val req = Request.Builder()
                    .url(url)
                    .get()
                    .supabaseHeaders(accessToken)
                    .build()

                client.newCall(req).execute().use { res ->
                    if (!res.isSuccessful) {
                        val codeMsg = if (res.code == 401) "SESSION_EXPIRED" else "HTTP ${res.code}"
                        throw IllegalStateException(codeMsg)
                    }
                    val arr = JSONArray(res.body?.string().orEmpty())
                    buildList {
                        for (i in 0 until arr.length()) {
                            val obj = arr.getJSONObject(i)
                            add(
                                ChatMessage(
                                    id = obj.safeStr("id"),
                                    userId = obj.safeStr("user_id"),
                                    visitorName = obj.safeStr("visitor_name"),
                                    visitorEmail = obj.safeStr("visitor_email"),
                                    message = obj.safeStr("message"),
                                    sender = obj.safeStr("sender", "visitor"),
                                    createdAt = obj.safeStr("created_at")
                                )
                            )
                        }
                    }
                }
            }
        }

    suspend fun sendChatMessage(session: UserSession, text: String): Result<ChatMessage> =
        withContext(Dispatchers.IO) {
            runCatching {
                val payload = JSONObject().apply {
                    put("user_id", session.userId)
                    put("visitor_name", session.name)
                    put("visitor_email", session.email)
                    put("message", text)
                    put("sender", "visitor")
                }
                val req = Request.Builder()
                    .url("${AppConfig.SUPABASE_URL}/rest/v1/chat_messages")
                    .post(payload.toString().toRequestBody(jsonMediaType))
                    .supabaseHeaders(session.accessToken)
                    .header("Prefer", "return=representation")
                    .build()

                client.newCall(req).execute().use { res ->
                    val raw = res.body?.string().orEmpty()
                    if (!res.isSuccessful) {
                        val codeMsg = if (res.code == 401) "SESSION_EXPIRED" else "Failed to send (${res.code})"
                        throw IllegalStateException(codeMsg)
                    }
                    val arr = runCatching { JSONArray(raw) }.getOrNull()
                    val obj = arr?.optJSONObject(0)
                    if (obj != null) {
                        ChatMessage(
                            id = obj.safeStr("id"),
                            userId = obj.safeStr("user_id"),
                            visitorName = obj.safeStr("visitor_name"),
                            visitorEmail = obj.safeStr("visitor_email"),
                            message = obj.safeStr("message"),
                            sender = obj.safeStr("sender", "visitor"),
                            createdAt = obj.safeStr("created_at")
                        )
                    } else {
                        ChatMessage(
                            id = "local-${System.currentTimeMillis()}",
                            userId = session.userId,
                            visitorName = session.name,
                            visitorEmail = session.email,
                            message = text,
                            sender = "visitor",
                            createdAt = ""
                        )
                    }
                }
            }
        }

    suspend fun queryAftabAi(
        question: String,
        mode: AiMode,
        sources: List<Essay>
    ): String? = withContext(Dispatchers.IO) {
        runCatching {
            val contextText = if (sources.isEmpty()) {
                "None"
            } else {
                sources.joinToString("\n\n---\n\n") { s ->
                    "[Title: ${s.titleDefault} | Status: ${s.status}]\n${s.bodyDefault.take(1400)}"
                }
            }

            val systemPrompt = when (mode) {
                AiMode.AFTAB_MIND ->
                    "You are Aftab AI (Archive Mode) for The Aftab Archive. Answer ONLY from the documented essays provided. If the context does not cover it, say: \"Is topic par Aftab ka documented opinion abhi archive mein available nahi hai.\" Cite essay titles. Reply naturally in Hindi, English, or Hinglish."
                AiMode.KNOWLEDGE ->
                    "You are Aftab AI (Universal Knowledge Mode) for The Aftab Archive. Explain the topic deeply using established science and philosophy. If relevant Aftab Archive essays exist in context, present Aftab's personal view in a separate clearly labeled section. Reply in Hindi, English, or Hinglish."
            }

            val messagesArr = JSONArray().apply {
                put(JSONObject().apply {
                    put("role", "system")
                    put("content", systemPrompt)
                })
                put(JSONObject().apply {
                    put("role", "user")
                    put("content", "Archive Context:\n$contextText\n\nQuestion: $question")
                })
            }

            val payload = JSONObject().apply {
                put("messages", messagesArr)
                put("temperature", 0.6)
            }

            val req = Request.Builder()
                .url(AppConfig.AI_CHAT_ENDPOINT)
                .post(payload.toString().toRequestBody(jsonMediaType))
                .header("Content-Type", "application/json")
                .build()

            client.newCall(req).execute().use { res ->
                if (!res.isSuccessful) return@runCatching null
                val raw = res.body?.string().orEmpty()
                val json = JSONObject(raw)
                val choices = json.optJSONArray("choices")
                val content = choices?.optJSONObject(0)
                    ?.optJSONObject("message")
                    ?.optString("content")
                    ?.trim()
                content?.takeIf { it.isNotBlank() }
            }
        }.getOrNull()
    }
}
