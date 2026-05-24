package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Drafts
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.MarkEmailUnread
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.EmailMessage
import com.example.ui.theme.ThemeConfig
import com.example.ui.theme.StyleSwitcher
import com.example.ui.theme.AppThemeColors
import androidx.compose.material3.FilterChipDefaults
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InboxScreen(viewModel: EmailViewModel) {
    val activeAccount by viewModel.activeAccount.collectAsState()
    val unreadCount by viewModel.unreadCount.collectAsState()
    val emails by viewModel.emails.collectAsState()
    val currentFolder by viewModel.currentFolder.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedEmail by viewModel.selectedEmail.collectAsState()
    val isComposing by viewModel.isComposing.collectAsState()
    val activeTheme by viewModel.activeTheme.collectAsState()

    val appColors = ThemeConfig.getColorsFor(activeTheme)

    var activeTab by remember { mutableStateOf(0) } // 0: E-Postalar, 1: İletişim (Serhat Güner)

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = appColors.bottomBarBg,
                modifier = Modifier.border(0.5.dp, appColors.border, RoundedCornerShape(0.dp))
            ) {
                NavigationBarItem(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    icon = { Icon(Icons.Default.Email, contentDescription = "Postalar") },
                    label = { Text("E-Postalar") },
                    modifier = Modifier.testTag("tab_emails")
                )

                NavigationBarItem(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    icon = { Icon(Icons.Default.People, contentDescription = "İletişim") },
                    label = { Text("İletişim & SG") },
                    modifier = Modifier.testTag("tab_contact")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = appColors.bgGradient
                    )
                )
                .padding(innerPadding)
        ) {
            // Floating Background Orbs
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

            if (activeTab == 1) {
                // Hakkında / İletişim saygısı
                ContactScreen(viewModel = viewModel)
            } else {
                // Email Client Workspace
                MainEmailWorkspace(
                    viewModel = viewModel,
                    activeAccountName = activeAccount?.displayName ?: "(Kullanıcı)",
                    activeAccountEmail = activeAccount?.email ?: "email@domain.com",
                    unreadCount = unreadCount,
                    emails = emails,
                    currentFolder = currentFolder,
                    searchQuery = searchQuery,
                    selectedEmail = selectedEmail,
                    onComposeClick = { viewModel.setComposing(true) }
                )
            }

            // Compose Overlay
            if (isComposing) {
                ComposeMailDialog(
                    viewModel = viewModel,
                    onDismiss = { viewModel.setComposing(false) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainEmailWorkspace(
    viewModel: EmailViewModel,
    activeAccountName: String,
    activeAccountEmail: String,
    unreadCount: Int,
    emails: List<EmailMessage>,
    currentFolder: String,
    searchQuery: String,
    selectedEmail: EmailMessage?,
    onComposeClick: () -> Unit
) {
    val activeTheme by viewModel.activeTheme.collectAsState()
    val appColors = ThemeConfig.getColorsFor(activeTheme)

    Column(modifier = Modifier.fillMaxSize()) {
        // App Header & Profile Card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(appColors.cardBg)
                .border(width = 0.5.dp, color = appColors.border)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(appColors.primary, CircleShape) // Google active indicator dot
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = activeAccountName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = appColors.textPrimary
                    )
                }
                Text(
                    text = activeAccountEmail,
                    style = MaterialTheme.typography.bodySmall,
                    color = appColors.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Logout/SignOut Button
            AssistChip(
                onClick = { viewModel.logout() },
                label = { Text("Çıkış Yap", style = MaterialTheme.typography.labelMedium) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.ExitToApp,
                        contentDescription = "Oturumu Kapat",
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (appColors.isDark) Color(0x33EF4444) else Color(0x1FEF4444),
                    labelColor = if (appColors.isDark) Color(0xFFFCA5A5) else Color(0xFFB91C1C)
                ),
                border = null,
                modifier = Modifier.testTag("logout_button")
            )
        }

        // Inside the message list module
        if (selectedEmail != null) {
            // Email detail reading mode
            EmailDetailView(
                email = selectedEmail,
                appColors = appColors,
                onBack = { viewModel.selectEmail(null) },
                onFavoriteToggle = { viewModel.toggleFavorite(selectedEmail) },
                onDelete = { viewModel.deleteEmail(selectedEmail.id) }
            )
        } else {
            // Folder Navigation selector & search row + list
            Column(modifier = Modifier.fillMaxSize()) {
                // Search Input Field
                TextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    placeholder = { Text("E-postalarında ara...", style = MaterialTheme.typography.bodyMedium, color = appColors.textSecondary) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = appColors.textSecondary) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                Icon(Icons.Default.Close, contentDescription = "Aramayı Temizle", tint = appColors.textSecondary)
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                        .testTag("search_field"),
                    shape = RoundedCornerShape(26.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = appColors.cardBg,
                        unfocusedContainerColor = appColors.cardBg.copy(alpha = 0.5f),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent,
                        focusedTextColor = appColors.textPrimary,
                        unfocusedTextColor = appColors.textPrimary
                    ),
                    singleLine = true
                )

                // Folder Selection Horizontal List (Turkish categories)
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val folders = listOf(
                        FolderItem("INBOX", "Gelen Kutusu", Icons.Default.Inbox, unreadCount),
                        FolderItem("FAVORITES", "Yıldızlılar", Icons.Default.Star, 0),
                        FolderItem("SENT", "Gönderilenler", Icons.Default.Send, 0),
                        FolderItem("DRAFTS", "Taslaklar", Icons.Default.Drafts, 0),
                        FolderItem("TRASH", "Çöp Kutusu", Icons.Default.Delete, 0)
                    )

                    items(folders) { folder ->
                        val isSelected = currentFolder == folder.id
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.selectFolder(folder.id) },
                            label = {
                                Text(
                                    text = if (folder.badge > 0) "${folder.name} (${folder.badge})" else folder.name,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = folder.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = appColors.chipSelectedBg,
                                selectedLabelColor = Color.White,
                                selectedLeadingIconColor = Color.White,
                                containerColor = appColors.cardBg,
                                labelColor = appColors.textPrimary,
                                iconColor = appColors.textSecondary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                selected = isSelected,
                                enabled = true,
                                borderColor = appColors.border,
                                selectedBorderColor = appColors.border
                            ),
                            modifier = Modifier.testTag("folder_filter_${folder.id}")
                        )
                    }
                }

                // Mail list or empty state
                Box(modifier = Modifier.weight(1f)) {
                    if (emails.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = appColors.textSecondary.copy(alpha = 0.3f),
                                modifier = Modifier.size(72.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Burada Hiç E-posta Yok",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium,
                                color = appColors.textPrimary
                            )
                            Text(
                                text = "Bu kutu şu anda tamamen temiz.",
                                style = MaterialTheme.typography.bodySmall,
                                color = appColors.textSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp)
                        ) {
                            items(emails) { email ->
                                MailListItem(
                                    email = email,
                                    appColors = appColors,
                                    onClick = { viewModel.selectEmail(email.id) },
                                    onFavoriteClick = { viewModel.toggleFavorite(email) }
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }

                    // Floating Action Button (FAB) to compose mail
                    FloatingActionButton(
                        onClick = onComposeClick,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(16.dp)
                            .testTag("fab_compose"),
                        containerColor = appColors.primary,
                        contentColor = Color.White
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp)
                        ) {
                            Icon(Icons.Default.Create, contentDescription = "E-posta Yaz")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Yaz", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MailListItem(
    email: EmailMessage,
    appColors: AppThemeColors,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    val unreadFontWeight = if (!email.isRead) FontWeight.Bold else FontWeight.Normal
    val cardBackground = if (!email.isRead) {
        appColors.accentOverlay
    } else {
        appColors.cardBg
    }

    val dateFormatter = SimpleDateFormat("dd MMM, HH:mm", Locale("tr", "TR"))
    val formattedDate = dateFormatter.format(Date(email.timestamp))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, appColors.border, RoundedCornerShape(16.dp))
            .testTag("mail_item_${email.id}"),
        colors = CardDefaults.cardColors(containerColor = cardBackground),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Circular initial badge
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(appColors.primary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = email.sender.first().uppercaseChar().toString(),
                    fontWeight = FontWeight.Bold,
                    color = appColors.primary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Header with sender & date
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = email.sender,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = unreadFontWeight),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = appColors.textPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = formattedDate,
                        style = MaterialTheme.typography.labelSmall,
                        color = appColors.textSecondary
                    )
                }

                // Subject title
                Text(
                    text = email.subject,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = unreadFontWeight),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = appColors.textPrimary
                )

                // Body text snippet
                Text(
                    text = email.body,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = appColors.textSecondary
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Star favorite action button
            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = if (email.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = "Yıldızla",
                    tint = if (email.isFavorite) Color(0xFFFFB300) else appColors.textSecondary.copy(alpha = 0.4f),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun EmailDetailView(
    email: EmailMessage,
    appColors: AppThemeColors,
    onBack: () -> Unit,
    onFavoriteToggle: () -> Unit,
    onDelete: () -> Unit
) {
    val dateFormatter = SimpleDateFormat("dd MMMM yyyy, HH:mm", Locale("tr", "TR"))
    val formattedDate = dateFormatter.format(Date(email.timestamp))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        // Detail Toolbar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(appColors.cardBg)
                .border(0.5.dp, appColors.border, RoundedCornerShape(0.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("detail_back")) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Geri Dön", tint = appColors.textPrimary)
            }

            Row {
                IconButton(onClick = onFavoriteToggle) {
                    Icon(
                        imageVector = if (email.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                        contentDescription = "Favoriye Ekle",
                        tint = if (email.isFavorite) Color(0xFFFFB300) else appColors.textSecondary
                    )
                }

                IconButton(onClick = onDelete, modifier = Modifier.testTag("detail_delete")) {
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Sil", tint = appColors.textSecondary)
                }
            }
        }

        // Email detail content body
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = email.subject,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = appColors.textPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Sender Card Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(appColors.primary.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = email.sender.first().uppercaseChar().toString(),
                        fontWeight = FontWeight.Bold,
                        color = appColors.primary,
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = email.sender,
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                        color = appColors.textPrimary
                    )
                    Text(
                        text = "Kimden: ${email.senderEmail}",
                        style = MaterialTheme.typography.bodySmall,
                        color = appColors.textSecondary
                    )
                    Text(
                        text = "Kime: ${email.receiverEmail}",
                        style = MaterialTheme.typography.bodySmall,
                        color = appColors.textSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = formattedDate,
                style = MaterialTheme.typography.labelSmall,
                color = appColors.textSecondary,
                modifier = Modifier.padding(start = 56.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))
            Divider(color = appColors.border)
            Spacer(modifier = Modifier.height(20.dp))

            // Message text body content
            Text(
                text = email.body,
                style = MaterialTheme.typography.bodyLarge,
                color = appColors.textPrimary,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

data class FolderItem(
    val id: String,
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val badge: Int
)
