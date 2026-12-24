package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.crypto.E2EEEngine
import com.example.data.model.ContactEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyNumberScreen(contact: ContactEntity, onBackClick: () -> Unit, onToggleVerified: () -> Unit) {
    val demoCode = remember(contact.id) { contact.safetyNumber }
    val demoMatrix = remember(contact.id) { E2EEEngine.generateQrMatrix(demoCode) }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Demo identity preview", fontWeight = FontWeight.SemiBold) },
            navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onSurface))
    }) { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(48.dp).clip(CircleShape).background(Color(contact.avatarColor)),
                    contentAlignment = Alignment.Center) {
                    Text(contact.name.take(1), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(contact.name, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text(contact.phone, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Spacer(Modifier.height(12.dp))
            Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.errorContainer,
                modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.onErrorContainer)
                    Spacer(Modifier.width(8.dp))
                    Text("This is decorative demo data, not a real safety number or QR identity check. No identity has been verified.",
                        color = MaterialTheme.colorScheme.onErrorContainer, fontSize = 12.sp, lineHeight = 17.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, shadowElevation = 3.dp,
                modifier = Modifier.padding(8.dp).border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp)).padding(16.dp)) {
                Canvas(Modifier.size(190.dp)) {
                    val cell = size.width / demoMatrix.size
                    for (r in demoMatrix.indices) for (c in demoMatrix[r].indices) if (demoMatrix[r][c]) {
                        drawRect(Color(0xFF111B21), Offset(c * cell, r * cell), Size(cell, cell))
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("Decorative code — do not scan or compare", fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(12.dp))
            Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    demoCode.split(" ").chunked(3).forEach { rowBlocks ->
                        Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                            rowBlocks.forEach { block ->
                                Text(block, fontFamily = FontFamily.Monospace, fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("Authenticated key exchange, verified device identities, and a reviewed end-to-end encryption protocol are not implemented. Contact verification is unavailable in this prototype.",
                fontSize = 12.5.sp, lineHeight = 18.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text("Contact status: " + if (contact.isVerified) "Legacy demo flag (not trusted)" else "Not verified",
                fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
        }
    }
}
