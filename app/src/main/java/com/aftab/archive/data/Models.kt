package com.aftab.archive.data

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
    BOOKS("Books"),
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

data class Essay(
    val id: String,
    val title: String,
    val category: String,
    val status: String,
    val date: String,
    val description: String,
    val credit: String,
    val body: String,
    val isUniversal: Boolean = false,
    val aiApproved: Boolean = true,
    val isFromCloud: Boolean = false
)

data class BookRef(
    val title: String,
    val author: String,
    val domain: String,
    val note: String
)

data class GalleryArtifact(
    val id: String,
    val title: String,
    val category: String,
    val caption: String,
    val credit: String,
    val imageUrl: String? = null,
    val artType: String = "deepfield",
    val isFromCloud: Boolean = false
)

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
