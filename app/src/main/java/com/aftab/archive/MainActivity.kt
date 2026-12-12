package com.aftab.archive

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aftab.archive.data.ArchiveTab
import com.aftab.archive.data.UiStrings
import com.aftab.archive.ui.ArchiveViewModel
import com.aftab.archive.ui.components.AnimatedStarfieldBackground
import com.aftab.archive.ui.components.ArchiveTopBar
import com.aftab.archive.ui.components.CosmicBottomNavBar
import com.aftab.archive.ui.components.CosmicSplashScreen
import com.aftab.archive.ui.screens.AboutAftabDialog
import com.aftab.archive.ui.screens.AftabAiScreen
import com.aftab.archive.ui.screens.ConnectScreen
import com.aftab.archive.ui.screens.GalleryLightboxDialog
import com.aftab.archive.ui.screens.GalleryScreen
import com.aftab.archive.ui.screens.HomeScreen
import com.aftab.archive.ui.screens.LibraryScreen
import com.aftab.archive.ui.screens.ReadingRoomDialog
import com.aftab.archive.ui.screens.VoiceScreen
import com.aftab.archive.ui.theme.AftabArchiveTheme
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#070403")),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#070403"))
        )
        super.onCreate(savedInstanceState)
        setContent {
            AftabArchiveTheme {
                AftabArchiveRoot()
            }
        }
    }
}

