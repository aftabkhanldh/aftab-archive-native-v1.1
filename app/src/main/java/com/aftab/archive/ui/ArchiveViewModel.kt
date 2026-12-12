package com.aftab.archive.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.aftab.archive.audio.VoiceAudioController
import com.aftab.archive.audio.VoicePlayerState
import com.aftab.archive.data.AiMessage
import com.aftab.archive.data.AiMode
import com.aftab.archive.data.AppLanguage
import com.aftab.archive.data.ArchiveRepository
import com.aftab.archive.data.ArchiveTab
import com.aftab.archive.data.AssetDataLoader
import com.aftab.archive.data.AuthResult
import com.aftab.archive.data.ChatMessage
import com.aftab.archive.data.Essay
import com.aftab.archive.data.EssayProgress
import com.aftab.archive.data.GalleryArtifact
import com.aftab.archive.data.LibrarySubTab
import com.aftab.archive.data.LocalPrefs
import com.aftab.archive.data.ReaderTheme
import com.aftab.archive.data.StarterData
import com.aftab.archive.data.UiStrings
import com.aftab.archive.data.UserSession
import com.aftab.archive.data.VoiceEpisode
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ArchiveUiState(
    val language: AppLanguage = AppLanguage.EN,
    val showSplash: Boolean = true,
    val currentTab: ArchiveTab = ArchiveTab.HOME,
    val batterySaver: Boolean = false,
    val statusToast: String? = null,
    val showAboutDialog: Boolean = false,

    // Cloud & Archive Data
    val isSyncingCloud: Boolean = false,
    val essays: List<Essay> = emptyList(),
    val galleryItems: List<GalleryArtifact> = emptyList(),
    val voiceEpisodes: List<VoiceEpisode> = StarterData.voiceEpisodes,

    // Library Filters, Bookmarks & Reading Progress
    val librarySubTab: LibrarySubTab = LibrarySubTab.ESSAYS,
    val libraryQuery: String = "",
    val selectedCategory: String = "All",
    val selectedStatus: String = "All",
    val bookmarkedIds: Set<String> = emptySet(),
    val essayProgress: Map<String, EssayProgress> = emptyMap(),

    // Native Book Reading Room
    val activeReadingEssay: Essay? = null,
    val readerTheme: ReaderTheme = ReaderTheme.ANCIENT_PARCHMENT,
    val readerFontSizeSp: Float = 17f,

    // Gallery Lightbox
    val galleryQuery: String = "",
    val galleryCategory: String = "All",
    val activeLightboxItem: GalleryArtifact? = null,

    // Aftab AI
    val aiMode: AiMode = AiMode.KNOWLEDGE,
    val aiMessages: List<AiMessage> = emptyList(),

    // Connect (Chat with AK)
    val userSession: UserSession? = null,
    val isCreateAccountMode: Boolean = false,
    val authLoading: Boolean = false,
    val authMessage: String? = null,
    val authIsError: Boolean = false,
    val chatMessages: List<ChatMessage> = emptyList(),
    val chatLoading: Boolean = false,
    val chatSending: Boolean = false
)

class ArchiveViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = LocalPrefs(application)
    private val repo = ArchiveRepository()
    private val audioController = VoiceAudioController(application, viewModelScope)

    private val localEssays: List<Essay> = AssetDataLoader.loadEssays(application)
    private val localGallery: List<GalleryArtifact> = AssetDataLoader.loadGallery(application)

    private val initialLang = prefs.getLanguage()
    private val initialStrings = UiStrings.get(initialLang)

    private val _uiState = MutableStateFlow(
        ArchiveUiState(
            language = initialLang,
            batterySaver = prefs.isBatterySaver(),
            essays = localEssays,
            galleryItems = localGallery,
            bookmarkedIds = prefs.getBookmarks(),
            essayProgress = prefs.getAllEssayProgress(localEssays.map { it.id }),
            readerFontSizeSp = prefs.getReaderFontSize(),
            readerTheme = prefs.getReaderTheme(),
            userSession = prefs.getUserSession(),
            aiMessages = listOf(
                AiMessage(
                    id = "ai-welcome",
                    isUser = false,
                    text = initialStrings.aiWelcome
                )
            )
        )
    )
    val uiState: StateFlow<ArchiveUiState> = _uiState.asStateFlow()
    val voiceState: StateFlow<VoicePlayerState> = audioController.state

    private var chatPollJob: Job? = null

    init {
        audioController.selectEpisode(StarterData.voiceEpisodes.first())
        hydrateFromCloud()
        if (_uiState.value.userSession != null) {
            refreshChatMessages()
        }
    }

    fun toggleLanguage() {
        val next = if (_uiState.value.language == AppLanguage.EN) AppLanguage.HI else AppLanguage.EN
        prefs.saveLanguage(next)
        val strings = UiStrings.get(next)
        _uiState.update { state ->
            val updatedAi = state.aiMessages.map { msg ->
                if (msg.id == "ai-welcome") msg.copy(text = strings.aiWelcome) else msg
            }
            state.copy(
                language = next,
                aiMessages = updatedAi,
                statusToast = strings.languageSwitchedToast
            )
        }
    }

    fun dismissSplash() {
        _uiState.update { it.copy(showSplash = false) }
    }

    fun replaySplash() {
        _uiState.update { it.copy(showSplash = true) }
    }

    fun selectTab(tab: ArchiveTab) {
        _uiState.update { it.copy(currentTab = tab) }
        if (tab == ArchiveTab.CONNECT && _uiState.value.userSession != null) {
            startChatPolling()
        } else {
            stopChatPolling()
        }
    }

    fun openDomainInLibrary(category: String) {
        _uiState.update {
            it.copy(
                currentTab = ArchiveTab.LIBRARY,
                librarySubTab = LibrarySubTab.ESSAYS,
                selectedCategory = category,
                selectedStatus = "All"
            )
        }
    }

    fun toggleBatterySaver() {
        val next = !_uiState.value.batterySaver
        prefs.setBatterySaver(next)
        val strings = UiStrings.get(_uiState.value.language)
        _uiState.update {
            it.copy(
                batterySaver = next,
                statusToast = if (next) strings.batterySaverOnToast else strings.liveCosmosToast
            )
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(statusToast = null) }
    }

    fun setAboutDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showAboutDialog = visible) }
    }

    fun hydrateFromCloud() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSyncingCloud = true) }
            val essaysDef = async { repo.fetchPublicEssays() }
            val voiceDef = async { repo.fetchVoiceEpisodes() }
            val galleryDef = async { repo.fetchGalleryItems() }

            val cloudEssays = essaysDef.await()
            val cloudVoice = voiceDef.await()
            val cloudGallery = galleryDef.await()

            val mergedEssays = mergeEssays(cloudEssays, localEssays)
            val mergedVoice = mergeVoice(cloudVoice, StarterData.voiceEpisodes)
            val mergedGallery = mergeGallery(cloudGallery, localGallery)

            _uiState.update {
                it.copy(
                    isSyncingCloud = false,
                    essays = mergedEssays,
                    voiceEpisodes = mergedVoice,
                    galleryItems = mergedGallery,
                    essayProgress = prefs.getAllEssayProgress(mergedEssays.map { e -> e.id })
                )
            }

            if (cloudVoice.isNotEmpty() && audioController.state.value.activeEpisode?.id == StarterData.voiceEpisodes.firstOrNull()?.id) {
                audioController.selectEpisode(mergedVoice.first())
            }
        }
    }

    private fun mergeEssays(cloud: List<Essay>, local: List<Essay>): List<Essay> {
        val seenIds = cloud.map { it.id }.toHashSet()
        val seenTitles = cloud.map { it.titleEn.lowercase().trim() }.toHashSet()
        return cloud + local.filter {
            it.id !in seenIds &&
                it.titleEn.lowercase().trim() !in seenTitles &&
                it.titleHi.lowercase().trim() !in seenTitles
        }
    }

    private fun mergeVoice(cloud: List<VoiceEpisode>, starter: List<VoiceEpisode>): List<VoiceEpisode> {
        val seenIds = cloud.map { it.id }.toHashSet()
        return cloud + starter.filter { it.id !in seenIds }
    }

    private fun mergeGallery(cloud: List<GalleryArtifact>, local: List<GalleryArtifact>): List<GalleryArtifact> {
        val seenIds = cloud.map { it.id }.toHashSet()
        val seenTitles = cloud.map { it.titleEn.lowercase().trim() }.toHashSet()
        return cloud + local.filter {
            it.id !in seenIds && it.titleEn.lowercase().trim() !in seenTitles
        }
    }

    // Library Actions
    fun setLibrarySubTab(subTab: LibrarySubTab) {
        _uiState.update { it.copy(librarySubTab = subTab) }
    }

    fun setLibraryQuery(query: String) {
        _uiState.update { it.copy(libraryQuery = query) }
    }

    fun setLibraryCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun setLibraryStatus(status: String) {
        _uiState.update { it.copy(selectedStatus = status) }
    }

    fun toggleBookmark(essayId: String) {
        val current = _uiState.value.bookmarkedIds.toMutableSet()
        val added = if (current.contains(essayId)) {
            current.remove(essayId)
            false
        } else {
            current.add(essayId)
            true
        }
        prefs.saveBookmarks(current)
        val strings = UiStrings.get(_uiState.value.language)
        _uiState.update {
            it.copy(
                bookmarkedIds = current,
                statusToast = if (added) strings.bookmarkAddedToast else strings.bookmarkRemovedToast
            )
        }
    }

    // Reading Room & Progress Actions
    fun openEssay(essay: Essay) {
        _uiState.update { it.copy(activeReadingEssay = essay) }
    }

    fun closeReadingRoom() {
        _uiState.update { it.copy(activeReadingEssay = null) }
    }

    fun updateReadingProgress(essayId: String, pageIndex: Int, totalPages: Int) {
        val safeTotal = totalPages.coerceAtLeast(1)
        val pct = (((pageIndex + 1).toFloat() / safeTotal.toFloat()) * 100f).toInt().coerceIn(0, 100)
        prefs.saveEssayProgress(essayId, pct, pageIndex)
        val updated = prefs.getEssayProgress(essayId)
        _uiState.update { state ->
            state.copy(
                essayProgress = state.essayProgress + (essayId to updated)
            )
        }
    }

    fun toggleReaderTheme() {
        val next = if (_uiState.value.readerTheme == ReaderTheme.ANCIENT_PARCHMENT) {
            ReaderTheme.DARK_INK
        } else {
            ReaderTheme.ANCIENT_PARCHMENT
        }
        prefs.saveReaderTheme(next)
        _uiState.update { it.copy(readerTheme = next) }
    }

    fun adjustReaderFontSize(delta: Float) {
        val next = (_uiState.value.readerFontSizeSp + delta).coerceIn(13f, 25f)
        prefs.saveReaderFontSize(next)
        _uiState.update { it.copy(readerFontSizeSp = next) }
    }

    // Gallery Actions
    fun setGalleryQuery(query: String) {
        _uiState.update { it.copy(galleryQuery = query) }
    }

    fun setGalleryCategory(category: String) {
        _uiState.update { it.copy(galleryCategory = category) }
    }

    fun openLightbox(item: GalleryArtifact) {
        _uiState.update { it.copy(activeLightboxItem = item) }
    }

    fun closeLightbox() {
        _uiState.update { it.copy(activeLightboxItem = null) }
    }

    // Voice Actions
    fun selectVoiceEpisode(episode: VoiceEpisode) {
        audioController.selectEpisode(episode)
    }

    fun toggleVoicePlayPause() {
        audioController.togglePlayPause()
    }

    fun seekVoice(fraction: Float) {
        audioController.seekTo(fraction)
    }

    fun cycleVoiceSpeed() {
        audioController.cycleSpeed()
    }

    // Aftab AI Actions
    fun setAiMode(mode: AiMode) {
        _uiState.update { it.copy(aiMode = mode) }
    }

    fun askAftabAi(question: String) {
        val trimmed = question.trim()
        if (trimmed.isBlank()) return

        val lang = _uiState.value.language
        val strings = UiStrings.get(lang)
        val userMsg = AiMessage(
            id = "u-${System.currentTimeMillis()}",
            isUser = true,
            text = trimmed
        )
        val thinkingId = "ai-think-${System.currentTimeMillis()}"
        val thinkingMsg = AiMessage(
            id = thinkingId,
            isUser = false,
            text = strings.aiSynthesizing,
            isThinking = true
        )

        _uiState.update {
            it.copy(aiMessages = it.aiMessages + userMsg + thinkingMsg)
        }

        val currentMode = _uiState.value.aiMode
        val cited = retrieveRelevantEssays(trimmed)

        viewModelScope.launch {
            val liveReply = repo.queryAftabAi(trimmed, currentMode, cited)
            val finalText = liveReply ?: buildLocalFallbackReply(currentMode, cited, lang)

            _uiState.update { state ->
                val updatedList = state.aiMessages.map { msg ->
                    if (msg.id == thinkingId) {
                        msg.copy(
                            text = finalText,
                            citedEssays = cited,
                            isThinking = false
                        )
                    } else msg
                }
                state.copy(aiMessages = updatedList)
            }
        }
    }

    private fun retrieveRelevantEssays(query: String): List<Essay> {
        val tokens = query.lowercase()
            .replace(Regex("[^a-z0-9\\p{L}\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.length > 2 }
        if (tokens.isEmpty()) return emptyList()

        return _uiState.value.essays
            .filter { it.aiApproved }
            .mapNotNull { essay ->
                val titleHay = "${essay.titleEn} ${essay.titleHi}".lowercase()
                val hay = "${essay.titleEn} ${essay.titleHi} ${essay.summaryEn} ${essay.summaryHi} ${essay.bodyEn} ${essay.bodyHi} ${essay.category} ${essay.references}".lowercase()
                var score = 0
                for (tok in tokens) {
                    if (titleHay.contains(tok)) score += 4
                    else if (hay.contains(tok)) score += 1
                }
                if (score > 0) essay to score else null
            }
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }
    }

    private fun buildLocalFallbackReply(mode: AiMode, sources: List<Essay>, lang: AppLanguage): String {
        return if (mode == AiMode.AFTAB_MIND) {
            if (sources.isEmpty()) {
                if (lang == AppLanguage.HI) {
                    "इस विषय पर आफ़ताब का दस्तावेज़ी विचार अभी अभिलेख में उपलब्ध नहीं है। सार्वभौमिक विज्ञान या दर्शन के लिए 'ज्ञान की खोज' मोड चुनें।"
                } else {
                    "Aftab's documented view on this topic is not yet in the archive. Switch to 'Explore Knowledge' for universal science and philosophy."
                }
            } else {
                val top = sources.first()
                val excerpt = top.body(lang).split(Regex("\\n+")).take(2).joinToString("\n\n")
                val prefix = if (lang == AppLanguage.HI) "आफ़ताब के अभिलेख से" else "From Aftab's Archive"
                "$prefix (${top.status}):\n\n$excerpt"
            }
        } else {
            if (sources.isNotEmpty()) {
                val top = sources.first()
                val paras = top.body(lang).split(Regex("\\n+")).filter { it.isNotBlank() }
                val first = paras.firstOrNull().orEmpty()
                val last = paras.lastOrNull().orEmpty()
                "$first\n\n— ${top.title(lang)}\n$last"
            } else {
                if (lang == AppLanguage.HI) {
                    "यह एक गहरा प्रश्न है। लाइब्रेरी में ब्रह्मांड विज्ञान, क्वांटम भौतिकी, अज्ञेयवाद और न्यूरोसाइंस के 50 निबंध पढ़कर शुरुआत कर सकते हैं।"
                } else {
                    "That is a deep inquiry. Explore the 50 essays across Cosmology, Quantum Physics, Agnosticism, and Neuroscience in the Library."
                }
            }
        }
    }

    // Connect (Auth & Two-Way Chat with AK)
    fun setAuthMode(createAccount: Boolean) {
        _uiState.update {
            it.copy(
                isCreateAccountMode = createAccount,
                authMessage = null,
                authIsError = false
            )
        }
    }

    fun submitAuth(name: String, email: String, password: String) {
        val cleanEmail = email.trim()
        val cleanName = name.trim()
        val strings = UiStrings.get(_uiState.value.language)
        if (cleanEmail.isBlank() || password.length < 6) {
            _uiState.update {
                it.copy(
                    authMessage = strings.connectValidationErr,
                    authIsError = true
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(authLoading = true, authMessage = null, authIsError = false) }
            val result = if (_uiState.value.isCreateAccountMode) {
                repo.signUp(cleanName, cleanEmail, password)
            } else {
                repo.signIn(cleanEmail, password)
            }

            when (result) {
                is AuthResult.Authenticated -> {
                    prefs.saveUserSession(result.session)
                    _uiState.update {
                        it.copy(
                            authLoading = false,
                            userSession = result.session,
                            authMessage = null,
                            authIsError = false
                        )
                    }
                    refreshChatMessages()
                    if (_uiState.value.currentTab == ArchiveTab.CONNECT) {
                        startChatPolling()
                    }
                }
                is AuthResult.EmailConfirmationRequired -> {
                    _uiState.update {
                        it.copy(
                            authLoading = false,
                            isCreateAccountMode = false,
                            authMessage = result.message,
                            authIsError = false
                        )
                    }
                }
                is AuthResult.Error -> {
                    _uiState.update {
                        it.copy(
                            authLoading = false,
                            authMessage = result.message,
                            authIsError = true
                        )
                    }
                }
            }
        }
    }

    fun signOut() {
        stopChatPolling()
        prefs.clearUserSession()
        _uiState.update {
            it.copy(
                userSession = null,
                chatMessages = emptyList(),
                authMessage = null,
                authIsError = false
            )
        }
    }

    fun refreshChatMessages(showSyncedToast: Boolean = false) {
        val session = _uiState.value.userSession ?: return
        val strings = UiStrings.get(_uiState.value.language)
        viewModelScope.launch {
            _uiState.update { it.copy(chatLoading = true) }
            var res = repo.fetchChatMessages(session.userId, session.accessToken)
            if (res.isFailure && res.exceptionOrNull()?.message == "SESSION_EXPIRED" && session.refreshToken.isNotBlank()) {
                val refreshed = repo.refreshSession(session.refreshToken)
                if (refreshed != null) {
                    prefs.saveUserSession(refreshed)
                    _uiState.update { it.copy(userSession = refreshed) }
                    res = repo.fetchChatMessages(refreshed.userId, refreshed.accessToken)
                } else {
                    signOut()
                    _uiState.update {
                        it.copy(
                            chatLoading = false,
                            authMessage = "Session expired. Please sign in again.",
                            authIsError = true
                        )
                    }
                    return@launch
                }
            }

            res.onSuccess { msgs ->
                _uiState.update {
                    it.copy(
                        chatLoading = false,
                        chatMessages = msgs,
                        statusToast = if (showSyncedToast) strings.chatSyncedToast else it.statusToast
                    )
                }
            }.onFailure {
                _uiState.update { it.copy(chatLoading = false) }
            }
        }
    }

    fun sendChatMessage(text: String) {
        val session = _uiState.value.userSession ?: return
        val clean = text.trim()
        if (clean.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(chatSending = true) }
            val result = repo.sendChatMessage(session, clean)
            result.onSuccess { sent ->
                _uiState.update {
                    it.copy(
                        chatSending = false,
                        chatMessages = it.chatMessages + sent
                    )
                }
                refreshChatMessages()
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        chatSending = false,
                        statusToast = err.message ?: "Failed to send message"
                    )
                }
            }
        }
    }

    private fun startChatPolling() {
        if (chatPollJob?.isActive == true) return
        chatPollJob = viewModelScope.launch {
            while (true) {
                delay(5_000L)
                if (_uiState.value.currentTab == ArchiveTab.CONNECT && _uiState.value.userSession != null) {
                    refreshChatMessages(showSyncedToast = false)
                } else {
                    break
                }
            }
        }
    }

    private fun stopChatPolling() {
        chatPollJob?.cancel()
        chatPollJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopChatPolling()
        audioController.release()
    }
}
