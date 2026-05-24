package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Launch
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.ui.theme.ThemeConfig
import com.example.ui.theme.AppThemeColors
import com.example.ui.theme.StyleSwitcher
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(viewModel: EmailViewModel) {
    val context = LocalContext.current
    val activeTheme by viewModel.activeTheme.collectAsState()
    val appColors = ThemeConfig.getColorsFor(activeTheme)

    val contactName = "Serhat Güner (SG)"
    val contactPhone = "05428909804"
    val contactEmail = "cezali.1genc@gmail.cim"
    val contactUrl = "https://modlu-1apk.xo.je"

    fun copyToClipboard(text: String, label: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "$label kopyalandı!", Toast.LENGTH_SHORT).show()
    }

    fun makeCall() {
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$contactPhone"))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Arama arayüzü açılamadı: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
        }
    }

    fun sendEmail() {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$contactEmail")
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            // Fallback: Send plain action if mailto fails on bare emulator
            try {
                val fallbackIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "plain/text"
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(contactEmail))
                }
                context.startActivity(fallbackIntent)
            } catch (ex: Exception) {
                Toast.makeText(context, "E-posta uygulaması bulunamadı.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun openWebsite() {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(contactUrl))
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Tarayıcı açılamadı: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        containerColor = Color.Transparent, // Let parent brush gradients shine through!
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "E Postam Profili", 
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.5).sp
                        ),
                        color = appColors.textPrimary
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = appColors.cardBg
                ),
                modifier = androidx.compose.ui.Modifier.border(
                    width = 0.5.dp,
                    color = appColors.border,
                    shape = RoundedCornerShape(0.dp)
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Transparent)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Success Hero Section (Dynamic theme gradients)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                appColors.primary.copy(alpha = 0.35f),
                                appColors.primary.copy(alpha = 0.1f)
                            )
                        )
                    )
                    .border(1.dp, appColors.border, RoundedCornerShape(32.dp))
                    .padding(24.dp)
                    .testTag("success_hero_container")
            ) {
                // Background ambient blur orb effect
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .background(Color.White.copy(alpha = 0.08f), CircleShape)
                        .align(Alignment.TopEnd)
                )

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // White avatar with blue SG text
                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .clip(CircleShape)
                            .background(appColors.cardBg)
                            .border(3.dp, appColors.border, CircleShape)
                            .testTag("avatar_sg"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "SG",
                            fontWeight = FontWeight.Bold,
                            fontSize = 30.sp,
                            color = appColors.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = contactName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.5).sp
                        ),
                        color = appColors.textPrimary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Green Success Status Chip (Giriş Başarılı)
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(100.dp))
                            .background(Color(0x3310B981)) // 20% emerald green
                            .border(1.dp, Color(0xFF34D399), RoundedCornerShape(100.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(Color(0xFF10B981), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Giriş Başarılı",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (appColors.isDark) Color(0xFF34D399) else Color(0xFF065F46)
                        )
                    }
                }
            }

            // Interactive Dynamic Style Selector directly in Profile Screen too!
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(appColors.cardBg)
                    .border(1.dp, appColors.border, RoundedCornerShape(20.dp))
                    .padding(12.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "VİSUAL TEMA STİLİ",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        ),
                        color = appColors.textSecondary,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    StyleSwitcher(
                        activeTheme = activeTheme,
                        onThemeChange = { themeName -> viewModel.setThemeStyle(themeName) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Linked Services Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Google service card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(appColors.cardBg)
                        .border(1.dp, appColors.border, RoundedCornerShape(20.dp))
                        .clickable {
                            Toast.makeText(context, "Google e-posta senkronize durumda", Toast.LENGTH_SHORT).show()
                        }
                        .padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(Color(0xFFFEE2E2), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "G",
                                fontWeight = FontWeight.Black,
                                color = Color(0xFFDC2626),
                                fontSize = 16.sp
                            )
                        }
                        Column {
                            Text(
                                text = "GOOGLE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.sp
                                ),
                                color = appColors.textSecondary
                            )
                            Text(
                                text = "Bağlı",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = appColors.textPrimary
                            )
                        }
                    }
                }

                // Outlook service card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(appColors.cardBg)
                        .border(1.dp, appColors.border, RoundedCornerShape(20.dp))
                        .clickable {
                            Toast.makeText(context, "Outlook mail senkronize durumda", Toast.LENGTH_SHORT).show()
                        }
                        .padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(Color(0xFFDBEAFE), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "O",
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF1D4ED8),
                                fontSize = 16.sp
                            )
                        }
                        Column {
                            Text(
                                text = "OUTLOOK",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.sp
                                ),
                                color = appColors.textSecondary
                            )
                            Text(
                                text = "Aktif",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = appColors.textPrimary
                            )
                        }
                    }
                }
            }

            // Contact Information Cards (İletişim Bilgileri) - Glassmorphic card list
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(appColors.cardBg)
                    .border(1.dp, appColors.border, RoundedCornerShape(32.dp))
                    .padding(20.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "İLETİŞİM BİLGİLERİ",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        ),
                        color = appColors.primary,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    // Phone row
                    ContactRowItem(
                        icon = Icons.Default.Call,
                        label = "TELEFON",
                        value = contactPhone,
                        appColors = appColors,
                        onActionClick = { makeCall() },
                        onCopyClick = { copyToClipboard(contactPhone, "Telefon numarası") },
                        actionText = "Ara"
                    )

                    Divider(color = appColors.border)

                    // Email row
                    ContactRowItem(
                        icon = Icons.Default.Email,
                        label = "E-POSTA",
                        value = contactEmail,
                        appColors = appColors,
                        onActionClick = { sendEmail() },
                        onCopyClick = { copyToClipboard(contactEmail, "E-posta adresi") },
                        actionText = "Yaz"
                    )

                    Divider(color = appColors.border)

                    // Website row
                    ContactRowItem(
                        icon = Icons.Default.Language,
                        label = "WEBSİTESİ",
                        value = contactUrl,
                        appColors = appColors,
                        onActionClick = { openWebsite() },
                        onCopyClick = { copyToClipboard(contactUrl, "Web sitesi adresi") },
                        actionText = "Git"
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Action Update Button (Profili Güncelle)
                    androidx.compose.material3.Button(
                        onClick = {
                            Toast.makeText(context, "Profil başarılı bir şekilde güncellendi!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("update_profile_button"),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = appColors.primary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "Profili Güncelle",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Footer Version Info
            Text(
                text = "E Postam Versiyon 1.0.0",
                style = MaterialTheme.typography.bodySmall,
                color = appColors.textSecondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
fun ContactRowItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    appColors: AppThemeColors,
    onActionClick: () -> Unit,
    onCopyClick: () -> Unit,
    actionText: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(appColors.cardBg.copy(alpha = 0.35f))
            .border(1.dp, appColors.border, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(appColors.primary.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = appColors.primary,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                ),
                color = appColors.textSecondary
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = appColors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Action Buttons
        IconButton(
            onClick = onCopyClick,
            modifier = Modifier.size(36.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ContentCopy,
                contentDescription = "Kopyala",
                modifier = Modifier.size(16.dp),
                tint = appColors.primary
            )
        }

        Spacer(modifier = Modifier.width(4.dp))

        IconButton(
            onClick = onActionClick,
            modifier = Modifier
                .size(36.dp)
                .background(appColors.primary.copy(alpha = 0.15f), CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Launch,
                contentDescription = actionText,
                modifier = Modifier.size(16.dp),
                tint = appColors.primary
            )
        }
    }
}

