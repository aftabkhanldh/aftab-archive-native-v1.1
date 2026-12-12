package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.Essay
import com.aftab.archive.data.LibrarySubTab
import com.aftab.archive.data.StarterData
import com.aftab.archive.ui.theme.CosmicColors

@Composable
fun LibraryScreen(
    essays: List<Essay>,
    subTab: LibrarySubTab,
    query: String,
    selectedCategory: String,
    selectedStatus: String,
    bookmarkedIds: Set<String>,
    isSyncing: Boolean,
    onSubTabChange: (LibrarySubTab) -> Unit,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onStatusChange: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenEssay: (Essay) -> Unit,
    onRefreshCloud: () -> Unit
) {
    val filteredEssays = remember(essays, query, selectedCategory, selectedStatus) {
        val q = query.trim().lowercase()
        essays.filter { essay ->
            val catOk = selectedCategory == "All" || essay.category.equals(selectedCategory, ignoreCase = true)
            val statOk = selectedStatus == "All" || essay.status.equals(selectedStatus, ignoreCase = true)
            val qOk = q.isBlank() ||
                essay.title.lowercase().contains(q) ||
                essay.description.lowercase().contains(q) ||
                essay.body.lowercase().contains(q) ||
                essay.category.lowercase().contains(q)
            catOk && statOk && qOk
        }
    }

    val savedEssays = remember(essays, bookmarkedIds) {
        essays.filter { bookmarkedIds.contains(it.id) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "01 / DIGITAL ARCHIVE",
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Gold
                    )
                    Text(
                        text = "Knowledge Library",
                        style = MaterialTheme.typography.headlineMedium,
                        color = CosmicColors.Ink
                    )
                }

                IconButton(onClick = onRefreshCloud) {
                    Icon(
                        imageVector = Icons.Outlined.Refresh,
                        contentDescription = "Sync Cloud Essays",
                        tint = if (isSyncing) CosmicColors.GoldBright else CosmicColors.Muted
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Sub-Tabs: Essays | Books | Saved
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CosmicColors.Surface,
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    LibrarySubTab.entries.forEach { tab ->
                        val active = tab == subTab
                        val label = if (tab == LibrarySubTab.SAVED) "Saved (${savedEssays.size})" else tab.label
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onSubTabChange(tab) },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) CosmicColors.Gold else CosmicColors.Surface
                        ) {
                            Text(
                                text = label,
                                fontSize = 13.sp,
                                fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                                color = if (active) CosmicColors.Background else CosmicColors.Muted,
                                modifier = Modifier.padding(vertical = 8.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        when (subTab) {
            LibrarySubTab.ESSAYS -> {
                item {
                    OutlinedTextField(
                        value = query,
                        onValueChange = onQueryChange,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = {
                            Text(
                                "Search — God, Big Bang, Nihilism, Free Will…",
                                color = CosmicColors.Muted,
                                fontSize = 13.5.sp
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Outlined.Search, contentDescription = null, tint = CosmicColors.Gold)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CosmicColors.Gold,
                            unfocusedBorderColor = CosmicColors.BorderSubtle,
                            focusedTextColor = CosmicColors.Ink,
                            unfocusedTextColor = CosmicColors.Ink,
                            focusedContainerColor = CosmicColors.Surface,
                            unfocusedContainerColor = CosmicColors.Surface
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Category filter row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        (listOf("All") + StarterData.categories).forEach { cat ->
                            FilterPill(
                                label = cat,
                                selected = cat == selectedCategory,
                                onClick = { onCategoryChange(cat) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Status filter row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        (listOf("All") + StarterData.statuses).forEach { st ->
                            FilterPill(
                                label = st,
                                selected = st == selectedStatus,
                                onClick = { onStatusChange(st) },
                                accentCopper = true
                            )
                        }
                    }
                }

                if (filteredEssays.isEmpty()) {
                    item {
                        EmptyArchiveState(
                            title = "No matching essays",
                            subtitle = "Try clearing filters or searching another concept."
                        )
                    }
                } else {
                    items(filteredEssays, key = { it.id }) { essay ->
                        EssayCard(
                            essay = essay,
                            isBookmarked = bookmarkedIds.contains(essay.id),
                            onToggleBookmark = { onToggleBookmark(essay.id) },
                            onClick = { onOpenEssay(essay) }
                        )
                    }
                }
            }

            LibrarySubTab.BOOKS -> {
                item {
                    Text(
                        text = "In books, scientists aur philosophers ne meri thinking aur is archive ki buniyad ko shape kiya hai. Har essay mein inka proper intellectual credit diya gaya hai.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CosmicColors.Muted
                    )
                }
                items(StarterData.books, key = { it.title }) { book ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CosmicColors.Surface.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = book.domain.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = book.title,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                color = CosmicColors.Ink
                            )
                            Text(
                                text = "by ${book.author}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CosmicColors.GoldBright
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = book.note,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CosmicColors.Muted
                            )
                        }
                    }
                }
            }

            LibrarySubTab.SAVED -> {
                if (savedEssays.isEmpty()) {
                    item {
                        EmptyArchiveState(
                            title = "No saved bookmarks yet",
                            subtitle = "Tap the bookmark icon on any essay or inside the Reading Room to save it for offline reading."
                        )
                    }
                } else {
                    items(savedEssays, key = { "saved-${it.id}" }) { essay ->
                        EssayCard(
                            essay = essay,
                            isBookmarked = true,
                            onToggleBookmark = { onToggleBookmark(essay.id) },
                            onClick = { onOpenEssay(essay) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    accentCopper: Boolean = false
) {
    val activeBg = if (accentCopper) CosmicColors.Copper else CosmicColors.Gold
    val activeText = if (accentCopper) CosmicColors.Ink else CosmicColors.Background
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable { onClick() },
        shape = RoundedCornerShape(50),
        color = if (selected) activeBg else CosmicColors.SurfaceElevated,
        border = BorderStroke(
            1.dp,
            if (selected) activeBg else CosmicColors.BorderMuted
        )
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) activeText else CosmicColors.Muted,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun EssayCard(
    essay: Essay,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = CosmicColors.Surface.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = essay.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Gold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (essay.isFromCloud) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Outlined.CloudDone,
                            contentDescription = "Synced from Supabase",
                            tint = CosmicColors.CosmicBlue,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Outlined.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) CosmicColors.GoldBright else CosmicColors.Muted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = essay.title,
                style = MaterialTheme.typography.titleLarge,
                color = CosmicColors.Ink
            )

            if (essay.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = essay.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CosmicColors.Muted,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                ) {
                    Text(
                        text = essay.status,
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.GoldBright,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = "${essay.date} · Open Book →",
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Muted
                )
            }
        }
    }
}

@Composable
private fun EmptyArchiveState(title: String, subtitle: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CosmicColors.Surface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, CosmicColors.BorderMuted)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = CosmicColors.Ink)
            Spacer(modifier = Modifier.height(6.dp))
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = CosmicColors.Muted)
        }
    }
}
