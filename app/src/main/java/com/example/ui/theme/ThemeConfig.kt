package com.example.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class AppThemeColors(
    val bgGradient: List<Color>,
    val primary: Color,
    val cardBg: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val brandLogoTint: Color,
    val accentOverlay: Color,
    val orb1: Color,
    val orb2: Color,
    val isDark: Boolean,
    val bottomBarBg: Color,
    val chipSelectedBg: Color,
    val chipUnselectedBg: Color
)

object ThemeConfig {
    fun getColorsFor(themeId: String): AppThemeColors {
        return when (themeId) {
            "AURORA" -> {
                AppThemeColors(
                    bgGradient = listOf(Color(0xFF0F172A), Color(0xFF020617)), // Deep high-contrast dark space
                    primary = Color(0xFF38BDF8), // Radiant neon cyan/sky
                    cardBg = Color(0x3D1E293B), // Translucent premium dark slate (24% opacity)
                    border = Color(0x40FFFFFF), // Delicate glowing border stroke
                    textPrimary = Color(0xFFF8FAFC), // Crisp clean ice-white text
                    textSecondary = Color(0xFF94A3B8), // Muted blue-grey text
                    brandLogoTint = Color(0xFF38BDF8),
                    accentOverlay = Color(0x2238BDF8),
                    orb1 = Color(0x4A6366F1), // Intense indigo nebulous glow
                    orb2 = Color(0x3B06B6D4), // Cyan active stardust orb
                    isDark = true,
                    bottomBarBg = Color(0xFF0B1329), // Rich matching space navigation dock
                    chipSelectedBg = Color(0xFF38BDF8),
                    chipUnselectedBg = Color(0x1A64748B)
                )
            }
            "SUNSET" -> {
                AppThemeColors(
                    bgGradient = listOf(Color(0xFFFFEFF3), Color(0xFFFFEAD2)), // Warm, welcoming pink-rose to gold-amber
                    primary = Color(0xFFEA580C), // Deep radiant burnt sunset orange
                    cardBg = Color(0xEFFFFFFF), // Warm, slightly translucent creamy vanilla frost (94% opacity)
                    border = Color(0x3DFBBF24), // Tender warm golden amber stroke
                    textPrimary = Color(0xFF451A03), // Royal espresso dark cocoa text
                    textSecondary = Color(0xFF9A3412), // Vibrant copper orange text
                    brandLogoTint = Color(0xFFEA580C),
                    accentOverlay = Color(0x22FBBF24),
                    orb1 = Color(0x4AFEB019), // Massive sunlit amber aura orbs
                    orb2 = Color(0x3BEC4899), // Sunset twilight magenta blur
                    isDark = false,
                    bottomBarBg = Color(0xFFFFF1F2), // Light rosy bottom docking bay
                    chipSelectedBg = Color(0xFFEA580C),
                    chipUnselectedBg = Color(0x1AFEA078)
                )
            }
            "FOREST" -> {
                AppThemeColors(
                    bgGradient = listOf(Color(0xFF064E3B), Color(0xFF022C22)), // Enchanted midnight forest deep greens
                    primary = Color(0xFF10B981), // Emerald/Mint green
                    cardBg = Color(0x3D064E3B), // Translucent deep green forest tint
                    border = Color(0x4034D399), // Mint green glowing border
                    textPrimary = Color(0xFFECFDF5), // Refreshing light mint text
                    textSecondary = Color(0xFFA7F3D0), // Muted sage green
                    brandLogoTint = Color(0xFF10B981),
                    accentOverlay = Color(0x2210B981),
                    orb1 = Color(0x3D10B981), // Deep emerald aura reflections
                    orb2 = Color(0x2600F5A0), // Sparkling mint cloud glow
                    isDark = true,
                    bottomBarBg = Color(0xFF012119), // Dark emerald navigation bar
                    chipSelectedBg = Color(0xFF10B981),
                    chipUnselectedBg = Color(0x1A10B981)
                )
            }
            "CYBER" -> {
                AppThemeColors(
                    bgGradient = listOf(Color(0xFF1E1B4B), Color(0xFF0F0B1E)), // Abyssal indigo night sky
                    primary = Color(0xFFD946EF), // Fuchsia neon magenta
                    cardBg = Color(0x3D312E81), // Translucent electric violet
                    border = Color(0x50F43F5E), // Neon pink glow border
                    textPrimary = Color(0xFFFFFAFF), // Pure synthwave white text
                    textSecondary = Color(0xFFC084FC), // Soft lavender magenta text
                    brandLogoTint = Color(0xFFD946EF),
                    accentOverlay = Color(0x22D946EF),
                    orb1 = Color(0x40A855F7), // Luminescent violet nebulas
                    orb2 = Color(0x30EC4899), // Hot pink glow
                    isDark = true,
                    bottomBarBg = Color(0xFF0B071A), // Sleek cyberpunk deep dark row
                    chipSelectedBg = Color(0xFFD946EF),
                    chipUnselectedBg = Color(0x1AD946EF)
                )
            }
            "SAKURA" -> {
                AppThemeColors(
                    bgGradient = listOf(Color(0xFFFFF1F2), Color(0xFFFFE4E6)), // Soft rose petal sky gradient
                    primary = Color(0xFFDB2777), // Royal cherry petal magenta
                    cardBg = Color(0xFAFFFFFF), // Transparent soft pure white card
                    border = Color(0x4DFBAFDF), // Cherry pink soft borders
                    textPrimary = Color(0xFF501235), // Deep cherry plum/burgundy text
                    textSecondary = Color(0xFF9D174D), // Vibrant blush pink/fuchsia subtexts
                    brandLogoTint = Color(0xFFDB2777),
                    accentOverlay = Color(0x22FBCFE8),
                    orb1 = Color(0x26FDA4AF), // Blushing rose orb
                    orb2 = Color(0x1BFECDD3), // Pastel pink clouds
                    isDark = false,
                    bottomBarBg = Color(0xFFFFF0F2), // Light rosy bottom bar
                    chipSelectedBg = Color(0xFFDB2777),
                    chipUnselectedBg = Color(0x24FDA4AF)
                )
            }
            else -> { // "ICE" - Default light frosted glass
                AppThemeColors(
                    bgGradient = listOf(Color(0xFFEEF2F7), Color(0xFFCBD5E1)), // Premium clean mountain frost slate
                    primary = Color(0xFF0B57D0), // True Google blue styling accent
                    cardBg = Color(0xBFFFFFFF), // Beautiful transparent pure-white ice card (75% opacity)
                    border = Color(0x59FFFFFF), // Delicate crystal frosted outer outline (35% opacity)
                    textPrimary = Color(0xFF0F172A), // Absolute midnight slate text
                    textSecondary = Color(0xFF475569), // Crisp metallic slate-grey text
                    brandLogoTint = Color(0xFF0B57D0),
                    accentOverlay = Color(0x1A0B57D0),
                    orb1 = Color(0x331F5FBF), // Deep sapphire ambient light reflection
                    orb2 = Color(0x1AD3E3FD), // Sparkling cyan cloud glow
                    isDark = false,
                    bottomBarBg = Color(0xFFE2E8F0), // Cool platinum-matte bottom row
                    chipSelectedBg = Color(0xFF0B57D0),
                    chipUnselectedBg = Color(0x1F000000)
                )
            }
        }
    }
}