@Composable
private fun AftabArchiveRoot(viewModel: ArchiveViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()
    val voiceState by viewModel.voiceState.collectAsState()
    val ui = UiStrings.get(state.language)

    LaunchedEffect(state.statusToast) {
        if (state.statusToast != null) {
            delay(2400L)
            viewModel.clearToast()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Live Cosmic Starfield Canvas Behind All Screens
        AnimatedStarfieldBackground(paused = state.batterySaver || state.showSplash)

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                ArchiveTopBar(
                    ui = ui,
                    language = state.language,
                    batterySaver = state.batterySaver,
                    onToggleLanguage = viewModel::toggleLanguage,
                    onToggleBatterySaver = viewModel::toggleBatterySaver,
                    onOpenAbout = { viewModel.setAboutDialogVisible(true) },
                    onLogoClick = { viewModel.selectTab(ArchiveTab.HOME) }
                )
            },
            bottomBar = {
                CosmicBottomNavBar(
                    ui = ui,
                    currentTab = state.currentTab,
                    onSelectTab = viewModel::selectTab
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                AnimatedContent(
                    targetState = state.currentTab,
                    transitionSpec = {
                        fadeIn(tween(220)).togetherWith(fadeOut(tween(160)))
                    },
                    label = "tabTransition"
                ) { tab ->
                    when (tab) {
                        ArchiveTab.HOME -> HomeScreen(
                            ui = ui,
                            language = state.language,
                            essays = state.essays,
                            onExploreLibrary = { viewModel.selectTab(ArchiveTab.LIBRARY) },
                            onAskAi = { viewModel.selectTab(ArchiveTab.AI) },
                            onReplayIntro = viewModel::replaySplash,
                            onOpenAbout = { viewModel.setAboutDialogVisible(true) },
                            onSelectDomain = viewModel::openDomainInLibrary,
                            onOpenEssay = viewModel::openEssay
                        )

                        ArchiveTab.LIBRARY -> LibraryScreen(
                            ui = ui,
                            language = state.language,
                            essays = state.essays,
                            subTab = state.librarySubTab,
                            query = state.libraryQuery,
                            selectedCategory = state.selectedCategory,
                            selectedStatus = state.selectedStatus,
                            bookmarkedIds = state.bookmarkedIds,
                            essayProgress = state.essayProgress,
                            isSyncing = state.isSyncingCloud,
                            onSubTabChange = viewModel::setLibrarySubTab,
                            onQueryChange = viewModel::setLibraryQuery,
                            onCategoryChange = viewModel::setLibraryCategory,
                            onStatusChange = viewModel::setLibraryStatus,
                            onToggleBookmark = viewModel::toggleBookmark,
                            onOpenEssay = viewModel::openEssay,
                            onRefreshCloud = viewModel::hydrateFromCloud
                        )

                        ArchiveTab.GALLERY -> GalleryScreen(
                            ui = ui,
                            language = state.language,
                            items = state.galleryItems,
                            query = state.galleryQuery,
                            selectedCategory = state.galleryCategory,
                            onQueryChange = viewModel::setGalleryQuery,
                            onCategoryChange = viewModel::setGalleryCategory,
                            onOpenItem = viewModel::openLightbox
                        )

                        ArchiveTab.VOICE -> VoiceScreen(
                            ui = ui,
                            language = state.language,
                            episodes = state.voiceEpisodes,
                            playerState = voiceState,
                            onSelectEpisode = viewModel::selectVoiceEpisode,
                            onTogglePlayPause = viewModel::toggleVoicePlayPause,
                            onSeek = viewModel::seekVoice,
                            onCycleSpeed = viewModel::cycleVoiceSpeed
                        )

                        ArchiveTab.AI -> AftabAiScreen(
                            ui = ui,
                            language = state.language,
                            mode = state.aiMode,
                            messages = state.aiMessages,
                            onModeChange = viewModel::setAiMode,
                            onAskQuestion = viewModel::askAftabAi,
                            onOpenEssay = viewModel::openEssay
                        )

                        ArchiveTab.CONNECT -> ConnectScreen(
                            ui = ui,
                            userSession = state.userSession,
                            isCreateAccountMode = state.isCreateAccountMode,
                            authLoading = state.authLoading,
                            authMessage = state.authMessage,
                            authIsError = state.authIsError,
                            chatMessages = state.chatMessages,
                            chatLoading = state.chatLoading,
                            chatSending = state.chatSending,
                            onAuthModeChange = viewModel::setAuthMode,
                            onSubmitAuth = viewModel::submitAuth,
                            onSignOut = viewModel::signOut,
                            onRefreshChat = { viewModel.refreshChatMessages(showSyncedToast = true) },
                            onSendMessage = viewModel::sendChatMessage
                        )
                    }
                }
            }
        }

        // Floating Status Toast
        AnimatedVisibility(
            visible = state.statusToast != null,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(240)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 92.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = CosmicColors.SurfaceElevated,
                border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.55f)),
                shadowElevation = 6.dp
            ) {
                Text(
                    text = state.statusToast.orEmpty(),
                    fontSize = 12.5.sp,
                    color = CosmicColors.GoldBright,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }

        // Native Book Reading Room Overlay
        state.activeReadingEssay?.let { openEssay ->
            ReadingRoomDialog(
                ui = ui,
                language = state.language,
                essay = openEssay,
                initialProgress = state.essayProgress[openEssay.id],
                readerTheme = state.readerTheme,
                fontSizeSp = state.readerFontSizeSp,
                isBookmarked = state.bookmarkedIds.contains(openEssay.id),
                onProgressChanged = { pageIdx, total ->
                    viewModel.updateReadingProgress(openEssay.id, pageIdx, total)
                },
                onToggleBookmark = { viewModel.toggleBookmark(openEssay.id) },
                onToggleTheme = viewModel::toggleReaderTheme,
                onFontSmaller = { viewModel.adjustReaderFontSize(-1.5f) },
                onFontLarger = { viewModel.adjustReaderFontSize(+1.5f) },
                onDismiss = viewModel::closeReadingRoom
            )
        }

        // Gallery Lightbox Overlay with Swipe & 1..100 Counter
        state.activeLightboxItem?.let { item ->
            GalleryLightboxDialog(
                ui = ui,
                language = state.language,
                allItems = state.galleryItems,
                initialItem = item,
                onDismiss = viewModel::closeLightbox
            )
        }

        // About AK Modal
        if (state.showAboutDialog) {
            AboutAftabDialog(
                ui = ui,
                onDismiss = { viewModel.setAboutDialogVisible(false) }
            )
        }

        // Native 4-Act Animated Cosmic Splash Screen Overlay
        AnimatedVisibility(
            visible = state.showSplash,
            exit = fadeOut(tween(420))
        ) {
            CosmicSplashScreen(
                ui = ui,
                onFinished = viewModel::dismissSplash
            )
        }
    }
}
