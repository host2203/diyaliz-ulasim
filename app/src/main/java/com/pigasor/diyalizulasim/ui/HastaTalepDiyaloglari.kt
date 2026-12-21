package com.pigasor.diyalizulasim.ui

import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.security.Guvenlik

// Hastanın yola çıkılmamış talebini düzenlediği diyalog.
// Tarih/saat/merkez kapasite sayacı nedeniyle burada değiştirilemez.
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TalepDuzenleDiyalogu(
    talep: TransportRequest,
    islemYukleniyor: Boolean,
    onVazgec: () -> Unit,
    onKaydet: (TransportRequest) -> Unit
) {
    var adres by remember(talep.id) { mutableStateOf(talep.pickupAddress) }
    var enlem by remember(talep.id) { mutableStateOf(talep.pickupLat) }
    var boylam by remember(talep.id) { mutableStateOf(talep.pickupLng) }
    var gidisDonus by remember(talep.id) { mutableStateOf(talep.roundTrip) }
    var tekerlekli by remember(talep.id) { mutableStateOf(talep.wheelchairRequired) }
    var refakat by remember(talep.id) { mutableStateOf(talep.companionRequired) }
    var refakatciAd by remember(talep.id) { mutableStateOf(talep.companionName) }
    var refakatciTelefon by remember(talep.id) { mutableStateOf(talep.companionPhone) }
    var yakinlik by remember(talep.id) { mutableStateOf(talep.companionRelation) }
    var not by remember(talep.id) { mutableStateOf(talep.note) }
    var haritaAcik by remember { mutableStateOf(false) }
    var hata by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onVazgec,
        title = { Text("Talebi düzenle") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${Guvenlik.tarihIsoDanTurkce(talep.sessionDate)} ${talep.sessionTime} • ${talep.centerName}\n" +
                        "Tarih, saat veya merkez değişecekse talebi iptal edip yenisini oluşturun.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ) // Neyin değiştirilemeyeceği baştan söylenir.
                OutlinedTextField(
                    value = adres,
                    onValueChange = {
                        adres = it.take(Guvenlik.MAKS_ADRES_UZUNLUGU)
                        // Elle değişen adreste eski koordinat yanlış olur; ETA için haritadan seçilmeli.
                        enlem = 0.0
                        boylam = 0.0
                    },
                    label = { Text("Alınacak adres") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedButton(onClick = { haritaAcik = true }) { Text("Haritadan adres seç") }
                DuzenleAnahtari("Gidiş-dönüş gerekli", gidisDonus) { gidisDonus = it }
                DuzenleAnahtari("Tekerlekli sandalye", tekerlekli) { tekerlekli = it }
                DuzenleAnahtari("Refakatçi gerekli", refakat) { refakat = it }
                if (refakat) {
                    OutlinedTextField(
                        value = refakatciAd,
                        onValueChange = { refakatciAd = it.take(Guvenlik.MAKS_AD_UZUNLUGU) },
                        label = { Text("Refakatçi adı soyadı") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = refakatciTelefon,
                        onValueChange = { y -> refakatciTelefon = y.filter { it.isDigit() }.take(11) },
                        label = { Text("Refakatçi telefonu") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.fillMaxWidth()
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        YAKINLIK_SECENEKLERI.forEach { secenek ->
                            FilterChip(
                                selected = yakinlik == secenek,
                                onClick = { yakinlik = secenek },
                                label = { Text(secenek) }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = not,
                    onValueChange = { not = it.take(Guvenlik.MAKS_NOT_UZUNLUGU) },
                    label = { Text("Not (isteğe bağlı)") },
                    modifier = Modifier.fillMaxWidth()
                )
                if (hata.isNotBlank()) Text(hata, color = MaterialTheme.colorScheme.error)
            }
        },
        confirmButton = {
            Button(
                enabled = !islemYukleniyor,
                onClick = {
                    val temizAdres = Guvenlik.metniTemizle(adres)
                    val temizAd = Guvenlik.metniTemizle(refakatciAd)
                    hata = when {
                        !Guvenlik.metinGecerliMi(temizAdres, Guvenlik.MAKS_ADRES_UZUNLUGU) -> "Adres girin."
                        refakat && !Guvenlik.metinGecerliMi(temizAd, Guvenlik.MAKS_AD_UZUNLUGU) ->
                            "Refakatçi adını girin."
                        refakat && !Guvenlik.telefonGecerliMi(refakatciTelefon) ->
                            "Refakatçi telefonunu 05XXXXXXXXX biçiminde girin."
                        refakat && yakinlik.isBlank() -> "Yakınlık derecesini seçin."
                        else -> ""
                    }
                    if (hata.isEmpty()) {
                        onKaydet(
                            talep.copy(
                                pickupAddress = temizAdres,
                                pickupLat = enlem,
                                pickupLng = boylam,
                                roundTrip = gidisDonus,
                                wheelchairRequired = tekerlekli,
                                companionRequired = refakat,
                                companionName = if (refakat) temizAd else "",
                                companionPhone = if (refakat) refakatciTelefon else "",
                                companionRelation = if (refakat) yakinlik else "",
                                note = Guvenlik.metniTemizle(not)
                            )
                        )
                    }
                }
            ) { Text("Kaydet") }
        },
        dismissButton = { TextButton(onClick = onVazgec) { Text("Vazgeç") } }
    )

    if (haritaAcik) {
        HaritaSecDiyalogu(
            baslangicEnlem = enlem.takeIf { it != 0.0 } ?: talep.centerLat,
            baslangicBoylam = boylam.takeIf { it != 0.0 } ?: talep.centerLng,
            il = "",
            ilce = "",
            ilIlceyeOdaklan = false,
            baslangicSecili = enlem != 0.0 || boylam != 0.0,
            onAdresSec = { secilen, e, b ->
                adres = secilen
                enlem = e
                boylam = b
                haritaAcik = false
            },
            onKapat = { haritaAcik = false }
        )
    } // Harita: talep formundaki seçiciyle aynı.
} // TalepDuzenleDiyalogu: firestore.rules'un izin verdiği alanları düzenler.

@Composable
private fun DuzenleAnahtari(etiket: String, secili: Boolean, onDegisim: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = secili, role = Role.Switch, onValueChange = onDegisim),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(etiket, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = secili, onCheckedChange = null) // Satırın tamamı dokunmayı alır.
    }
}

