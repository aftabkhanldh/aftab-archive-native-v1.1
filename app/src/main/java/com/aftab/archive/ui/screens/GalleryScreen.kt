package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
import com.aftab.archive.data.GalleryArtifact
import com.aftab.archive.data.StarterData
import com.aftab.archive.ui.components.CosmicArtifactArtwork
import com.aftab.archive.ui.theme.CosmicColors

@Composable
fun GalleryScreen(
    items: List<GalleryArtifact>,
    query: String,
    selectedCategory: String,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onOpenItem: (GalleryArtifact) -> Unit
) {
    val filtered = remember(items, query, selectedCategory) {
        val q = query.trim().lowercase()
        items.filter { item ->
            val catOk = selectedCategory == "All" || item.category.equals(selectedCategory, ignoreCase = true)
            val qOk = q.isBlank() ||
                item.title.lowercase().contains(q) ||
                item.caption.lowercase().contains(q) ||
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
                    Column {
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
                    text = "Deep space singularities, quantum paradoxes, God & existential philosophy, aur human neuroscience ke visual artifacts.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CosmicColors.Muted
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text("Filter artifacts — Black Hole, Sisyphus, Neurons…", color = CosmicColors.Muted, fontSize = 13.sp)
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
                color = CosmicColors.Surface.copy(alpha = 0.94f),
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.15f)
                    ) {
                        CosmicArtifactArtwork(
                            artType = artifact.artType,
                            seedKey = artifact.id,
                            modifier = Modifier.fillMaxSize()
                        )
                        if (!artifact.imageUrl.isNullOrBlank()) {
                            AsyncImage(
                                model = artifact.imageUrl,
                                contentDescription = artifact.title,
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
                            text = artifact.title,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.5.sp,
                            lineHeight = 18.sp,
                            color = CosmicColors.Ink,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GalleryLightboxDialog(
    item: GalleryArtifact,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CosmicColors.Background.copy(alpha = 0.94f))
                .clickable { onDismiss() }
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = false) {},
                shape = RoundedCornerShape(22.dp),
                color = CosmicColors.Surface,
                border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.1f)
                    ) {
                        CosmicArtifactArtwork(
                            artType = item.artType,
                            seedKey = item.id,
                            modifier = Modifier.fillMaxSize()
                        )
                        if (!item.imageUrl.isNullOrBlank()) {
                            AsyncImage(
                                model = item.imageUrl,
                                contentDescription = item.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Surface(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp),
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.Background.copy(alpha = 0.78f),
                            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                        ) {
                            IconButton(onClick = onDismiss) {
                                Icon(Icons.Outlined.Close, contentDescription = "Close", tint = CosmicColors.Ink)
                            }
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
                            text = item.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = CosmicColors.Ink
                        )
                        if (item.caption.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = item.caption,
                                style = MaterialTheme.typography.bodyLarge,
                                color = CosmicColors.Ink.copy(alpha = 0.9f)
                            )
                        }
                        if (item.credit.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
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
    }
}
