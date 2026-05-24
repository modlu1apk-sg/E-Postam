package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "emails")
data class EmailMessage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sender: String,
    val senderEmail: String,
    val receiverEmail: String,
    val subject: String,
    val body: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val isFavorite: Boolean = false,
    val folder: String = "INBOX" // "INBOX", "SENT", "DRAFTS", "TRASH"
)

@Entity(tableName = "accounts")
data class EmailAccount(
    @PrimaryKey val email: String,
    val provider: String,
    val displayName: String,
    val isLoggedIn: Boolean = false
)

object MockData {
    fun getInitialEmails(userEmail: String): List<EmailMessage> {
        val now = System.currentTimeMillis()
        return listOf(
            EmailMessage(
                sender = "Serhat Güner (SG)",
                senderEmail = "cezali.1genc@gmail.cim",
                receiverEmail = userEmail,
                subject = "E Postam Uygulamasına Hoş Geldiniz! 🚀",
                body = "Merhaba!\n\nE Postam uygulamasını tercih ettiğiniz için teşekkür ederim. Bu uygulama, tamamen modern Jetpack Compose ve yerel Room veritabanı ile tasarlanmış gelişmiş bir Türkçe e-posta istemcisidir.\n\nİletişim bilgilerime menüdeki 'Hakkında & İletişim' sayfasından veya aşağıdaki bağlantılardan her zaman ulaşabilirsiniz:\n\n📞 Telefon: 05428909804\n📧 E-posta: cezali.1genc@gmail.cim\n🌐 Web: https://modlu-1apk.xo.je\n\nBaşarılar dilerim,\nSerhat Güner (SG)",
                timestamp = now - 3600000 * 2, // 2 hours ago
                isRead = false,
                isFavorite = true,
                folder = "INBOX"
            ),
            EmailMessage(
                sender = "Google Güvenlik Ekibi",
                senderEmail = "no-reply@accounts.google.com",
                receiverEmail = userEmail,
                subject = "Yeni Android Cihaz Girişi Bilgilendirmesi",
                body = "Sayın kullanıcımız,\n\nE Postam uygulaması üzerinden Google hesabınızla başarılı bir şekilde giriş yaptınız. Bu işlemi siz gerçekleştirdiyseniz ek bir işlem yapmanıza gerek yoktur.\n\nCihaz: Streaming Android Emulator\nKonum: Türkiye\nTarih: 24 Mayıs 2026\n\nGüvende kalın,\nGoogle Güvenlik Ekibi",
                timestamp = now - 3600000 * 4, // 4 hours ago
                isRead = true,
                isFavorite = false,
                folder = "INBOX"
            ),
            EmailMessage(
                sender = "Yandex Destek",
                senderEmail = "support@yandex.com.tr",
                receiverEmail = userEmail,
                subject = "Yandex Mail Kurulumu Rehberi",
                body = "Yandex Mail hesabınızı başarıyla bağladığınız için tebrikler! \n\nSınırsız e-posta depolama alanı, güçlü spam koruması ve şık arayüzümüz ile artık e-postalarınız daha güvende. Herhangi bir sorunuz olursa destek ekibimiz her zaman yanınızda.\n\nSaygılarımızla,\nYandex Destek Ekibi",
                timestamp = now - 3600000 * 24, // 1 day ago
                isRead = true,
                isFavorite = false,
                folder = "INBOX"
            ),
            EmailMessage(
                sender = "Microsoft Outlook",
                senderEmail = "outlook-noreply@microsoft.com",
                receiverEmail = userEmail,
                subject = "E-postalarınızı Tek Bir Yerden Yönetin",
                body = "Outlook, Hotmail veya Live hesabınızı optimize ettik. Bu uygulama, gelişmiş e-posta senkronizasyonu sunar.\n\nKeyifli kullanımlar dileriz!",
                timestamp = now - 3600000 * 48, // 2 days ago
                isRead = true,
                isFavorite = false,
                folder = "INBOX"
            ),
            EmailMessage(
                sender = "Taslak E-posta Örneği",
                senderEmail = userEmail,
                receiverEmail = "serhat.guner@ornek.com",
                subject = "Önemli Güncelleme Notları",
                body = "Merhaba Serhat Bey,\n\nUygulama üzerindeki güncellemeleri tamamladım. Test APK'sını https://modlu-1apk.xo.je adresine yükleyeceğim. İlgili testleri oradan koşturabilirsiniz.\n\nTeşekkürler.",
                timestamp = now - 3600000 * 1, // 1 hour ago
                isRead = true,
                isFavorite = false,
                folder = "DRAFTS"
            )
        )
    }
}
