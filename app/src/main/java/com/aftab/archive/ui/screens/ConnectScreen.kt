package com.aftab.archive.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.ChatMessage
import com.aftab.archive.data.UserSession
import com.aftab.archive.ui.theme.CosmicColors

@Composable
fun ConnectScreen(
    userSession: UserSession?,
    isCreateAccountMode: Boolean,
    authLoading: Boolean,
    authMessage: String?,
    authIsError: Boolean,
    chatMessages: List<ChatMessage>,
    chatLoading: Boolean,
    chatSending: Boolean,
    onAuthModeChange: (Boolean) -> Unit,
    onSubmitAuth: (name: String, email: String, password: String) -> Unit,
    onSignOut: () -> Unit,
    onRefreshChat: () -> Unit,
    onSendMessage: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "05 / DIRECT PRIVATE MESSAGING",
            style = MaterialTheme.typography.labelSmall,
            color = CosmicColors.Gold
        )
        Text(
            text = "Chat with AK",
            style = MaterialTheme.typography.headlineMedium,
            color = CosmicColors.Ink
        )

        Spacer(modifier = Modifier.height(6.dp))

        if (userSession == null) {
            // Auth Gate: Sign In / Create Account
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Koi sawaal, disagreement, life perspective ya idea share karna ho — apna private account sign in karo aur seedha chat karo. Jab bhi Aftab reply karenge, yahin live dikh jayega.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CosmicColors.Muted
                )

                var name by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = CosmicColors.Surface.copy(alpha = 0.94f),
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        // Sign In / Create Account Segmented Tabs
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = CosmicColors.Background,
                            border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(4.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(9.dp))
                                        .clickable { onAuthModeChange(false) },
                                    shape = RoundedCornerShape(9.dp),
                                    color = if (!isCreateAccountMode) CosmicColors.Gold else CosmicColors.Background
                                ) {
                                    Text(
                                        text = "Sign In",
                                        fontSize = 13.sp,
                                        fontWeight = if (!isCreateAccountMode) FontWeight.SemiBold else FontWeight.Normal,
                                        color = if (!isCreateAccountMode) CosmicColors.Background else CosmicColors.Muted,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 8.dp)
                                    )
                                }
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(9.dp))
                                        .clickable { onAuthModeChange(true) },
                                    shape = RoundedCornerShape(9.dp),
                                    color = if (isCreateAccountMode) CosmicColors.Gold else CosmicColors.Background
                                ) {
                                    Text(
                                        text = "Create Account",
                                        fontSize = 13.sp,
                                        fontWeight = if (isCreateAccountMode) FontWeight.SemiBold else FontWeight.Normal,
                                        color = if (isCreateAccountMode) CosmicColors.Background else CosmicColors.Muted,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 8.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Name field ONLY on Create Account
                        if (isCreateAccountMode) {
                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                label = { Text("Your Name") },
                                placeholder = { Text("e.g. Aarav / Sara", color = CosmicColors.Muted) },
                                colors = authFieldColors(),
                                shape = RoundedCornerShape(12.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            label = { Text("Email") },
                            placeholder = { Text("you@example.com", color = CosmicColors.Muted) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = authFieldColors(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            label = { Text("Password (min 6 chars)") },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            colors = authFieldColors(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { onSubmitAuth(name, email, password) },
                            enabled = !authLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CosmicColors.Gold,
                                contentColor = CosmicColors.Background
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (authLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = CosmicColors.Background,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    text = if (isCreateAccountMode) "Create Account & Start Chat →" else "Sign In to Private Chat →",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        if (!authMessage.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = authMessage,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (authIsError) CosmicColors.ErrorRed else CosmicColors.SuccessGreen
                            )
                        }
                    }
                }
            }
        } else {
            // Active Live Two-Way Chat Thread
            var messageInput by remember { mutableStateOf("") }
            val listState = rememberLazyListState()

            val displayMessages = remember(chatMessages, userSession.name) {
                if (chatMessages.isNotEmpty()) {
                    chatMessages
                } else {
                    listOf(
                        ChatMessage(
                            id = "welcome-msg",
                            userId = userSession.userId,
                            visitorName = userSession.name,
                            visitorEmail = userSession.email,
                            message = "Swagat hai ${userSession.name}. Apna khayal, sawaal ya message yahan likho — jab main reply karunga toh woh seedha yahin dikh jayega.",
                            sender = "admin",
                            createdAt = ""
                        )
                    )
                }
            }

            LaunchedEffect(displayMessages.size) {
                if (displayMessages.isNotEmpty()) {
                    listState.animateScrollToItem(displayMessages.lastIndex)
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CosmicColors.SurfaceElevated,
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${userSession.name} (${userSession.email})",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.5.sp,
                            color = CosmicColors.Ink
                        )
                        Text(
                            text = if (chatLoading) "Syncing thread…" else "Private live thread · auto-sync 5s",
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold
                        )
                    }
                    Row {
                        IconButton(onClick = onRefreshChat) {
                            Icon(
                                Icons.Outlined.Refresh,
                                contentDescription = "Refresh Thread",
                                tint = CosmicColors.GoldBright
                            )
                        }
                        IconButton(onClick = onSignOut) {
                            Icon(
                                Icons.AutoMirrored.Outlined.Logout,
                                contentDescription = "Sign Out",
                                tint = CosmicColors.Muted
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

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
                    items(displayMessages, key = { it.id }) { m ->
                        val isMe = m.sender == "visitor"
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                        ) {
                            Surface(
                                modifier = Modifier.widthIn(max = 300.dp),
                                shape = RoundedCornerShape(
                                    topStart = 16.dp,
                                    topEnd = 16.dp,
                                    bottomStart = if (isMe) 16.dp else 4.dp,
                                    bottomEnd = if (isMe) 4.dp else 16.dp
                                ),
                                color = if (isMe) CosmicColors.Copper.copy(alpha = 0.28f) else CosmicColors.SurfaceElevated,
                                border = BorderStroke(
                                    1.dp,
                                    if (isMe) CosmicColors.Gold.copy(alpha = 0.45f) else CosmicColors.BorderMuted
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    if (!isMe) {
                                        Text(
                                            text = "AFTAB KHAN",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CosmicColors.Gold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                    }
                                    Text(
                                        text = m.message,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = CosmicColors.Ink
                                    )
                                    val timeDisplay = m.createdAt.takeIf { it.length >= 16 }?.substring(11, 16)
                                    if (!timeDisplay.isNullOrBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = timeDisplay,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CosmicColors.Muted,
                                            fontSize = 9.5.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = messageInput,
                    onValueChange = { messageInput = it },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    placeholder = {
                        Text("Write your message to Aftab…", color = CosmicColors.Muted, fontSize = 13.sp)
                    },
                    colors = authFieldColors(),
                    shape = RoundedCornerShape(14.dp)
                )

                Surface(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(enabled = !chatSending) {
                            if (messageInput.isNotBlank()) {
                                onSendMessage(messageInput)
                                messageInput = ""
                            }
                        },
                    shape = CircleShape,
                    color = CosmicColors.Gold
                ) {
                    if (chatSending) {
                        CircularProgressIndicator(
                            modifier = Modifier.padding(12.dp),
                            color = CosmicColors.Background,
                            strokeWidth = 2.dp
                        )
                    } else {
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
    }
}

@Composable
private fun authFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = CosmicColors.Gold,
    unfocusedBorderColor = CosmicColors.BorderSubtle,
    focusedLabelColor = CosmicColors.Gold,
    unfocusedLabelColor = CosmicColors.Muted,
    focusedTextColor = CosmicColors.Ink,
    unfocusedTextColor = CosmicColors.Ink,
    focusedContainerColor = CosmicColors.Background,
    unfocusedContainerColor = CosmicColors.Background
)
