package com.pigasor.diyalizulasim.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pigasor.diyalizulasim.data.Istatistik
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.durumEtiketi
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Koordinatörün talepler üzerine özet sayıları ve dağılımları gördüğü diyalog.
@Composable
fun IstatistikDiyalogu(talepler: List<TransportRequest>, onKapat: () -> Unit) {
    val bugunIso = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()) }
    val ozet = remember(talepler, bugunIso) { Istatistik.hesapla(talepler, bugunIso) }

    AlertDialog(
        onDismissRequest = onKapat,
        title = { Text("İstatistikler") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SayiKutusu("Toplam talep", ozet.toplam, Modifier.weight(1f))
                    SayiKutusu("Bugünkü seans", ozet.bugun, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SayiKutusu("Atama bekleyen", ozet.atamaBekleyen, Modifier.weight(1f), uyari = ozet.atamaBekleyen > 0)
                    SayiKutusu("Şu an yolda", ozet.aktif, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SayiKutusu("Gecikme bildirimi", ozet.gecikmeli, Modifier.weight(1f))
                    SayiKutusu("Tekerlekli sandalye", ozet.tekerlekli, Modifier.weight(1f))
                }

                BolumBasligi("Durumlara göre talepler")
                val enBuyukDurum = ozet.durumDagilimi.values.maxOrNull() ?: 0
                ozet.durumDagilimi.forEach { (durum, sayi) ->
                    CubukSatiri(durum.durumEtiketi, sayi, enBuyukDurum)
                } // Her durum için yatay çubuk.

                BolumBasligi("Araç başına iş")
                if (ozet.aracBasinaIs.isEmpty()) {
                    Text("Henüz araç ataması yok.", style = MaterialTheme.typography.bodySmall)
                } else {
                    val enBuyukArac = ozet.aracBasinaIs.first().second
                    ozet.aracBasinaIs.forEach { (arac, sayi) ->
                        CubukSatiri(arac, sayi, enBuyukArac)
                    }
                } // İptal edilenler hariç, araç başına atanmış iş sayısı.
            }
        },
        confirmButton = {
            TextButton(onClick = onKapat) { Text("Kapat") }
        }
    )
} // IstatistikDiyalogu: paneldeki canlı talep listesinden anlık özet üretir.

@Composable
private fun SayiKutusu(etiket: String, sayi: Int, modifier: Modifier, uyari: Boolean = false) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (uyari) MaterialTheme.colorScheme.errorContainer
            else MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(
                text = sayi.toString(),
                style = MaterialTheme.typography.headlineMedium,
                color = if (uyari) MaterialTheme.colorScheme.onErrorContainer
                else MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = etiket,
                style = MaterialTheme.typography.bodySmall,
                color = if (uyari) MaterialTheme.colorScheme.onErrorContainer
                else MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
} // SayiKutusu: büyük sayı + etiket; renk tek başına anlam taşımaz, etiket her zaman yazılı.

@Composable
private fun BolumBasligi(metin: String) {
    Text(
        text = metin,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 8.dp)
    )
}

@Composable
private fun CubukSatiri(etiket: String, sayi: Int, enBuyuk: Int) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(etiket, style = MaterialTheme.typography.bodySmall)
            Text(sayi.toString(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(4.dp)),
            contentAlignment = Alignment.CenterStart
        ) {
            if (sayi > 0 && enBuyuk > 0) {
                Box(
                    Modifier
                        .fillMaxWidth(sayi.toFloat() / enBuyuk)
                        .height(8.dp)
                        .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(4.dp))
                )
            }
        }
    }
} // CubukSatiri: etiket, sayı ve en büyük değere oranlı yatay çubuk.
