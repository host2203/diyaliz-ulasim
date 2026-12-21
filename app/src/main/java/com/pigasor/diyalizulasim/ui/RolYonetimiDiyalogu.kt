package com.pigasor.diyalizulasim.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pigasor.diyalizulasim.model.AppUser
import com.pigasor.diyalizulasim.model.Personnel
import com.pigasor.diyalizulasim.model.UserRole
import com.pigasor.diyalizulasim.model.rolEtiketi

// Koordinatörün kullanıcı rollerini seçenekli olarak değiştirdiği diyalog.
@Composable
fun RolYonetimiDiyalogu(
    kullanicilar: List<AppUser>,
    personeller: List<Personnel>,
    benimUid: String,
    yukleniyor: Boolean,
    hata: String?,
    onKaydet: (AppUser, UserRole, String) -> Unit,
    onSil: (AppUser) -> Unit,
    onKapat: () -> Unit
) {
    var acikUid by remember { mutableStateOf<String?>(null) }
    var silinecek by remember { mutableStateOf<AppUser?>(null) }
    silinecek?.let { k ->
        SilmeOnayDiyalogu(
            neSilinecek = "${k.name.ifBlank { "Kullanıcı" }} profili",
            onOnayla = {
                onSil(k)
                silinecek = null
                acikUid = null
            },
            onVazgec = { silinecek = null }
        )
    } // Kullanıcı silme onayı.
    AlertDialog(
        onDismissRequest = onKapat,
        title = { Text("Kullanıcılar ve roller") },
        text = {
            Column {
                Text(
                    text = "Bir kullanıcıya dokunup rolünü seçin. Kişi yeniden giriş yapınca yeni paneli açılır.",
                    style = MaterialTheme.typography.bodySmall
                )
                hata?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                } // Kayıt veya yükleme hatası.
                if (kullanicilar.isEmpty()) {
                    Text("Kullanıcılar yükleniyor...", modifier = Modifier.padding(top = 12.dp))
                }
                LazyColumn(modifier = Modifier.heightIn(max = 460.dp)) {
                    items(kullanicilar, key = { it.uid }) { kullanici ->
                        KullaniciSatiri(
                            kullanici = kullanici,
                            personeller = personeller,
                            kullanicilar = kullanicilar,
                            kendisi = kullanici.uid == benimUid,
                            acik = acikUid == kullanici.uid,
                            yukleniyor = yukleniyor,
                            onDokun = { acikUid = if (acikUid == kullanici.uid) null else kullanici.uid },
                            onKaydet = { rol, personelId -> onKaydet(kullanici, rol, personelId) },
                            onSil = { silinecek = kullanici }
                        )
                        HorizontalDivider()
                    }
                } // Kullanıcı listesi.
            }
        },
        confirmButton = { TextButton(onClick = onKapat) { Text("Kapat") } }
    )
} // RolYonetimiDiyalogu: rol alanını elle yazma yerine dört seçenekle günceller.

// Tek kullanıcı satırı; açılınca rol ve (görevliyse) personel seçimi gösterir.
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun KullaniciSatiri(
    kullanici: AppUser,
    personeller: List<Personnel>,
    kullanicilar: List<AppUser>,
    kendisi: Boolean,
    acik: Boolean,
    yukleniyor: Boolean,
    onDokun: () -> Unit,
    onKaydet: (UserRole, String) -> Unit,
    onSil: () -> Unit
) {
    var rol by remember(kullanici.uid, kullanici.role) { mutableStateOf(kullanici.role) }
    var personelId by remember(kullanici.uid, kullanici.personnelId) { mutableStateOf(kullanici.personnelId) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !kendisi, onClick = onDokun)
            .padding(vertical = 10.dp)
    ) {
        Text(kullanici.name.ifBlank { "(adsız)" }, style = MaterialTheme.typography.titleSmall)
        Text(
            text = "${kullanici.email.ifBlank { kullanici.phone }} • ${kullanici.role.rolEtiketi}" +
                if (kendisi) " (siz)" else "",
            style = MaterialTheme.typography.bodySmall
        )
        if (acik && !kendisi) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                UserRole.entries.forEach { secenek ->
                    FilterChip(
                        selected = rol == secenek,
                        onClick = { rol = secenek },
                        label = { Text(secenek.rolEtiketi) }
                    )
                }
            } // Dört rol seçeneği.
            if (rol == UserRole.DRIVER) {
                Text("Bağlanacak personel kaydı", style = MaterialTheme.typography.labelMedium)
                if (personeller.isEmpty()) {
                    Text(
                        "Önce \"Araç/personel\" bölümünden personel ekleyin.",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    personeller.forEach { personel ->
                        val bagliHesap = kullanicilar.find {
                            it.uid == personel.driverUid && it.uid != kullanici.uid
                        } // Bu personel başka bir hesaba bağlıysa seçerken görünsün.
                        FilterChip(
                            selected = personelId == personel.id,
                            onClick = { personelId = personel.id },
                            label = {
                                Text(personel.name + (bagliHesap?.let { " (bağlı: ${it.name})" } ?: ""))
                            }
                        )
                    }
                } // Görevlinin göreceği işler bu personel kaydına atananlardır.
            }
            Button(
                onClick = { onKaydet(rol, personelId) },
                enabled = !yukleniyor && (rol != kullanici.role || personelId != kullanici.personnelId),
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Text(if (yukleniyor) "Kaydediliyor..." else "Kaydet")
            }
            TextButton(onClick = onSil, enabled = !yukleniyor) {
                Text("Kullanıcıyı sil", color = MaterialTheme.colorScheme.error)
            } // Profili siler; kişi yeniden girerse yeni hasta profili oluşur.
        }
    }
} // KullaniciSatiri: kendi satırında düzenleme kapalıdır (koordinatör kendini kilitlemesin).
