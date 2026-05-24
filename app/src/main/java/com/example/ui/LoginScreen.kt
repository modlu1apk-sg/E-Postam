package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.ui.theme.ThemeConfig
import com.example.ui.theme.StyleSwitcher
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(viewModel: EmailViewModel) {
    val loginInProgress by viewModel.loginInProgress.collectAsState()
    val loginError by viewModel.loginError.collectAsState()
    val activeTheme by viewModel.activeTheme.collectAsState()

    val appColors = ThemeConfig.getColorsFor(activeTheme)

    var showGoogleBottomSheet by remember { mutableStateOf(false) }
    var selectedProvider by remember { mutableStateOf<String?>(null) } // "Outlook", "Yahoo", "Yandex", "iCloud", "Custom"

    // Form inputs
    var emailInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var nameInput by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = appColors.bgGradient
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Glowing Background Orbs
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .size(180.dp)
                .background(appColors.orb1, CircleShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(220.dp)
                .background(appColors.orb2, CircleShape)
        )

        // Style selector at top
        StyleSwitcher(
            activeTheme = activeTheme,
            onThemeChange = { viewModel.setThemeStyle(it) },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 72.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // App Brand Logo/Header - Glass circle base with central brand icon
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(appColors.cardBg)
                    .border(1.dp, appColors.border, RoundedCornerShape(24.dp))
                    .testTag("app_logo"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Posta Logosu",
                    tint = appColors.brandLogoTint,
                    modifier = Modifier.size(42.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "E Postam",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-1).sp
                ),
                color = appColors.textPrimary
            )

            Text(
                text = "E-postalarınızı tek bir çatı altında güvenle yönetin",
                style = MaterialTheme.typography.bodyMedium,
                color = appColors.textSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Google Login Button (Frosted glass card backdrop layout)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(appColors.cardBg)
                    .border(1.dp, appColors.border, RoundedCornerShape(20.dp))
                    .clickable(enabled = !loginInProgress) {
                        showGoogleBottomSheet = true
                    }
                    .testTag("google_login_button"),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(Color.White, CircleShape)
                            .border(0.5.dp, Color(0x1F000000), CircleShape)
                            .padding(2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "G",
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = Color(0xFF4285F4) // Google Blue
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Google ile Giriş Yap",
                        fontWeight = FontWeight.Bold,
                        color = appColors.textPrimary,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(appColors.textSecondary.copy(alpha = 0.2f))
                )
                Text(
                    text = "veya diğer sağlayıcılar",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = appColors.textSecondary
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp)
                        .background(appColors.textSecondary.copy(alpha = 0.2f))
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Other Provider selection grid/list
            if (selectedProvider == null) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val providers = listOf(
                        ProviderInfo("Outlook / Hotmail", "Outlook", Color(0xFF1D4ED8)),
                        ProviderInfo("Yandex Mail", "Yandex", Color(0xFFDC2626)),
                        ProviderInfo("Yahoo Mail", "Yahoo", Color(0xFF5B21B6)),
                        ProviderInfo("iCloud Mail", "iCloud", Color(0xFF0369A1)),
                        ProviderInfo("Diğer E-posta Hesabı", "Custom", Color(0xFF475569))
                    )

                    providers.forEach { provider ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(appColors.cardBg)
                                .border(1.dp, appColors.border, RoundedCornerShape(16.dp))
                                .clickable {
                                    selectedProvider = provider.id
                                    emailInput = ""
                                    passwordInput = ""
                                    nameInput = ""
                                    viewModel.logout() // Reset state
                                }
                                .testTag("provider_${provider.id}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(provider.color.copy(alpha = 0.12f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MailOutline,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = provider.color
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = provider.name,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = appColors.textPrimary
                                )
                            }
                        }
                    }
                }
            } else {
                // Expanded Login Form for Selected Provider
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(appColors.cardBg) // Dynamic backdrop
                        .border(1.dp, appColors.border, RoundedCornerShape(24.dp))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${selectedProvider!!.uppercase()} KURULUMU",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                ),
                                color = appColors.primary
                            )

                            TextButton(onClick = { selectedProvider = null }) {
                                Text(
                                    text = "Geri Dön",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = appColors.primary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Ad Soyad Input
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Ad Soyad") },
                            placeholder = { Text("Örn: Serhat Güner") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = appColors.textSecondary) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("name_field"),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x33FFFFFF),
                                unfocusedContainerColor = Color(0x1FFFFFFF),
                                focusedBorderColor = appColors.primary,
                                unfocusedBorderColor = appColors.textSecondary.copy(alpha = 0.3f),
                                focusedTextColor = appColors.textPrimary,
                                unfocusedTextColor = appColors.textPrimary,
                                focusedLabelColor = appColors.primary,
                                unfocusedLabelColor = appColors.textSecondary
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Email Input
                        OutlinedTextField(
                            value = emailInput,
                            onValueChange = { emailInput = it },
                            label = { Text("E-posta Adresi") },
                            placeholder = { Text("orn@domain.com") },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = appColors.textSecondary) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("email_field"),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x33FFFFFF),
                                unfocusedContainerColor = Color(0x1FFFFFFF),
                                focusedBorderColor = appColors.primary,
                                unfocusedBorderColor = appColors.textSecondary.copy(alpha = 0.3f),
                                focusedTextColor = appColors.textPrimary,
                                unfocusedTextColor = appColors.textPrimary,
                                focusedLabelColor = appColors.primary,
                                unfocusedLabelColor = appColors.textSecondary
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Password Input
                        OutlinedTextField(
                            value = passwordInput,
                            onValueChange = { passwordInput = it },
                            label = { Text("Şifre") },
                            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = appColors.textSecondary) },
                            trailingIcon = {
                                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = null,
                                        tint = appColors.textSecondary
                                    )
                                }
                            },
                            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("password_field"),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color(0x33FFFFFF),
                                unfocusedContainerColor = Color(0x1FFFFFFF),
                                focusedBorderColor = appColors.primary,
                                unfocusedBorderColor = appColors.textSecondary.copy(alpha = 0.3f),
                                focusedTextColor = appColors.textPrimary,
                                unfocusedTextColor = appColors.textPrimary,
                                focusedLabelColor = appColors.primary,
                                unfocusedLabelColor = appColors.textSecondary
                            )
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        // Feedback Messages
                        AnimatedVisibility(visible = loginError != null) {
                            Text(
                                text = loginError ?: "",
                                color = Color(0xFFDC2626),
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }

                        // Submit login button
                        Button(
                            onClick = {
                                val prov = selectedProvider!!
                                val mail = emailInput.trim()
                                val dispName = nameInput.trim().ifEmpty { mail.substringBefore("@") }
                                viewModel.performLogin(
                                    email = mail,
                                    provider = prov,
                                    displayName = dispName
                                )
                            },
                            enabled = !loginInProgress && emailInput.isNotBlank() && passwordInput.isNotBlank(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("submit_provider_login"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = appColors.primary,
                                contentColor = Color.White
                            )
                        ) {
                            if (loginInProgress) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text(
                                    text = "Başarıyla Giriş Yap",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Short Contact Info Box at bottom of login to guide users
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(appColors.cardBg)
                    .border(1.dp, appColors.border, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Geliştirici & İletişim Bilgileri",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = appColors.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Serhat Güner (SG) • modlu-1apk.xo.je",
                        style = MaterialTheme.typography.bodySmall,
                        color = appColors.textSecondary
                    )
                }
            }
        }

        // Fullscreen loader overlay on active processing
        if (loginInProgress && selectedProvider == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(if (appColors.isDark) Color(0xFF1E293B) else Color.White)
                        .border(1.dp, appColors.border, RoundedCornerShape(24.dp))
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(color = appColors.primary)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Güvenli Giriş Sağlanıyor...",
                            fontWeight = FontWeight.Bold,
                            color = appColors.textPrimary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }

    // Google Bottom Sheet Accounts dialog (Instant entry visualizer)
    if (showGoogleBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showGoogleBottomSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Google ile bir hesap seçin",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                Text(
                    text = "E Postam ile devam etmek için",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.padding(bottom = 20.dp)
                )

                // List of Mock Accounts
                val mockAccounts = listOf(
                    MockGoogleAccount("modlu.1apk@gmail.com", "Serhat Güner"),
                    MockGoogleAccount("cezali.1genc@gmail.cim", "Serhat Güner (SG)")
                )

                mockAccounts.forEach { account ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                showGoogleBottomSheet = false
                                viewModel.performLogin(
                                    email = account.email,
                                    provider = "Google",
                                    displayName = account.name
                                )
                            }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // User Avatar Initial letter
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = account.name.take(1),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = account.name,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = account.email,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(onClick = { showGoogleBottomSheet = false }) {
                    Text("İptal", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

data class ProviderInfo(val name: String, val id: String, val color: Color)
data class MockGoogleAccount(val email: String, val name: String)
