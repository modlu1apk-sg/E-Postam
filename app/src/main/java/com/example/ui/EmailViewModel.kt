package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.data.EmailAccount
import com.example.data.EmailDatabase
import com.example.data.EmailMessage
import com.example.data.EmailRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class EmailViewModel(application: Application) : AndroidViewModel(application) {

    private val db = Room.databaseBuilder(
        application,
        EmailDatabase::class.java,
        "eposta_sg_database"
    ).build()

    private val repository = EmailRepository(db.emailDao())

    val activeAccount: StateFlow<EmailAccount?> = repository.activeAccount.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val unreadCount: StateFlow<Int> = repository.unreadCount.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    private val _currentFolder = MutableStateFlow("INBOX") // "INBOX", "SENT", "DRAFTS", "TRASH", "FAVORITES"
    val currentFolder: StateFlow<String> = _currentFolder.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Dynamically query emails depending on chosen folder
    private val _rawEmails = _currentFolder.flatMapLatest { folder ->
        if (folder == "FAVORITES") {
            repository.getFavoriteEmails()
        } else {
            repository.getEmailsInFolder(folder)
        }
    }

    // Filter email list reactively by search query
    val emails: StateFlow<List<EmailMessage>> = combine(_rawEmails, _searchQuery) { emailList, query ->
        if (query.isBlank()) {
            emailList
        } else {
            emailList.filter {
                it.subject.contains(query, ignoreCase = true) ||
                it.sender.contains(query, ignoreCase = true) ||
                it.senderEmail.contains(query, ignoreCase = true) ||
                it.body.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Selection/Reading detail state
    private val _selectedEmailId = MutableStateFlow<Long?>(null)
    val selectedEmailId: StateFlow<Long?> = _selectedEmailId.asStateFlow()

    private val _selectedEmail = MutableStateFlow<EmailMessage?>(null)
    val selectedEmail = _selectedEmail.asStateFlow()

    init {
        // Observe changes to selected email ID to fetch its message details
        viewModelScope.launch {
            _selectedEmailId.collect { id ->
                if (id == null) {
                    _selectedEmail.value = null
                } else {
                    repository.getEmailById(id).collect { email ->
                        _selectedEmail.value = email
                    }
                }
            }
        }
    }

    // Interactive Dialogs & Screens
    private val _isComposing = MutableStateFlow(false)
    val isComposing: StateFlow<Boolean> = _isComposing.asStateFlow()

    // Interactive Theme Modes: "ICE" (Light Glass), "AURORA" (Dark Space Aurora), "SUNSET" (Sunset Warm Glass)
    private val _activeTheme = MutableStateFlow("ICE")
    val activeTheme: StateFlow<String> = _activeTheme.asStateFlow()

    fun setThemeStyle(theme: String) {
        _activeTheme.value = theme
    }

    // Mock Login Feedback Form State
    private val _loginInProgress = MutableStateFlow(false)
    val loginInProgress: StateFlow<Boolean> = _loginInProgress.asStateFlow()

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    fun selectFolder(folder: String) {
        _currentFolder.value = folder
        _selectedEmailId.value = null // Close detail reading overlay
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectEmail(id: Long?) {
        _selectedEmailId.value = id
        if (id != null) {
            // Mark as read reactively
            viewModelScope.launch {
                repository.updateReadStatus(id, true)
            }
        }
    }

    fun toggleFavorite(email: EmailMessage) {
        viewModelScope.launch {
            repository.updateFavoriteStatus(email.id, !email.isFavorite)
        }
    }

    fun moveEmailToFolder(emailId: Long, folderName: String) {
        viewModelScope.launch {
            repository.moveEmailToFolder(emailId, folderName)
            if (_selectedEmailId.value == emailId) {
                _selectedEmailId.value = null // Close reading pane if moved
            }
        }
    }

    fun deleteEmail(emailId: Long) {
        viewModelScope.launch {
            if (_currentFolder.value == "TRASH") {
                repository.deleteEmailById(emailId)
            } else {
                repository.moveEmailToFolder(emailId, "TRASH")
            }
            if (_selectedEmailId.value == emailId) {
                _selectedEmailId.value = null
            }
        }
    }

    fun composeEmail(recipient: String, subject: String, body: String, isDraft: Boolean = false) {
        val account = activeAccount.value ?: return
        viewModelScope.launch {
            val mail = EmailMessage(
                sender = account.displayName,
                senderEmail = account.email,
                receiverEmail = recipient,
                subject = subject.ifBlank { "(Konu Yok)" },
                body = body,
                timestamp = System.currentTimeMillis(),
                isRead = true,
                folder = if (isDraft) "DRAFTS" else "SENT"
            )
            repository.insertEmail(mail)
            _isComposing.value = false
        }
    }

    fun setComposing(composing: Boolean) {
        _isComposing.value = composing
    }

    fun performLogin(email: String, provider: String, displayName: String) {
        viewModelScope.launch {
            _loginInProgress.value = true
            _loginError.value = null
            // Simulate realistic authentication network delay (M3 loaders will show nicely)
            kotlinx.coroutines.delay(1200)

            if (!email.contains("@") || email.length < 5) {
                _loginError.value = "Geçersiz e-posta formatı. Lütfen kontrol edin."
                _loginInProgress.value = false
                return@launch
            }

            repository.loginAccount(email, provider, displayName)
            _loginInProgress.value = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _currentFolder.value = "INBOX"
            _selectedEmailId.value = null
            _searchQuery.value = ""
        }
    }

    override fun onCleared() {
        super.onCleared()
        db.close()
    }
}