@Composable
fun StyleSwitcher(
    activeTheme: String,
    onThemeChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lightThemes = listOf("ICE", "SUNSET", "SAKURA")
    val darkThemes = listOf("AURORA", "FOREST", "CYBER")

    var selectedCategory by remember { mutableStateOf("ALL") }

    val allItems = listOf(
        Triple("ICE", "🍦 Buzlu", Color(0xFF3B82F6)),
        Triple("AURORA", "🌌 Aurora", Color(0xFFA855F7)),
        Triple("SUNSET", "🌅 Sunset", Color(0xFFF97316)),
        Triple("FOREST", "🌲 Orman", Color(0xFF10B981)),
        Triple("CYBER", "🔮 Cyber", Color(0xFFD946EF)),
        Triple("SAKURA", "🌸 Sakura", Color(0xFFEC4899))
    )

    val filteredItems = when (selectedCategory) {
        "LIGHT" -> allItems.filter { lightThemes.contains(it.first) }
        "DARK" -> allItems.filter { darkThemes.contains(it.first) }
        else -> allItems
    }

    val categories = listOf(
        Triple("ALL", "Tümü 🎨", Color(0xFF38BDF8)),
        Triple("LIGHT", "Açık ☀️", Color(0xFFF59E0B)),
        Triple("DARK", "Koyu 🌙", Color(0xFFA855F7))
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Category selections row
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x15000000))
                .padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            categories.forEach { (catId, label, colorAccent) ->
                val isCatSelected = selectedCategory == catId
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (isCatSelected) {
                                colorAccent.copy(alpha = 0.2f)
                            } else Color.Transparent
                        )
                        .border(
                            width = 1.dp,
                            color = if (isCatSelected) colorAccent.copy(alpha = 0.4f) else Color.Transparent,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedCategory = catId }
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 11.sp,
                            fontWeight = if (isCatSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isCatSelected) Color.White else Color.White.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        }

        // Themes List Row within category
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x22000000))
                .horizontalScroll(rememberScrollState())
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            filteredItems.forEach { (id, label, accentColor) ->
                val isSelected = activeTheme == id
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (isSelected) {
                                accentColor.copy(alpha = 0.25f)
                            } else Color.Transparent
                        )
                        .border(
                            width = 1.dp,
                            color = if (isSelected) accentColor.copy(alpha = 0.5f) else Color.Transparent,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { onThemeChange(id) }
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = androidx.compose.ui.text.TextStyle(
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else Color.White.copy(alpha = 0.7f)
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
