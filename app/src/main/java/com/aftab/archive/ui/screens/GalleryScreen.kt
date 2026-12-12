package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Close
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.aftab.archive.data.ContentMode
import com.aftab.archive.data.GalleryArtifact
import com.aftab.archive.data.StarterData
import com.aftab.archive.ui.components.CosmicArtifactArtwork
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.launch

@Composable
fun GalleryScreen(
    contentMode: ContentMode,
    items: List<GalleryArtifact>,
    query: String,
    selectedCategory: String,
    onModeChange: (ContentMode) -> Unit,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onOpenItem: (GalleryArtifact) -> Unit
) {
    val filtered = remember(items, query, selectedCategory) {
        val q = query.trim().lowercase()
        items.filter { item ->
            val catOk = selectedCategory == "All" || item.category.equals(selectedCategory, ignoreCase = true)
            val qOk = q.isBlank() ||
                item.titleDefault.lowercase().contains(q) ||
                item.titleEn.lowercase().contains(q) ||
                item.titleHi.lowercase().contains(q) ||
                item.descDefault.lowercase().contains(q) ||
                item.factDefault.lowercase().contains(q) ||
                item.factEn.lowercase().contains(q) ||
                item.factHi.lowercase().contains(q) ||
                item.category.lowercase().contains(q)
            catOk && qOk
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item(span = { GridItemSpan(2) }) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "02 / VISUAL ARCHIVE",
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold
                        )
                        Text(
                            text = "Cosmos, Mind & Existence",
                            style = MaterialTheme.typography.headlineMedium,
                            color = CosmicColors.Ink
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.SurfaceElevated,
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                    ) {
                        Text(
                            text = "${filtered.size} Artifacts",
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.GoldBright,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Deep space singularities, quantum paradoxes, evolution, God & existential philosophy, aur human neuroscience ke 100 curated visual artifacts — har ek apne Universal Fact ke saath.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CosmicColors.Muted
                )

                Spacer(modifier = Modifier.height(10.dp))

                // 3-Mode Language Switcher: Default | English | हिन्दी
                ThreeModeSwitcher(
                    activeMode = contentMode,
                    onModeChange = onModeChange
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text("Filter 100 artifacts — Black Hole, Sisyphus, DNA, Neurons…", color = CosmicColors.Muted, fontSize = 13.sp)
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

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    StarterData.galleryCategories.forEach { cat ->
                        FilterPill(
                            label = cat,
                            selected = cat == selectedCategory,
                            onClick = { onCategoryChange(cat) }
                        )
                    }
                }
            }
        }

        items(filtered, key = { it.id }) { artifact ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onOpenItem(artifact) },
                shape = RoundedCornerShape(16.dp),
                color = CosmicColors.Surface,
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.18f)
                    ) {
                        CosmicArtifactArtwork(
                            artType = artifact.artType,
                            seedKey = artifact.id,
                            modifier = Modifier.fillMaxSize()
                        )
                        if (!artifact.imageUrl.isNullOrBlank()) {
                            AsyncImage(
                                model = artifact.imageUrl,
                                contentDescription = artifact.title(contentMode),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }

                    Column(modifier = Modifier.padding(11.dp)) {
                        Text(
                            text = artifact.category.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = artifact.title(contentMode),
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            lineHeight = 17.5.sp,
                            color = CosmicColors.Ink,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        val fact = artifact.fact(contentMode)
                        if (fact.isNotBlank()) {
                            Spacer(modifier = Modifier.height(5.dp))
                            Text(
                                text = "✦ $fact",
                                fontSize = 11.sp,
                                lineHeight = 15.sp,
                                color = CosmicColors.Muted,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GalleryLightboxDialog(
    contentMode: ContentMode,
    allItems: List<GalleryArtifact>,
    initialItem: GalleryArtifact,
    onModeChange: (ContentMode) -> Unit,
    onDismiss: () -> Unit
) {
    val startIndex = remember(initialItem.id, allItems) {
        allItems.indexOfFirst { it.id == initialItem.id }.coerceAtLeast(0)
    }
    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { allItems.size.coerceAtLeast(1) }
    )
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
                .background(CosmicColors.DeepObsidian.copy(alpha = 0.96f))
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = "${pagerState.currentPage + 1} / ${allItems.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = CosmicColors.GoldBright,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                ThreeModeSwitcher(
                    activeMode = contentMode,
                    onModeChange = onModeChange,
                    modifier = Modifier.width(205.dp)
                )

                IconButton(onClick = onDismiss) {
                    Icon(Icons.Outlined.Close, contentDescription = "Close", tint = CosmicColors.Ink)
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                pageSpacing = 12.dp
            ) { index ->
                val item = allItems[index]
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(22.dp),
                    color = CosmicColors.SurfaceSolid,
                    border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1.18f)
                        ) {
                            CosmicArtifactArtwork(
                                artType = item.artType,
                                seedKey = item.id,
                                modifier = Modifier.fillMaxSize()
                            )
                            if (!item.imageUrl.isNullOrBlank()) {
                                AsyncImage(
                                    model = item.imageUrl,
                                    contentDescription = item.title(contentMode),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = item.category.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.title(contentMode),
                                style = MaterialTheme.typography.headlineMedium,
                                color = CosmicColors.Ink
                            )
                            val desc = item.desc(contentMode)
                            if (desc.isNotBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = CosmicColors.Ink.copy(alpha = 0.9f)
                                )
                            }

                            val fact = item.fact(contentMode)
                            if (fact.isNotBlank()) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = CosmicColors.Gold.copy(alpha = 0.12f),
                                    border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.55f))
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Outlined.AutoAwesome,
                                                contentDescription = null,
                                                tint = CosmicColors.GoldBright,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = if (contentMode == ContentMode.HI) "✦ अद्भुत तथ्य · UNIVERSAL FACT" else "✦ UNIVERSAL FACT",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = CosmicColors.GoldBright
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = fact,
                                            fontFamily = FontFamily.Serif,
                                            fontSize = 14.sp,
                                            lineHeight = 21.sp,
                                            color = CosmicColors.IvoryGold
                                        )
                                    }
                                }
                            }

                            if (item.credit.isNotBlank()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = item.credit,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CosmicColors.Muted
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(enabled = pagerState.currentPage > 0) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                        },
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.ChevronLeft,
                            contentDescription = "Prev",
                            tint = if (pagerState.currentPage > 0) CosmicColors.GoldBright else CosmicColors.Muted,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Prev",
                            fontSize = 12.5.sp,
                            color = if (pagerState.currentPage > 0) CosmicColors.Ink else CosmicColors.Muted
                        )
                    }
                }

                Text(
                    text = "Swipe ⇄",
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Muted
                )

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(enabled = pagerState.currentPage < allItems.lastIndex) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        },
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Next",
                            fontSize = 12.5.sp,
                            color = if (pagerState.currentPage < allItems.lastIndex) CosmicColors.Ink else CosmicColors.Muted
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            Icons.Outlined.ChevronRight,
                            contentDescription = "Next",
                            tint = if (pagerState.currentPage < allItems.lastIndex) CosmicColors.GoldBright else CosmicColors.Muted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
