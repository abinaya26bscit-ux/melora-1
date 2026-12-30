package com.melora.folk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.audio.FolkAudioEngine
import com.melora.folk.data.FolkRepository
import com.melora.folk.data.MeloraPreferences
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.InstrumentFamily
import com.melora.folk.model.RegionFilter
import com.melora.folk.ui.components.MiniPlayerBar
import com.melora.folk.ui.screens.ExploreScreen
import com.melora.folk.ui.screens.HomeScreen
import com.melora.folk.ui.screens.InstrumentsScreen
import com.melora.folk.ui.screens.PunjabScreen
import com.melora.folk.ui.screens.QuizScreen
import com.melora.folk.ui.screens.TamilNaduInstrumentsScreen
import com.melora.folk.ui.screens.TamilNaduScreen
import com.melora.folk.ui.sheets.InstrumentDetailDialog
import com.melora.folk.ui.sheets.NowPlayingSheet
import com.melora.folk.ui.sheets.TraditionDetailDialog
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.MeloraTheme
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.WarmAlabaster

private enum class MeloraTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("Home", Icons.Filled.Home, Icons.Outlined.Home),
    EXPLORE("Explore", Icons.Filled.Explore, Icons.Outlined.Explore),
    INSTRUMENTS("Instruments", Icons.Filled.MusicNote, Icons.Outlined.MusicNote),
    QUIZ("Quiz", Icons.Filled.Quiz, Icons.Outlined.Quiz)
}

class MainActivity : ComponentActivity() {

    private lateinit var audioEngine: FolkAudioEngine
    private lateinit var prefs: MeloraPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        audioEngine = FolkAudioEngine()
        prefs = MeloraPreferences(this)

