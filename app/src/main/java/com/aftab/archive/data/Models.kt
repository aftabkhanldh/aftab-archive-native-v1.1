package com.aftab.archive.data

enum class ContentMode(val label: String) {
    DEFAULT("Default"),
    EN("English"),
    HI("हिन्दी")
}

enum class AboutLang(val code: String, val label: String) {
    HI("hi", "हिन्दी"),
    EN("en", "English")
}

enum class ArchiveTab(val label: String) {
    HOME("Home"),
    LIBRARY("Library"),
    GALLERY("Gallery"),
    VOICE("Voice"),
    AI("Aftab AI"),
    CONNECT("Connect")
}

enum class LibrarySubTab(val label: String) {
    ESSAYS("Essays"),
    BOOKS("Books & Credits"),
    SAVED("Saved")
}

enum class ReaderTheme {
    ANCIENT_PARCHMENT,
    DARK_INK
}

enum class AiMode(val title: String, val subtitle: String) {
    KNOWLEDGE(
        title = "Explore Knowledge",
        subtitle = "Science, philosophy, cosmology aur universal questions — Aftab ke documented notes se clearly alag rakh kar."
    ),
    AFTAB_MIND(
        title = "Explore Aftab's Mind",
        subtitle = "Sirf Aftab ke documented essays aur recordings se jawab, exact clickable sources ke saath."
    )
}

data class EssayProgress(
    val percent: Int = 0,
    val lastPage: Int = 0
)

data class Essay(
    val id: String,
    val category: String,
    val status: String,
    val author: String = "Aftab Khan",
    val date: String,
    val readTime: String = "5 min read",
    val references: String = "",
    val credit: String = "",
    val titleDefault: String,
    val summaryDefault: String,
    val bodyDefault: String,
    val titleEn: String = "",
    val summaryEn: String = "",
    val bodyEn: String = "",
    val titleHi: String = "",
    val summaryHi: String = "",
    val bodyHi: String = "",
    val isUniversal: Boolean = false,
    val aiApproved: Boolean = true,
    val isFromCloud: Boolean = false
) {
    fun title(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> titleEn.ifBlank { titleDefault }
        ContentMode.HI -> titleHi.ifBlank { titleDefault }
        ContentMode.DEFAULT -> titleDefault
    }

    fun summary(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> summaryEn.ifBlank { summaryDefault }
        ContentMode.HI -> summaryHi.ifBlank { summaryDefault }
        ContentMode.DEFAULT -> summaryDefault
    }

    fun body(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> bodyEn.ifBlank { bodyDefault }
        ContentMode.HI -> bodyHi.ifBlank { bodyDefault }
        ContentMode.DEFAULT -> bodyDefault
    }
}

data class BookRef(
    val title: String,
    val author: String,
    val domain: String,
    val note: String
)

data class GalleryArtifact(
    val id: String,
    val category: String,
    val credit: String,
    val imageUrl: String? = null,
    val artType: String = "deepfield",
    val titleDefault: String,
    val descDefault: String,
    val factDefault: String,
    val titleEn: String = "",
    val descEn: String = "",
    val factEn: String = "",
    val titleHi: String = "",
    val descHi: String = "",
    val factHi: String = "",
    val isFromCloud: Boolean = false
) {
    fun title(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> titleEn.ifBlank { titleDefault }
        ContentMode.HI -> titleHi.ifBlank { titleDefault }
        ContentMode.DEFAULT -> titleDefault
    }

    fun desc(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> descEn.ifBlank { descDefault }
        ContentMode.HI -> descHi.ifBlank { descDefault }
        ContentMode.DEFAULT -> descDefault
    }

    fun fact(mode: ContentMode): String = when (mode) {
        ContentMode.EN -> factEn.ifBlank { factDefault }
        ContentMode.HI -> factHi.ifBlank { factDefault }
        ContentMode.DEFAULT -> factDefault
    }
}

data class VoiceEpisode(
    val id: String,
    val title: String,
    val category: String,
    val duration: String,
    val date: String,
    val mediaUrl: String,
    val mediaType: String,
    val description: String,
    val transcript: String,
    val isFromCloud: Boolean = false
)

data class AiMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val citedEssays: List<Essay> = emptyList(),
    val isThinking: Boolean = false
)

data class ChatMessage(
    val id: String,
    val userId: String,
    val visitorName: String,
    val visitorEmail: String,
    val message: String,
    val sender: String, // "visitor" | "admin"
    val createdAt: String
)

data class UserSession(
    val accessToken: String,
    val refreshToken: String,
    val userId: String,
    val email: String,
    val name: String
)

sealed class AuthResult {
    data class Authenticated(val session: UserSession) : AuthResult()
    data class EmailConfirmationRequired(val message: String) : AuthResult()
    data class Error(val message: String) : AuthResult()
}
