package com.zennbu.mineai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090A0D)
private val Panel = Color(0xFF14161B)
private val Gold = Color(0xFFE8C46A)
private val Muted = Color(0xFF9297A3)
private val White = Color(0xFFF4F4F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MineAIApp() }
    }
}

private data class ChatMessage(val text: String, val fromUser: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MineAIApp() {
    var input by remember { mutableStateOf("") }
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Ink, surface = Panel, onBackground = White, onSurface = White)) {
        Scaffold(
            containerColor = Ink,
            topBar = {
                TopAppBar(
                    title = { Column {
                        Text("MineAI", color = White, fontWeight = FontWeight.Bold, fontSize = 21.sp)
                        Text("ON-DEVICE INTELLIGENCE", color = Muted, fontSize = 9.sp, letterSpacing = 1.8.sp)
                    } },
                    navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Default.Menu, "Menu", tint = White) } },
                    actions = { IconButton(onClick = { messages = emptyList() }) { Icon(Icons.Default.Add, "New chat", tint = Gold) } },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Ink)
                )
            },
            bottomBar = {
                Surface(color = Ink, tonalElevation = 4.dp) {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = input, onValueChange = { input = it }, modifier = Modifier.weight(1f),
                            placeholder = { Text("Message MineAI...", color = Muted) }, shape = RoundedCornerShape(22.dp),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Color(0xFF30333B), focusedTextColor = White, unfocusedTextColor = White, cursorColor = Gold),
                            maxLines = 4
                        )
                        Spacer(Modifier.width(8.dp))
                        FilledIconButton(onClick = {
                            val value = input.trim()
                            if (value.isNotEmpty()) { messages = messages + ChatMessage(value, true); input = "" }
                        }, colors = IconButtonDefaults.filledIconButtonColors(containerColor = Gold, contentColor = Ink)) {
                            Icon(Icons.AutoMirrored.Filled.Send, "Send")
                        }
                    }
                }
            }
        ) { padding ->
            if (messages.isEmpty()) {
                Column(Modifier.fillMaxSize().padding(padding).padding(26.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Box(Modifier.size(76.dp).background(Panel, RoundedCornerShape(24.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.AutoAwesome, null, tint = Gold, modifier = Modifier.size(36.dp))
                    }
                    Spacer(Modifier.height(22.dp))
                    Text("A smarter space.", color = White, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text("Your private AI assistant, designed to run on your device.", color = Muted, fontSize = 14.sp)
                    Spacer(Modifier.height(24.dp))
                    Text("LOCAL AI ENGINE IS BEING PREPARED", color = Gold, fontSize = 10.sp, letterSpacing = 1.4.sp)
                }
            } else {
                LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp), contentPadding = PaddingValues(vertical = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(messages) { message ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start) {
                            Surface(color = if (message.fromUser) Color(0xFF29251A) else Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.widthIn(max = 310.dp)) {
                                Text(message.text, color = White, modifier = Modifier.padding(14.dp), fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
