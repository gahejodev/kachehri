package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.data.model.MessageEntity
import com.example.ui.theme.KachehriGreenPrimary

@Composable
fun SecurityInspectorDialog(message: MessageEntity, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth().padding(8.dp).testTag("security_inspector_dialog")
        ) {
            Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, contentDescription = null,
                            tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(24.dp))
                        Spacer(Modifier.width(10.dp))
                        Text("Prototype security details", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    }
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = "Close") }
                }
                Spacer(Modifier.height(14.dp))
                Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("NOT VERIFIED END-TO-END ENCRYPTION", fontWeight = FontWeight.Bold,
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.onErrorContainer)
                        Spacer(Modifier.height(5.dp))
                        Text("This prototype derives a shared AES key from the chat identifier. Anyone who knows that identifier can reproduce it. There is no authenticated key exchange, device identity verification, or Double Ratchet. Do not use this chat for private or sensitive information.",
                            fontSize = 12.sp, lineHeight = 17.sp, color = MaterialTheme.colorScheme.onErrorContainer)
                    }
                }
                Spacer(Modifier.height(16.dp))
                InspectorField("Prototype cipher", "AES-256-GCM (authenticated-encryption primitive only)")
                InspectorField("Key derivation", "Deterministic SHA-256 of a public chat identifier — INSECURE")
                InspectorField("Forward secrecy", "Not implemented")
                InspectorField("Identity verification", "Not implemented; demo codes are not cryptographic fingerprints")
                InspectorField("Ciphertext sample", if (message.cipherTextHex.isBlank()) "No ciphertext stored" else message.cipherTextHex.take(64).chunked(2).joinToString(" ") + if (message.cipherTextHex.length > 64) " … (${message.cipherTextHex.length / 2} bytes)" else "")
                InspectorField("Initialization vector", if (message.ivHex.isBlank()) "Not available" else message.ivHex.chunked(2).joinToString(" "))
                Spacer(Modifier.height(16.dp))
                Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = KachehriGreenPrimary),
                    shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                    Text("Close", color = Color.White, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun InspectorField(label: String, value: String) {
    Column(Modifier.padding(vertical = 6.dp)) {
        Text(label, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(3.dp))
        Surface(shape = RoundedCornerShape(6.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            modifier = Modifier.fillMaxWidth()) {
            Text(value, fontFamily = FontFamily.Monospace, fontSize = 12.sp, lineHeight = 16.sp,
                color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(8.dp))
        }
    }
}
