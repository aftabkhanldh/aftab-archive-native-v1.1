package com.aftab.archive.data

enum class AppLanguage(val code: String, val badge: String) {
    EN("en", "EN"),
    HI("hi", "हिं")
}

enum class ArchiveTab {
    HOME,
    LIBRARY,
    GALLERY,
    VOICE,
    AI,
    CONNECT
}

enum class LibrarySubTab {
    ESSAYS,
    BOOKS,
    SAVED
}

enum class ReaderTheme {
    ANCIENT_PARCHMENT,
    DARK_INK
}

enum class AiMode {
    KNOWLEDGE,
    AFTAB_MIND
}

data class EssayProgress(
    val percent: Int = 0,
    val lastPage: Int = 0
)

data class Essay(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val category: String,
    val status: String,
    val author: String = "Aftab Khan",
    val date: String,
    val readTimeEn: String,
    val readTimeHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val references: String,
    val bodyEn: String,
    val bodyHi: String,
    val isUniversal: Boolean = false,
    val aiApproved: Boolean = true,
    val isFromCloud: Boolean = false
) {
    fun title(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && titleHi.isNotBlank()) titleHi else titleEn

    fun summary(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && summaryHi.isNotBlank()) summaryHi else summaryEn

    fun body(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && bodyHi.isNotBlank()) bodyHi else bodyEn

    fun readTime(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && readTimeHi.isNotBlank()) readTimeHi else readTimeEn
}

data class BookRef(
    val title: String,
    val author: String,
    val domainEn: String,
    val domainHi: String,
    val noteEn: String,
    val noteHi: String
) {
    fun domain(lang: AppLanguage) = if (lang == AppLanguage.HI) domainHi else domainEn
    fun note(lang: AppLanguage) = if (lang == AppLanguage.HI) noteHi else noteEn
}

data class GalleryArtifact(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val category: String,
    val descEn: String,
    val descHi: String,
    val factEn: String,
    val factHi: String,
    val credit: String,
    val imageUrl: String? = null,
    val artType: String = "deepfield",
    val isFromCloud: Boolean = false
) {
    fun title(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && titleHi.isNotBlank()) titleHi else titleEn

    fun desc(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && descHi.isNotBlank()) descHi else descEn

    fun fact(lang: AppLanguage): String =
        if (lang == AppLanguage.HI && factHi.isNotBlank()) factHi else factEn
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
