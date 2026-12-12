package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.AiMessage
import com.aftab.archive.data.AiMode
import com.aftab.archive.data.AppLanguage
import com.aftab.archive.data.Essay
import com.aftab.archive.data.LocalizedUi
import com.aftab.archive.ui.theme.CosmicColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AftabAiScreen(
    ui: LocalizedUi,
    language: AppLanguage,
    mode: AiMode,
    messages: List<AiMessage>,
    onModeChange: (AiMode) -> Unit,
    onAskQuestion: (String) -> Unit,
    onOpenEssay: (Essay) -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = ui.aiKicker,
            style = MaterialTheme.typography.labelSmall,
            color = CosmicColors.Gold
        )
        Text(
            text = ui.aiHeading,
            style = MaterialTheme.typography.headlineMedium,
            color = CosmicColors.Ink
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Dual Mode Toggle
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
                AiMode.entries.forEach { m ->
                    val active = m == mode
                    val title = if (m == AiMode.KNOWLEDGE) ui.aiModeKnowledgeTitle else ui.aiModeMindTitle
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onModeChange(m) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (active) CosmicColors.Gold else CosmicColors.Surface
                    ) {
                        Text(
                            text = title,
                            fontSize = 12.5.sp,
                            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (active) CosmicColors.Background else CosmicColors.Muted,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (mode == AiMode.KNOWLEDGE) ui.aiModeKnowledgeSub else ui.aiModeMindSub,
            style = MaterialTheme.typography.bodyMedium,
            color = CosmicColors.Muted,
            fontSize = 12.5.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Chat Feed
        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = CosmicColors.Surface.copy(alpha = 0.88f),
            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            modifier = Modifier.widthIn(max = 310.dp),
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (msg.isUser) 16.dp else 4.dp,
                                bottomEnd = if (msg.isUser) 4.dp else 16.dp
                            ),
                            color = if (msg.isUser) CosmicColors.Copper.copy(alpha = 0.28f) else CosmicColors.SurfaceElevated,
                            border = BorderStroke(
                                1.dp,
                                if (msg.isUser) CosmicColors.Gold.copy(alpha = 0.45f) else CosmicColors.BorderMuted
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                if (!msg.isUser) {
                                    val badgeText = when {
                                        msg.isThinking -> ui.aiSynthesizing
                                        mode == AiMode.AFTAB_MIND -> ui.aiLayerMindBadge
                                        else -> ui.aiLayerKnowledgeBadge
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = if (mode == AiMode.AFTAB_MIND) {
                                            CosmicColors.Gold.copy(alpha = 0.14f)
                                        } else {
                                            CosmicColors.CosmicBlue.copy(alpha = 0.12f)
                                        },
                                        border = BorderStroke(
                                            0.8.dp,
                                            if (mode == AiMode.AFTAB_MIND) {
                                                CosmicColors.Gold.copy(alpha = 0.4f)
                                            } else {
                                                CosmicColors.CosmicBlue.copy(alpha = 0.35f)
                                            }
                                        )
                                    ) {
                                        Text(
                                            text = badgeText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (mode == AiMode.AFTAB_MIND) CosmicColors.GoldBright else CosmicColors.CosmicBlue,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                }

                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = CosmicColors.Ink,
                                    lineHeight = 20.sp
                                )

                                if (msg.citedEssays.isNotEmpty() && !msg.isThinking) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = ui.aiCitedEssaysLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CosmicColors.Muted
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        msg.citedEssays.forEach { essay ->
                                            Surface(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .clickable { onOpenEssay(essay) },
                                                shape = RoundedCornerShape(10.dp),
                                                color = CosmicColors.Background,
                                                border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.MenuBook,
                                                        contentDescription = null,
                                                        tint = CosmicColors.Gold,
                                                        modifier = Modifier.size(13.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(5.dp))
                                                    Text(
                                                        text = essay.title(language),
                                                        fontSize = 11.5.sp,
                                                        color = CosmicColors.GoldBright,
                                                        maxLines = 1
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Suggestion Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ui.aiSuggestions.forEach { suggestion ->
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onAskQuestion(suggestion) },
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Text(
                        text = suggestion,
                        fontSize = 12.sp,
                        color = CosmicColors.Ink,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Input Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                singleLine = true,
                placeholder = {
                    Text(ui.aiInputHint, color = CosmicColors.Muted, fontSize = 13.sp)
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

            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .clickable {
                        if (inputText.isNotBlank()) {
                            onAskQuestion(inputText)
                            inputText = ""
                        }
                    },
                shape = CircleShape,
                color = CosmicColors.Gold
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.Send,
                    contentDescription = "Send",
                    tint = CosmicColors.Background,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}
