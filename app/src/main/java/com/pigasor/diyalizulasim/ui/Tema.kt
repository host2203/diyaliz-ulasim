package com.pigasor.diyalizulasim.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Açık tema: ui-ux-pro-max "sağlık" paleti (sakin camgöbeği + sağlık yeşili),
// beyaz metinle 4.5:1 kontrastı sağlayacak şekilde koyulaştırıldı.
private val AcikRenkler = lightColorScheme(
    primary = Color(0xFF0E7490),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFCFFAFE),
    onPrimaryContainer = Color(0xFF164E63),
    secondary = Color(0xFF475569),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE2E8F0),
    onSecondaryContainer = Color(0xFF1E293B),
    tertiary = Color(0xFF047857),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD1FAE5),
    onTertiaryContainer = Color(0xFF064E3B),
    error = Color(0xFFB91C1C),
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF7F1D1D),
    background = Color(0xFFF0FDFF),
    onBackground = Color(0xFF0F2E3A),
    surface = Color(0xFFF0FDFF),
    onSurface = Color(0xFF0F2E3A),
    surfaceVariant = Color(0xFFE8F1F6),
    onSurfaceVariant = Color(0xFF3F5160),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF7FBFC),
    surfaceContainer = Color(0xFFEDF5F8),
    surfaceContainerHigh = Color(0xFFE6F0F4),
    surfaceContainerHighest = Color(0xFFDDE9EE),
    outline = Color(0xFF64748B),
    outlineVariant = Color(0xFFCBD5E1)
) // AcikRenkler: gündüz modunda okunaklı, sakin ve yüksek kontrastlı palet.

// Koyu tema: aynı paletin gece modunda okunabilen açık tonları.
private val KoyuRenkler = darkColorScheme(
    primary = Color(0xFF67E8F9),
    onPrimary = Color(0xFF083344),
    primaryContainer = Color(0xFF155E75),
    onPrimaryContainer = Color(0xFFCFFAFE),
    secondary = Color(0xFFCBD5E1),
    onSecondary = Color(0xFF1E293B),
    secondaryContainer = Color(0xFF334155),
    onSecondaryContainer = Color(0xFFE2E8F0),
    tertiary = Color(0xFF6EE7B7),
    onTertiary = Color(0xFF064E3B),
    tertiaryContainer = Color(0xFF065F46),
    onTertiaryContainer = Color(0xFFD1FAE5),
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF7F1D1D),
    errorContainer = Color(0xFF991B1B),
    onErrorContainer = Color(0xFFFEE2E2),
    background = Color(0xFF0B1A20),
    onBackground = Color(0xFFE2F3F7),
    surface = Color(0xFF0B1A20),
    onSurface = Color(0xFFE2F3F7),
    surfaceVariant = Color(0xFF1F3540),
    onSurfaceVariant = Color(0xFFB6C8D1),
    surfaceContainerLowest = Color(0xFF07141A),
    surfaceContainerLow = Color(0xFF102229),
    surfaceContainer = Color(0xFF132A33),
    surfaceContainerHigh = Color(0xFF18323C),
    surfaceContainerHighest = Color(0xFF1E3A45),
    outline = Color(0xFF8BA3AF),
    outlineVariant = Color(0xFF334155)
) // KoyuRenkler: gece modunda kontrastı koruyan renkler.

// Yaşlı hastalar için büyütülmüş ölçek: uygulamada en çok kullanılan bodySmall 12sp yerine 14sp.
private val UygulamaTipografisi = Typography(
    headlineLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 38.sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 34.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 26.sp),
    titleSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontSize = 17.sp, lineHeight = 26.sp, letterSpacing = 0.2.sp),
    bodyMedium = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.2.sp),
    bodySmall = TextStyle(fontSize = 14.sp, lineHeight = 21.sp, letterSpacing = 0.2.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 20.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 18.sp)
) // UygulamaTipografisi: tüm ekranlarda büyük ve tutarlı metin.

// Skill önerisi: 12-16dp yuvarlak köşeler.
private val UygulamaSekilleri = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DiyalizUlasimTheme(
    koyuTema: Boolean = when (TemaTercihi.mod) {
        TemaModu.SISTEM -> isSystemInDarkTheme()
        TemaModu.ACIK -> false
        TemaModu.KOYU -> true
    },
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (koyuTema) KoyuRenkler else AcikRenkler,
        typography = UygulamaTipografisi,
        shapes = UygulamaSekilleri
    ) {
        // Surface: ekran arka planı ve varsayılan yazı rengi temadan gelsin (koyu temada beyaz zemin kalmasın).
        Surface(color = MaterialTheme.colorScheme.background, content = content)
    }
} // DiyalizUlasimTheme: sistemin açık/koyu moduna göre tüm uygulamaya renk, tipografi ve şekil uygular.
