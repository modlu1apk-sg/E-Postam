package com.example.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EmailDao {
    // Emails
    @Query("SELECT * FROM emails WHERE folder = :folderName ORDER BY timestamp DESC")
    fun getEmailsInFolder(folderName: String): Flow<List<EmailMessage>>

    @Query("SELECT * FROM emails WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavoriteEmails(): Flow<List<EmailMessage>>

    @Query("SELECT * FROM emails WHERE id = :id LIMIT 1")
    fun getEmailById(id: Long): Flow<EmailMessage?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmail(email: EmailMessage): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmails(emails: List<EmailMessage>)

    @Update
    suspend fun updateEmail(email: EmailMessage)

    @Query("UPDATE emails SET isRead = :isRead WHERE id = :id")
    suspend fun updateReadStatus(id: Long, isRead: Boolean)

    @Query("UPDATE emails SET isFavorite = :isFav WHERE id = :id")
    suspend fun updateFavoriteStatus(id: Long, isFav: Boolean)

    @Query("UPDATE emails SET folder = :folderName WHERE id = :id")
    suspend fun moveEmailToFolder(id: Long, folderName: String)

    @Query("DELETE FROM emails WHERE id = :id")
    suspend fun deleteEmailById(id: Long)

    @Query("SELECT COUNT(*) FROM emails WHERE folder = 'INBOX' AND isRead = 0")
    fun getUnreadCount(): Flow<Int>

    // Accounts
    @Query("SELECT * FROM accounts WHERE isLoggedIn = 1 LIMIT 1")
    fun getActiveAccount(): Flow<EmailAccount?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccount(account: EmailAccount)

    @Query("UPDATE accounts SET isLoggedIn = 0")
    suspend fun logoutAllAccounts()

    @Query("DELETE FROM emails")
    suspend fun clearAllEmails()
}

@Database(entities = [EmailMessage::class, EmailAccount::class], version = 1, exportSchema = false)
abstract class EmailDatabase : RoomDatabase() {
    abstract fun emailDao(): EmailDao
}