        setContent {
            MeloraTheme {
                MeloraApp(audioEngine = audioEngine, prefs = prefs)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        audioEngine.release()
    }
}

@Composable
private fun MeloraApp(
    audioEngine: FolkAudioEngine,
    prefs: MeloraPreferences
) {
    var activeTab by remember { mutableStateOf(MeloraTab.HOME) }
    var currentTrack by remember { mutableStateOf<FolkTrack?>(null) }
    var queue by remember { mutableStateOf(FolkRepository.tracks) }
    var shuffleEnabled by remember { mutableStateOf(false) }
    var repeatEnabled by remember { mutableStateOf(false) }
    var showNowPlaying by remember { mutableStateOf(false) }

    var selectedTradition by remember { mutableStateOf<FolkTradition?>(null) }
    var selectedInstrument by remember { mutableStateOf<FolkInstrument?>(null) }
    var showTamilNaduSection by remember { mutableStateOf(false) }
    var showTamilNaduInstruments by remember { mutableStateOf(false) }
    var showPunjabSection by remember { mutableStateOf(false) }

    var favoriteTrackIds by remember { mutableStateOf(prefs.loadFavoriteTracks()) }
    var bookmarkedTraditions by remember { mutableStateOf(prefs.loadBookmarkedTraditions()) }
    var playlists by remember { mutableStateOf(prefs.loadPlaylists()) }
    var bestQuizScore by remember { mutableStateOf(prefs.loadBestQuizScore()) }

    val isPlaying by audioEngine.isPlaying.collectAsState()
    val positionSec by audioEngine.currentPositionSec.collectAsState()
    val previewingInstrumentId by audioEngine.previewingInstrumentId.collectAsState()

    fun playNext() {
        val current = currentTrack ?: return
        val idx = queue.indexOfFirst { it.id == current.id }
        val nextTrack = when {
            repeatEnabled -> current
            shuffleEnabled && queue.size > 1 -> queue.filter { it.id != current.id }.random()
            idx >= 0 -> queue[(idx + 1) % queue.size]
            else -> queue.firstOrNull()
        } ?: return
        currentTrack = nextTrack
        audioEngine.playTrack(nextTrack, 0) { playNext() }
    }

    fun playPrev() {
        val current = currentTrack ?: return
        val idx = queue.indexOfFirst { it.id == current.id }
        val prevTrack = if (idx >= 0) queue[(idx - 1 + queue.size) % queue.size] else queue.firstOrNull()
        prevTrack ?: return
        currentTrack = prevTrack
        audioEngine.playTrack(prevTrack, 0) { playNext() }
    }

    fun playTrack(track: FolkTrack) {
        if (currentTrack?.id == track.id) {
            if (isPlaying) audioEngine.pause() else audioEngine.resume { playNext() }
        } else {
            currentTrack = track
            audioEngine.playTrack(track, 0) { playNext() }
        }
    }

    fun toggleFavorite(id: String) {
        val updated = favoriteTrackIds.toMutableSet().apply {
            if (!add(id)) remove(id)
        }
        favoriteTrackIds = updated
        prefs.saveFavoriteTracks(updated)
    }

    fun toggleBookmarkTradition(id: String) {
        val updated = bookmarkedTraditions.toMutableSet().apply {
            if (!add(id)) remove(id)
        }
        bookmarkedTraditions = updated
        prefs.saveBookmarkedTraditions(updated)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas)
            .statusBarsPadding(),
        containerColor = CreamCanvas,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CreamCanvas)
                    .navigationBarsPadding()
            ) {
                currentTrack?.let { track ->
                    MiniPlayerBar(
                        track = track,
                        isPlaying = isPlaying,
                        positionSec = positionSec,
                        onTogglePlay = {
                            if (isPlaying) audioEngine.pause() else audioEngine.resume { playNext() }
                        },
                        onSkipNext = { playNext() },
                        onExpand = { showNowPlaying = true }
                    )
                }
                MeloraBottomBar(
                    activeTab = activeTab,
                    onSelectTab = {
                        showTamilNaduSection = false
                        showTamilNaduInstruments = false
                        showPunjabSection = false
                        activeTab = it
                    }
                )
            }
        }
    ) { innerPadding ->
        val bottomPad = PaddingValues(bottom = innerPadding.calculateBottomPadding())
        if (showTamilNaduInstruments) {
            TamilNaduInstrumentsScreen(
                previewingInstrumentId = previewingInstrumentId,
                onPreviewInstrument = { tni ->
                    audioEngine.previewInstrument(
                        FolkInstrument(
                            id = tni.id,
                            name = tni.name,
                            originState = tni.originRegion,
                            region = RegionFilter.SOUTH,
                            family = if (tni.demoVoiceType == "nadaswaram") InstrumentFamily.WIND else InstrumentFamily.PERCUSSION,
                            material = tni.materials,
                            description = tni.description,
                            playingStyle = tni.playingTechnique,
                            culturalRole = tni.culturalRole,
                            demoScale = tni.demoScale,
                            demoBpm = tni.demoBpm,
                            voiceType = tni.demoVoiceType,
                            accentColor = tni.accentColor
                        )
                    )
                },
                onBack = { showTamilNaduInstruments = false },
                contentBottomPadding = bottomPad
            )
        } else if (showTamilNaduSection) {
            TamilNaduScreen(
                currentTrackId = currentTrack?.id,
                isPlaying = isPlaying,
                favoriteTrackIds = favoriteTrackIds,
                onPlayTrack = { track ->
                    queue = FolkRepository.tamilNaduTracks()
                    playTrack(track)
                    showNowPlaying = true
                },
                onToggleFavorite = ::toggleFavorite,
                onOpenTamilNaduInstruments = { showTamilNaduInstruments = true },
                onBack = { showTamilNaduSection = false },
                contentBottomPadding = bottomPad
            )
        } else if (showPunjabSection) {
            PunjabScreen(
                currentTrackId = currentTrack?.id,
                isPlaying = isPlaying,
                favoriteTrackIds = favoriteTrackIds,
                onPlayTrack = { track ->
                    queue = FolkRepository.punjabTracks()
                    playTrack(track)
                    showNowPlaying = true
                },
                onToggleFavorite = ::toggleFavorite,
                onBack = { showPunjabSection = false },
                contentBottomPadding = bottomPad
            )
        } else {
        AnimatedContent(
            targetState = activeTab,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "tabSwitch"
        ) { tab ->
            when (tab) {
                MeloraTab.HOME -> HomeScreen(
                    currentTrackId = currentTrack?.id,
                    isPlaying = isPlaying,
                    favoriteTrackIds = favoriteTrackIds,
                    previewingInstrumentId = previewingInstrumentId,
                    bestQuizScore = bestQuizScore,
                    onPlayTrack = { track ->
                        queue = FolkRepository.tracks
                        playTrack(track)
                    },
                    onToggleFavorite = ::toggleFavorite,
                    onSelectTradition = { selectedTradition = it },
                    onSelectInstrument = { selectedInstrument = it },
                    onPreviewInstrument = { inst -> audioEngine.previewInstrument(inst) },
                    onOpenExplore = { activeTab = MeloraTab.EXPLORE },
                    onOpenQuiz = { activeTab = MeloraTab.QUIZ },
                    onOpenTamilNadu = { showTamilNaduSection = true },
                    onOpenPunjab = { showPunjabSection = true },
                    contentBottomPadding = bottomPad
                )

                MeloraTab.EXPLORE -> ExploreScreen(
                    bookmarkedTraditions = bookmarkedTraditions,
                    currentTrackId = currentTrack?.id,
                    isPlaying = isPlaying,
                    favoriteTrackIds = favoriteTrackIds,
                    previewingInstrumentId = previewingInstrumentId,
                    onToggleBookmarkTradition = ::toggleBookmarkTradition,
                    onSelectTradition = { selectedTradition = it },
                    onPlayTrack = { track ->
                        queue = FolkRepository.tracks
                        playTrack(track)
                    },
                    onToggleFavorite = ::toggleFavorite,
                    onSelectInstrument = { selectedInstrument = it },
                    onPreviewInstrument = { inst -> audioEngine.previewInstrument(inst) },
                    contentBottomPadding = bottomPad
                )

                MeloraTab.INSTRUMENTS -> InstrumentsScreen(
                    previewingInstrumentId = previewingInstrumentId,
                    onPreviewInstrument = { inst -> audioEngine.previewInstrument(inst) },
                    onSelectInstrument = { selectedInstrument = it },
                    onOpenTamilNaduInstruments = { showTamilNaduInstruments = true },
                    contentBottomPadding = bottomPad
                )

                MeloraTab.QUIZ -> QuizScreen(
                    bestScore = bestQuizScore,
                    onQuizCompleted = { score ->
                        prefs.saveBestQuizScore(score)
                        bestQuizScore = prefs.loadBestQuizScore()
                    },
                    contentBottomPadding = bottomPad
                )
            }
        }
        }
    }

    if (showNowPlaying && currentTrack != null) {
        NowPlayingSheet(
            track = currentTrack!!,
            isPlaying = isPlaying,
            positionSec = positionSec,
            isFavorite = favoriteTrackIds.contains(currentTrack!!.id),
            shuffleEnabled = shuffleEnabled,
            repeatEnabled = repeatEnabled,
            playlists = playlists,
            onDismiss = { showNowPlaying = false },
            onTogglePlay = {
                if (isPlaying) audioEngine.pause() else audioEngine.resume { playNext() }
            },
            onSeek = { sec -> audioEngine.seekTo(sec) },
            onPrev = { playPrev() },
            onNext = { playNext() },
            onToggleFavorite = { toggleFavorite(currentTrack!!.id) },
            onToggleShuffle = { shuffleEnabled = !shuffleEnabled },
            onToggleRepeat = { repeatEnabled = !repeatEnabled },
            onAddToPlaylist = { playlistId, trackId ->
                playlists = playlists.map { pl ->
                    if (pl.id == playlistId && !pl.trackIds.contains(trackId)) {
                        pl.copy(trackIds = pl.trackIds + trackId)
                    } else pl
                }
                prefs.savePlaylists(playlists)
            }
        )
    }

    selectedTradition?.let { tradition ->
        TraditionDetailDialog(
            tradition = tradition,
            isBookmarked = bookmarkedTraditions.contains(tradition.id),
            onToggleBookmark = { toggleBookmarkTradition(tradition.id) },
            onPlayTrack = { track ->
                queue = FolkRepository.tracks
                playTrack(track)
                showNowPlaying = true
            },
            onDismiss = { selectedTradition = null }
        )
    }

    selectedInstrument?.let { instrument ->
        InstrumentDetailDialog(
            instrument = instrument,
            isPreviewing = previewingInstrumentId == instrument.id,
            onPreview = { audioEngine.previewInstrument(instrument) },
            onDismiss = { selectedInstrument = null }
        )
    }
}

@Composable
private fun MeloraBottomBar(
    activeTab: MeloraTab,
    onSelectTab: (MeloraTab) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, SandBorder),
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MeloraTab.entries.forEach { tab ->
                val selected = tab == activeTab
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .background(if (selected) RoyalPurple else WarmAlabaster)
                        .clickable { onSelectTab(tab) }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tab.label,
                        tint = if (selected) ChampagneGold else InkSecondary,
                        modifier = Modifier.size(21.dp)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            letterSpacing = 0.2.sp
                        ),
                        color = if (selected) ChampagneGold else InkSecondary,
                        maxLines = 1
                    )
                    if (selected) {
                        Spacer(Modifier.height(2.dp))
                        Box(
                            modifier = Modifier
                                .size(width = 14.dp, height = 2.dp)
                                .clip(RoundedCornerShape(1.dp))
                                .background(AntiqueGold)
                        )
                    }
                }
            }
        }
    }
}
