package com.pigasor.diyalizulasim.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pigasor.diyalizulasim.data.AuthRepository
import com.pigasor.diyalizulasim.model.rolEtiketi
import com.pigasor.diyalizulasim.security.Guvenlik
import kotlinx.coroutines.launch

// Panel başlığına eklenen "Profil" düğmesi; profil ve tema diyaloğunu açar.
@Composable
fun ProfilButonu(onAdDegisti: (String) -> Unit = {}) {
    var acik by remember { mutableStateOf(false) }
    TextButton(onClick = { acik = true }) { Text("Profil") }
    if (acik) ProfilDiyalogu(onKapat = { acik = false }, onAdDegisti = onAdDegisti)
} // ProfilButonu: dört panelde aynı şekilde kullanılır.

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfilDiyalogu(onKapat: () -> Unit, onAdDegisti: (String) -> Unit) {
    val context = LocalContext.current
    val kapsam = rememberCoroutineScope()
    val repository = remember { AuthRepository() }
    var yukleniyor by remember { mutableStateOf(true) }
    var ad by remember { mutableStateOf("") }
    var telefon by remember { mutableStateOf("") }
    var bilgi by remember { mutableStateOf("") }
    var hata by remember { mutableStateOf("") }
    var ust by remember { mutableStateOf("") } // E-posta • rol satırı.

    LaunchedEffect(Unit) {
        repository.mevcutKullanici()?.let {
            ad = it.name
            telefon = it.phone
            ust = listOf(it.email, it.role.rolEtiketi).filter { s -> s.isNotBlank() }.joinToString(" • ")
        }
        yukleniyor = false
    } // Diyalog açılınca güncel profil okunur.

    AlertDialog(
        onDismissRequest = onKapat,
        title = { Text("Profil ve ayarlar") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (ust.isNotBlank()) {
                    Text(ust, style = MaterialTheme.typography.bodySmall)
                }
                OutlinedTextField(
                    value = ad,
                    onValueChange = { ad = it.take(Guvenlik.MAKS_AD_UZUNLUGU) },
                    label = { Text("Ad soyad") },
                    singleLine = true,
                    enabled = !yukleniyor,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = telefon,
                    onValueChange = { yeni -> telefon = yeni.filter { it.isDigit() }.take(11) },
                    label = { Text("Telefon (05XXXXXXXXX)") },
                    singleLine = true,
                    enabled = !yukleniyor,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Telefonunuz yalnızca size atanan görevliyle paylaşılır.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ) // Veri minimizasyonu: numaranın kimle paylaşıldığı açıkça yazılır.

                Text("Tema", style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TemaModu.entries.forEach { mod ->
                        FilterChip(
                            selected = TemaTercihi.mod == mod,
                            onClick = { TemaTercihi.degistir(context, mod) },
                            label = { Text(mod.etiket) }
                        )
                    }
                } // Tema seçimi anında uygulanır ve cihazda saklanır.

                if (hata.isNotBlank()) Text(hata, color = MaterialTheme.colorScheme.error)
                if (bilgi.isNotBlank()) Text(bilgi, color = MaterialTheme.colorScheme.primary)
            }
        },
        confirmButton = {
            Button(
                enabled = !yukleniyor,
                onClick = {
                    val temizAd = Guvenlik.metniTemizle(ad)
                    hata = ""
                    bilgi = ""
                    when {
                        !Guvenlik.metinGecerliMi(temizAd, Guvenlik.MAKS_AD_UZUNLUGU) ->
                            hata = "Ad soyad girin."
                        telefon.isNotEmpty() && !Guvenlik.telefonGecerliMi(telefon) ->
                            hata = "Telefonu 05XXXXXXXXX biçiminde girin."
                        else -> {
                            yukleniyor = true
                            kapsam.launch {
                                repository.profilGuncelle(temizAd, telefon)
                                    .onSuccess {
                                        bilgi = "Profil kaydedildi."
                                        onAdDegisti(temizAd) // Panel selamlaması hemen güncellenir.
                                    }
                                    .onFailure { hata = it.message ?: "Profil kaydedilemedi." }
                                yukleniyor = false
                            }
                        }
                    }
                }
            ) { Text("Kaydet") }
        },
        dismissButton = { TextButton(onClick = onKapat) { Text("Kapat") } }
    )
} // ProfilDiyalogu: ad/telefon düzenleme ve tema seçimini tek yerde toplar.
