package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class EmailRepository(private val emailDao: EmailDao) {

    val activeAccount: Flow<EmailAccount?> = emailDao.getActiveAccount()
    val unreadCount: Flow<Int> = emailDao.getUnreadCount()

    fun getEmailsInFolder(folderName: String): Flow<List<EmailMessage>> {
        return emailDao.getEmailsInFolder(folderName)
    }

    fun getFavoriteEmails(): Flow<List<EmailMessage>> {
        return emailDao.getFavoriteEmails()
    }

    fun getEmailById(id: Long): Flow<EmailMessage?> {
        return emailDao.getEmailById(id)
    }

    suspend fun insertEmail(email: EmailMessage): Long {
        return emailDao.insertEmail(email)
    }

    suspend fun updateEmail(email: EmailMessage) {
        emailDao.updateEmail(email)
    }

    suspend fun updateReadStatus(id: Long, isRead: Boolean) {
        emailDao.updateReadStatus(id, isRead)
    }

    suspend fun updateFavoriteStatus(id: Long, isFavorite: Boolean) {
        emailDao.updateFavoriteStatus(id, isFavorite)
    }

    suspend fun moveEmailToFolder(id: Long, folderName: String) {
        emailDao.moveEmailToFolder(id, folderName)
    }

    suspend fun deleteEmailById(id: Long) {
        emailDao.deleteEmailById(id)
    }

    suspend fun loginAccount(email: String, provider: String, displayName: String) {
        emailDao.logoutAllAccounts()
        val account = EmailAccount(
            email = email,
            provider = provider,
            displayName = displayName,
            isLoggedIn = true
        )
        emailDao.insertAccount(account)

        // Seed with fresh, personalized mock emails if empty in this environment
        val currentEmails = emailDao.getEmailsInFolder("INBOX").firstOrNull() ?: emptyList()
        if (currentEmails.isEmpty()) {
            val personalEmails = MockData.getInitialEmails(email)
            emailDao.insertEmails(personalEmails)
        }
    }

    suspend fun logout() {
        emailDao.logoutAllAccounts()
        emailDao.clearAllEmails()
    }
}
