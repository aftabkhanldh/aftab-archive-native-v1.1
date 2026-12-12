package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Contrast
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aftab.archive.data.Essay
import com.aftab.archive.data.ReaderTheme
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ReadingRoomDialog(
    essay: Essay,
    readerTheme: ReaderTheme,
    fontSizeSp: Float,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onToggleTheme: () -> Unit,
    onFontSmaller: () -> Unit,
    onFontLarger: () -> Unit,
    onDismiss: () -> Unit
) {
    val isParchment = readerTheme == ReaderTheme.ANCIENT_PARCHMENT
    val roomBg = if (isParchment) Color(0xFF1A120B) else CosmicColors.Background
    val pageBg = if (isParchment) CosmicColors.ParchmentBg else CosmicColors.DarkInkBg
    val pageInk = if (isParchment) CosmicColors.ParchmentInk else CosmicColors.DarkInkText
    val pageMuted = if (isParchment) CosmicColors.ParchmentMuted else CosmicColors.Muted
    val pageAccent = if (isParchment) CosmicColors.Copper else CosmicColors.Gold
    val pageBorder = if (isParchment) Color(0xFFD5BE96) else CosmicColors.BorderSubtle

    val pages = remember(essay.id, essay.body, fontSizeSp) {
        paginateEssay(essay.body, fontSizeSp)
    }

    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(roomBg)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // Top Reading Room Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Outlined.Close, contentDescription = "Close", tint = CosmicColors.Ink)
                }

                Text(
                    text = essay.title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = CosmicColors.Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onToggleBookmark, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Outlined.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) CosmicColors.GoldBright else CosmicColors.Ink,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    ReaderToolChip(label = "A−", onClick = onFontSmaller)
                    ReaderToolChip(label = "A+", onClick = onFontLarger)

                    IconButton(onClick = onToggleTheme, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Contrast,
                            contentDescription = "Toggle Ancient Parchment / Dark Ink",
                            tint = CosmicColors.Gold,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Theme Indicator Strip
            Text(
                text = if (isParchment) "ANCIENT PARCHMENT · SWIPE PAGES" else "DARK INK · SWIPE PAGES",
                style = MaterialTheme.typography.labelSmall,
                color = CosmicColors.Gold.copy(alpha = 0.8f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Book Stage with Swipeable HorizontalPager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
                pageSpacing = 12.dp
            ) { pageIndex ->
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(18.dp),
                    color = pageBg,
                    border = BorderStroke(1.dp, pageBorder),
                    shadowElevation = 10.dp
                ) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        // Subtle Book Spine Gradient on Left Edge
                        Box(
                            modifier = Modifier
                                .width(10.dp)
                                .fillMaxHeight()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = if (isParchment) 0.14f else 0.45f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState())
                                .padding(start = 14.dp, end = 20.dp, top = 22.dp, bottom = 22.dp)
                        ) {
                            if (pageIndex == 0) {
                                Text(
                                    text = "${essay.category.uppercase()} · ${essay.status.uppercase()}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = pageAccent
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = essay.title,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = (fontSizeSp + 4f).sp,
                                    lineHeight = (fontSizeSp + 10f).sp,
                                    color = pageInk
                                )
                                if (essay.description.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = essay.description,
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic,
                                        fontSize = (fontSizeSp - 1.5f).sp,
                                        lineHeight = (fontSizeSp + 4f).sp,
                                        color = pageMuted
                                    )
                                }
                                Spacer(modifier = Modifier.height(14.dp))
                                HorizontalDivider(color = pageAccent.copy(alpha = 0.35f))
                                Spacer(modifier = Modifier.height(14.dp))
                            }

                            val paragraphs = pages[pageIndex]
                            paragraphs.forEachIndexed { idx, para ->
                                Text(
                                    text = para,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = fontSizeSp.sp,
                                    lineHeight = (fontSizeSp * 1.52f).sp,
                                    color = pageInk
                                )
                                if (idx < paragraphs.lastIndex) {
                                    Spacer(modifier = Modifier.height(14.dp))
                                }
                            }

                            if (pageIndex == pages.lastIndex) {
                                Spacer(modifier = Modifier.height(20.dp))
                                HorizontalDivider(color = pageAccent.copy(alpha = 0.35f))
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "— Aftab Khan (${essay.date})",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.5.sp,
                                    color = pageAccent
                                )
                                if (essay.credit.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = essay.credit,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = pageMuted,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Footer: Page Progress & Prev/Next
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .clickable(enabled = pagerState.currentPage > 0) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                        },
                    shape = CircleShape,
                    color = CosmicColors.Surface,
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Outlined.ChevronLeft,
                            contentDescription = "Previous Page",
                            tint = if (pagerState.currentPage > 0) CosmicColors.Gold else CosmicColors.Muted
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Page ${pagerState.currentPage + 1} / ${pages.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.Ink
                        )
                        Text(
                            text = "${fontSizeSp.toInt()}sp",
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Muted
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { (pagerState.currentPage + 1).toFloat() / pages.size.coerceAtLeast(1) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(50)),
                        color = CosmicColors.Gold,
                        trackColor = CosmicColors.SurfaceElevated
                    )
                }

                Surface(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .clickable(enabled = pagerState.currentPage < pages.lastIndex) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        },
                    shape = CircleShape,
                    color = CosmicColors.Surface,
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Outlined.ChevronRight,
                            contentDescription = "Next Page",
                            tint = if (pagerState.currentPage < pages.lastIndex) CosmicColors.Gold else CosmicColors.Muted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReaderToolChip(label: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        color = CosmicColors.SurfaceElevated,
        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = CosmicColors.Ink,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
        )
    }
}

private fun paginateEssay(body: String, fontSizeSp: Float): List<List<String>> {
    val paragraphs = body.split(Regex("\\n+"))
        .map { it.trim() }
        .filter { it.isNotBlank() }

    if (paragraphs.isEmpty()) return listOf(listOf(""))

    // Estimate comfortable character capacity per page based on font size
    val maxCharsPerPage = when {
        fontSizeSp >= 22f -> 460
        fontSizeSp >= 19f -> 580
        fontSizeSp >= 16f -> 760
        else -> 920
    }

    val pages = mutableListOf<List<String>>()
    var current = mutableListOf<String>()
    var charCount = 0

    paragraphs.forEachIndexed { idx, p ->
        val effectiveLimit = if (pages.isEmpty()) (maxCharsPerPage * 0.72f).toInt() else maxCharsPerPage
        if (current.isNotEmpty() && charCount + p.length > effectiveLimit) {
            pages.add(current)
            current = mutableListOf()
            charCount = 0
        }
        current.add(p)
        charCount += p.length
        if (idx == paragraphs.lastIndex && current.isNotEmpty()) {
            pages.add(current)
        }
    }

    return pages.ifEmpty { listOf(paragraphs) }
}
