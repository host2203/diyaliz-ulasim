package com.pigasor.diyalizulasim.ui

import android.annotation.SuppressLint
import android.view.ViewOutlineProvider
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.draw.clipToBounds
import androidx.core.location.LocationManagerCompat
import com.pigasor.diyalizulasim.data.TersAdres
import com.pigasor.diyalizulasim.model.DiyalizMerkezi
import org.osmdroid.views.overlay.Marker
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.toggleable
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.preference.PreferenceManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pigasor.diyalizulasim.data.Kapasite
import com.pigasor.diyalizulasim.data.OpenStreetMapRepository
import com.pigasor.diyalizulasim.data.YerVerisi
import com.pigasor.diyalizulasim.model.OncelikKategorisi
import com.pigasor.diyalizulasim.model.oncelikEtiketi
import com.pigasor.diyalizulasim.security.Guvenlik
import com.pigasor.diyalizulasim.viewmodel.TalepFormuViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.osmdroid.config.Configuration as OsmConfiguration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay

// Türkçe büyük/küçük harf karşılaştırması için.
private val TR = java.util.Locale("tr", "TR")

// İki yer adını Türkçe harf kurallarıyla büyük/küçük harf duyarsız karşılaştırır.
private fun ayniAd(a: String, b: String): Boolean = a.trim().lowercase(TR) == b.trim().lowercase(TR)

// Refakatçinin hasta ile yakınlık derecesi seçenekleri.
internal val YAKINLIK_SECENEKLERI = listOf("Eş", "Çocuk", "Ebeveyn", "Kardeş", "Diğer")

@Composable
fun TalepFormuEkrani(
    onGeri: () -> Unit,
    onKaydedildi: () -> Unit
) {
    var tarihRakam by rememberSaveable { mutableStateOf("") }
    var saatRakam by rememberSaveable { mutableStateOf("") }
    var seansSuresiMetni by rememberSaveable { mutableStateOf("240") }
    var secilenIl by rememberSaveable { mutableStateOf<String?>(null) }
    var secilenIlce by rememberSaveable { mutableStateOf<String?>(null) }
    var secilenMerkez by rememberSaveable { mutableStateOf<String?>(null) }
    var adres by rememberSaveable { mutableStateOf("") }
    var adresEnlem by rememberSaveable { mutableStateOf(0.0) }
    var adresBoylam by rememberSaveable { mutableStateOf(0.0) }
    var haritaAcik by remember { mutableStateOf(false) }
    var gidisDonus by rememberSaveable { mutableStateOf(true) }
    var refakat by rememberSaveable { mutableStateOf(false) }
    var refakatciAd by rememberSaveable { mutableStateOf("") }
    var refakatciTelefon by rememberSaveable { mutableStateOf("") }
    var refakatciYakinlik by rememberSaveable { mutableStateOf<String?>(null) }
    var tekerlekli by rememberSaveable { mutableStateOf(false) }
    var oncelikAdi by rememberSaveable { mutableStateOf(OncelikKategorisi.NONE.name) }
    var not by rememberSaveable { mutableStateOf("") }
    var mesaj by rememberSaveable { mutableStateOf("") }
    val oncelik = OncelikKategorisi.valueOf(oncelikAdi)

    val formViewModel: TalepFormuViewModel = viewModel()
    val durum by formViewModel.durum.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val iller = remember(context) { YerVerisi.illeriYukle(context) }
    val ilceler = iller.firstOrNull { it.il == secilenIl }?.ilceler.orEmpty()
    val hastaneler = remember(context) { YerVerisi.hastaneleriYukle(context) }
    // Kapasitesi tanımlı merkezler (Firestore/demo) önce gelir; ardından Türkiye'deki tüm hastaneler.
    val tumMerkezler = remember(durum.merkezler, hastaneler) {
        (durum.merkezler + hastaneler).distinctBy { it.ad.lowercase(TR) }
    }
    val secilenMerkezVerisi = tumMerkezler.firstOrNull { it.ad == secilenMerkez }
    val merkezAdi = secilenMerkez.orEmpty()
    val merkezKapasitesi = durum.merkezler
        .firstOrNull { it.ad == merkezAdi }
        ?.kapasitePerSeans ?: 0
    val isoTarih = Guvenlik.tarihRakamdanIso(tarihRakam)
    val gorunenSaat = Guvenlik.saatRakamdanGorunen(saatRakam)
    val tarihHatasi = if (tarihRakam.length == 8) Guvenlik.tarihHataMesaji(tarihRakam) else null
    val saatHatasi = if (saatRakam.length == 4) Guvenlik.saatHataMesaji(saatRakam) else null
    val seansSuresi = seansSuresiMetni.toIntOrNull()
    val seansSuresiGecerli = seansSuresi != null && Guvenlik.seansSuresiGecerliMi(seansSuresi)
    val gecmisZaman = tarihHatasi == null && saatHatasi == null &&
        tarihRakam.length == 8 && saatRakam.length == 4 &&
        !Guvenlik.tarihSaatGelecekteMi(tarihRakam, saatRakam)

    LaunchedEffect(durum.basarili) {
        if (durum.basarili) {
            onKaydedildi()
            formViewModel.basariTuketildi()
        }
    } // LaunchedEffect: kayıt başarılı olunca hasta paneli ekranına geri döner.

    LaunchedEffect(isoTarih, gorunenSaat, merkezAdi, merkezKapasitesi) {
        formViewModel.kapasiteKontrolEt(
            merkezAdi = merkezAdi,
            kapasite = merkezKapasitesi,
            tarihIso = isoTarih.orEmpty(),
            saat = gorunenSaat.orEmpty()
        )
    } // LaunchedEffect: merkez/tarih/saat değiştikçe doluluk özetini günceller.

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Yeni Ulaşım Talebi",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            ) // Form başlığı.
            TextButton(onClick = onGeri, enabled = !durum.yukleniyor) {
                Text("Geri")
            } // Geri düğmesi: kaydetmeden hasta paneline döner.
        } // Üst satır.

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = tarihRakam,
            onValueChange = { yeni -> tarihRakam = yeni.filter { it.isDigit() }.take(8) },
            label = { Text("Seans tarihi (gün ay yıl)") },
            placeholder = { Text("05.11.2026") },
            singleLine = true,
            visualTransformation = TarihGorselDonusturucu(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        ) // Tarih alanı: kullanıcı bitişik 8 rakam yazar, ekranda otomatik GG.AA.YYYY görünür.

        val cokIleri = isoTarih != null && tarihHatasi == null && Guvenlik.tarihCokIleriMi(isoTarih)
        if (tarihHatasi != null || cokIleri) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = tarihHatasi ?: "Seans tarihi en fazla 1 yıl sonrası olabilir.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        } // Tarih hatası: geçersiz gün/ay bilgisini açıklar.

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = saatRakam,
            onValueChange = { yeni -> saatRakam = yeni.filter { it.isDigit() }.take(4) },
            label = { Text("Seans saati") },
            placeholder = { Text("09:30") },
            singleLine = true,
            visualTransformation = SaatGorselDonusturucu(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        ) // Saat alanı: kullanıcı 4 rakam yazar, ekranda otomatik SS:DD görünür.

        if (saatHatasi != null) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = saatHatasi,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        } // Saat hatası: geçersiz saat/dakika bilgisini açıklar.

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = seansSuresiMetni,
            onValueChange = { yeni ->
                seansSuresiMetni = yeni.filter { it.isDigit() }.take(3)
            },
            label = { Text("Tahmini seans süresi (dakika)") },
            supportingText = {
                Text(
                    if (seansSuresi != null && !seansSuresiGecerli) {
                        "${Guvenlik.MIN_SEANS_DAKIKA}-${Guvenlik.MAKS_SEANS_DAKIKA} dakika girin."
                    } else {
                        "Varsayılan 240 dk; dönüş planı bu süreye göre hesaplanır."
                    }
                )
            },
            isError = seansSuresiMetni.isNotBlank() && !seansSuresiGecerli,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        ) // Seans süresi: dönüş planının otomatik hesaplanmasında kullanılır.

        if (seansSuresiMetni.isNotBlank() && !seansSuresiGecerli) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Seans süresi ${Guvenlik.MIN_SEANS_DAKIKA}-" +
                    "${Guvenlik.MAKS_SEANS_DAKIKA} dakika arasında olmalı.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        } // Seans süresi hatası.

        if (gecmisZaman) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Geçmiş bir tarih/saat girdiniz. Gelecekteki bir seans seçin.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        } // Geçmiş zaman uyarısı: kullanıcıyı kaydetmeden önce uyarır.

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = adres,
            onValueChange = { adres = it },
            label = { Text("Alınacağı adres") },
            modifier = Modifier.fillMaxWidth()
        ) // Adres alanı: elle girilebilir veya haritadan seçilebilir.

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = { haritaAcik = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Haritadan adres seç")
        } // Harita: seçilen nokta Nominatim ile adrese çevrilir.

        if (adresEnlem != 0.0 || adresBoylam != 0.0) {
            Text(
                text = "Seçilen konum: %.5f, %.5f".format(adresEnlem, adresBoylam),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(16.dp))

        SecimMenusu(
            etiket = "İl",
            secilen = secilenIl,
            secenekler = iller.map { it.il },
            onSecim = { secilen ->
                secilenIl = secilen
                secilenIlce = null
            }
        ) // İl menüsü: haritadan adres seçilince otomatik dolar; elle de değiştirilebilir.

        Spacer(Modifier.height(12.dp))

        SecimMenusu(
            etiket = "İlçe",
            secilen = secilenIlce,
            secenekler = ilceler,
            onSecim = { secilenIlce = it },
            enabled = secilenIl != null
        ) // İlçe menüsü: seçilen ile bağlı ilçeleri gösterir.

        Spacer(Modifier.height(12.dp))

        MerkezSecici(
            secilen = secilenMerkez,
            merkezler = tumMerkezler,
            enlem = adresEnlem,
            boylam = adresBoylam,
            onSecim = { secilenMerkez = it }
        ) // Hastane/merkez: aranabilir liste; elle yazılmaz.

        if (merkezAdi.isNotBlank() && merkezKapasitesi > 0) {
            Spacer(Modifier.height(8.dp))
            val slot = durum.kapasiteDurumu
            when {
                durum.kapasiteKontrolEdiliyor -> Text(
                    text = "Doluluk kontrol ediliyor...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                slot != null -> Text(
                    text = "Bu seans: ${slot.dolu}/${slot.kapasite} dolu • " +
                        if (slot.doluMu) "DOLU" else "${slot.kalan} yer var",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (slot.doluMu) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                )
                durum.kapasiteHatasi != null -> Text(
                    text = "Doluluk kontrolü: ${durum.kapasiteHatasi}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            if ((slot?.doluMu == true || durum.slotDolu) && durum.alternatifler.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Bu seans dolu. En yakın uygun seanslar:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.height(4.dp))
                durum.alternatifler.forEach { oneri ->
                    OutlinedButton(
                        onClick = {
                            Kapasite.tarihIsoDanRakam(oneri.tarih)?.let { tarihRakam = it }
                            Kapasite.saatDanRakam(oneri.saat)?.let { saatRakam = it }
                            formViewModel.hataTemizle()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "${Guvenlik.tarihIsoDanTurkce(oneri.tarih)} ${oneri.saat} • " +
                                "${oneri.seans.etiket} • ${oneri.kalan} yer"
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                }
            }
        } else if (merkezAdi.isNotBlank() && durum.merkezler.any { it.ad == merkezAdi }) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Bu merkez için kapasite tanımlı değil; doluluk kontrolü yapılmıyor.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } // Kapasite özeti ve dolu seans alternatifleri.

        Spacer(Modifier.height(12.dp))

        AyarSatiri(
            etiket = "Gidiş-dönüş gerekli",
            secili = gidisDonus,
            onDegisim = { gidisDonus = it }
        ) // Gidiş-dönüş ihtiyacı.

        AyarSatiri(
            etiket = "Refakatçi gerekli",
            secili = refakat,
            onDegisim = { refakat = it }
        ) // Refakatçi ihtiyacı; araç kapasitesi kontrolünde kullanılacak.
        Text(
            text = "Hastaya yolculukta eşlik edecek kişi. Araçta yer ayrılır (kapasite kontrolü) " +
                "ve görevli gerektiğinde refakatçiyi arayabilir.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        ) // Refakatçi seçeneğinin ne işe yaradığını açıklar.

        if (refakat) {
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = refakatciAd,
                onValueChange = { refakatciAd = it.take(Guvenlik.MAKS_AD_UZUNLUGU) },
                label = { Text("Refakatçi adı soyadı") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            ) // Refakatçi adı: görevlinin kiminle muhatap olacağını bilmesini sağlar.
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = refakatciTelefon,
                onValueChange = { yeni -> refakatciTelefon = yeni.filter { it.isDigit() }.take(11) },
                label = { Text("Refakatçi telefonu") },
                placeholder = { Text("05XXXXXXXXX") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            ) // Telefon: yalnızca rakam kabul eder; görevli acil durumda ulaşabilsin diye alınır.
            Spacer(Modifier.height(8.dp))
            SecimMenusu(
                etiket = "Yakınlık derecesi",
                secilen = refakatciYakinlik,
                secenekler = YAKINLIK_SECENEKLERI,
                onSecim = { refakatciYakinlik = it }
            ) // Yakınlık: refakatçinin hasta ile ilişkisini kaydeder.
        } // Refakatçi gerekiyorsa iletişim bilgileri zorunlu alan olarak gösterilir.

        AyarSatiri(
            etiket = "Tekerlekli sandalye gerekli",
            secili = tekerlekli,
            onDegisim = { tekerlekli = it }
        ) // Erişilebilirlik ihtiyacı; uygun araç kontrolünde kullanılacak.

        Spacer(Modifier.height(12.dp))

        SecimMenusu(
            etiket = "Ulaşım önceliği (doğrulama gerektirir)",
            secilen = oncelik.oncelikEtiketi,
            secenekler = OncelikKategorisi.values().map { it.oncelikEtiketi },
            onSecim = { secilen ->
                oncelikAdi = OncelikKategorisi.values()
                    .first { it.oncelikEtiketi == secilen }.name
            }
        ) // Öncelik seçimi: tanı değil, ulaşım ihtiyacı kategorisi toplanır.
        Text(
            text = "Öncelik, koordinatör resmi belgeyi kontrol edip doğruladıktan sonra geçerli olur. Belge veya tanı bilgisi uygulamaya yüklenmez.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        ) // Bilgilendirme: önceliğin kendiliğinden verilmediğini açıklar.

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = not,
            onValueChange = { not = it },
            label = { Text("Not (isteğe bağlı)") },
            modifier = Modifier.fillMaxWidth()
        ) // Not alanı: ek ulaşım bilgisi için isteğe bağlı.

        Spacer(Modifier.height(16.dp))

        val gorunenMesaj = durum.hata ?: mesaj
        if (gorunenMesaj.isNotEmpty()) {
            Text(
                text = gorunenMesaj,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(8.dp))
        } // Hata veya doğrulama mesajı gösterilir.

        if (durum.yukleniyor) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            Button(
                onClick = {
                    val temizAdres = Guvenlik.metniTemizle(adres)
                    val temizNot = Guvenlik.metniTemizle(not)
                    val temizRefakatciAd = Guvenlik.metniTemizle(refakatciAd)
                    val temizRefakatciTelefon = refakatciTelefon.filter { it.isDigit() }
                    mesaj = ""
                    formViewModel.hataTemizle()
                    when {
                        secilenIl == null ->
                            mesaj = "İl seçin."
                        secilenIlce == null ->
                            mesaj = "İlçe seçin."
                        tarihHatasi != null ->
                            mesaj = tarihHatasi
                        saatHatasi != null ->
                            mesaj = saatHatasi
                        isoTarih == null ->
                            mesaj = "Tarihi 8 rakam olarak girin (GGAAYYYY)."
                        Guvenlik.tarihCokIleriMi(isoTarih) ->
                            mesaj = "Seans tarihi en fazla 1 yıl sonrası olabilir."
                        gorunenSaat == null ->
                            mesaj = "Saati 4 rakam olarak girin (SSDD)."
                        !seansSuresiGecerli ->
                            mesaj = "Seans süresini ${Guvenlik.MIN_SEANS_DAKIKA}-" +
                                "${Guvenlik.MAKS_SEANS_DAKIKA} dakika arasında girin."
                        !Guvenlik.tarihSaatGelecekteMi(tarihRakam, saatRakam) ->
                            mesaj = "Geçmiş bir tarih/saat için talep oluşturamazsınız."
                        !Guvenlik.metinGecerliMi(merkezAdi, Guvenlik.MAKS_MERKEZ_UZUNLUGU) ->
                            mesaj = "Hastaneyi / diyaliz merkezini listeden seçin."
                        !Guvenlik.metinGecerliMi(temizAdres, Guvenlik.MAKS_ADRES_UZUNLUGU) ->
                            mesaj = "Alınacağı adresi girin."
                        refakat && !Guvenlik.metinGecerliMi(
                            temizRefakatciAd,
                            Guvenlik.MAKS_AD_UZUNLUGU
                        ) ->
                            mesaj = "Refakatçi adını ve soyadını girin."
                        refakat && !Guvenlik.telefonGecerliMi(temizRefakatciTelefon) ->
                            mesaj = "Refakatçi telefonunu 05XXXXXXXXX biçiminde girin."
                        refakat && refakatciYakinlik == null ->
                            mesaj = "Refakatçinin yakınlık derecesini seçin."
                        temizNot.length > Guvenlik.MAKS_NOT_UZUNLUGU ->
                            mesaj = "Not en fazla ${Guvenlik.MAKS_NOT_UZUNLUGU} karakter olabilir."
                        else -> formViewModel.kaydet(
                            tarih = isoTarih,
                            saat = gorunenSaat,
                            seansSuresiDakika = seansSuresi ?: Guvenlik.VARSAYILAN_SEANS_DAKIKA,
                            merkez = merkezAdi,
                            merkezKapasitesi = merkezKapasitesi,
                            merkezEnlem = secilenMerkezVerisi?.enlem ?: 0.0,
                            merkezBoylam = secilenMerkezVerisi?.boylam ?: 0.0,
                            adres = temizAdres,
                            adresEnlem = adresEnlem,
                            adresBoylam = adresBoylam,
                            gidisDonus = gidisDonus,
                            refakat = refakat,
                            refakatciAd = temizRefakatciAd,
                            refakatciTelefon = temizRefakatciTelefon,
                            refakatciYakinlik = refakatciYakinlik.orEmpty(),
                            tekerlekli = tekerlekli,
                            oncelik = oncelik,
                            not = temizNot
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Talebi Kaydet")
            } // Kaydet düğmesi: seçimleri ve girişleri doğrular, ardından Firestore'a yazar.
        } // Yükleme sırasında düğme yerine ilerleme göstergesi gösterilir.
    } // Form düzeni.

    if (haritaAcik) {
        val baslangicEnlem = when {
            adresEnlem != 0.0 -> adresEnlem
            (secilenMerkezVerisi?.enlem ?: 0.0) != 0.0 -> secilenMerkezVerisi?.enlem ?: 39.933
            else -> 39.933
        }
        val baslangicBoylam = when {
            adresBoylam != 0.0 -> adresBoylam
            (secilenMerkezVerisi?.boylam ?: 0.0) != 0.0 -> secilenMerkezVerisi?.boylam ?: 32.858
            else -> 32.858
        }
        HaritaSecDiyalogu(
            baslangicEnlem = baslangicEnlem,
            baslangicBoylam = baslangicBoylam,
            il = secilenIl.orEmpty(),
            ilce = secilenIlce.orEmpty(),
            ilIlceyeOdaklan = adresEnlem == 0.0 &&
                adresBoylam == 0.0 &&
                (secilenMerkezVerisi?.enlem ?: 0.0) == 0.0 &&
                secilenIl != null &&
                secilenIlce != null,
            baslangicSecili = adresEnlem != 0.0 || adresBoylam != 0.0,
            onAdresSec = { secilenAdres, enlem, boylam ->
                adres = secilenAdres
                adresEnlem = enlem
                adresBoylam = boylam
                haritaAcik = false
            },
            onIlIlce = { ilAdaylari, ilceAdaylari ->
                // Haritadaki noktanın il/ilçesi menülerdeki adlarla eşleştirilir.
                val il = iller.firstOrNull { veri -> ilAdaylari.any { ayniAd(it, veri.il) } }
                if (il != null) {
                    secilenIl = il.il
                    secilenIlce = ilceAdaylari.firstNotNullOfOrNull { aday ->
                        il.ilceler.firstOrNull { ayniAd(aday, it) }
                    } ?: il.ilceler.firstOrNull { ayniAd(it, "Merkez") }
                }
            },
            onKapat = { haritaAcik = false }
        )
    } // Harita seçimi: adres ve koordinatları forma taşır.
} // TalepFormuEkrani: il/ilçe/merkez seçimli ve otomatik biçimli talep formunu gösterir.

@Composable
private fun SecimMenusu(
    etiket: String,
    secilen: String?,
    secenekler: List<String>,
    onSecim: (String) -> Unit,
    enabled: Boolean = true
) {
    var acik by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = etiket, style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(4.dp))
        OutlinedButton(
            onClick = { acik = true },
            enabled = enabled && secenekler.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = secilen ?: "Seçiniz")
        } // Seçim düğmesi: mevcut seçimi gösterir ve menüyü açar.
        DropdownMenu(expanded = acik, onDismissRequest = { acik = false }) {
            secenekler.forEach { secenek ->
                DropdownMenuItem(
                    text = { Text(secenek) },
                    onClick = {
                        onSecim(secenek)
                        acik = false
                    }
                ) // Menü öğesi: seçilen değeri üst bileşene iletir ve menüyü kapatır.
            }
        } // DropdownMenu: il/ilçe/merkez seçeneklerini kaydırılabilir liste olarak gösterir.
    } // Seçim alanı.
} // SecimMenusu: il, ilçe ve merkez için tekrar kullanılabilir açılır seçim bileşeni.

@Composable
private fun AyarSatiri(
    etiket: String,
    secili: Boolean,
    onDegisim: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = secili, role = Role.Switch, onValueChange = onDegisim)
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = etiket, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = secili, onCheckedChange = null) // Satırın tamamı dokunmayı alır.
    } // Ayar satırı: metin ile anahtarı yan yana gösterir.
} // AyarSatiri: refakat/tekerlekli sandalye gibi ikili seçenekleri gösterir.

// Türkiye'deki hastaneler ve kapasitesi tanımlı merkezler arasında arama yaparak seçim yaptırır.
// Adres konumu biliniyorsa en yakın hastaneler önce listelenir.
@Composable
private fun MerkezSecici(
    secilen: String?,
    merkezler: List<DiyalizMerkezi>,
    enlem: Double,
    boylam: Double,
    onSecim: (String) -> Unit
) {
    var acik by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Hastane / diyaliz merkezi", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(4.dp))
        OutlinedButton(onClick = { acik = true }, modifier = Modifier.fillMaxWidth()) {
            Text(text = secilen ?: "Listeden seçin")
        }
    }
    if (!acik) return

    var arama by remember { mutableStateOf("") }
    val konumVar = enlem != 0.0 || boylam != 0.0
    val sonuclar = remember(arama, merkezler, enlem, boylam) {
        val sorgu = arama.trim().lowercase(TR)
        merkezler
            .filter {
                sorgu.isEmpty() || it.ad.lowercase(TR).contains(sorgu) ||
                    it.il.lowercase(TR).contains(sorgu) || it.ilce.lowercase(TR).contains(sorgu)
            }
            .let { liste ->
                if (konumVar) {
                    liste.sortedBy { mesafeKm(enlem, boylam, it.enlem, it.boylam) }
                } else {
                    liste.sortedBy { it.ad.lowercase(TR) }
                }
            }
            .take(200) // shortcut: ilk 200 sonuç gösterilir; arama daraltılarak diğerlerine ulaşılır.
    }
    AlertDialog(
        onDismissRequest = { acik = false },
        title = { Text("Hastane seçin") },
        text = {
            Column {
                OutlinedTextField(
                    value = arama,
                    onValueChange = { arama = it },
                    label = { Text("Ara (hastane, il, ilçe)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                ) // Yalnızca arama yazılır; merkez adı elle girilmez.
                Text(
                    text = if (konumVar) "Adresinize en yakın olanlar önce." else
                        "Haritadan adres seçerseniz en yakınlar önce gelir.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                LazyColumn(modifier = Modifier.heightIn(max = 400.dp)) {
                    items(sonuclar, key = { it.ad }) { merkez ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSecim(merkez.ad)
                                    acik = false
                                }
                                .padding(vertical = 8.dp)
                        ) {
                            Text(merkez.ad, style = MaterialTheme.typography.bodyMedium)
                            val ayrinti = buildList {
                                listOf(merkez.ilce, merkez.il).filter { it.isNotBlank() }
                                    .joinToString(", ").takeIf { it.isNotBlank() }?.let(::add)
                                if (konumVar && (merkez.enlem != 0.0 || merkez.boylam != 0.0)) {
                                    add("%.1f km".format(mesafeKm(enlem, boylam, merkez.enlem, merkez.boylam)))
                                }
                                if (merkez.kapasitePerSeans > 0) add("kapasite ${merkez.kapasitePerSeans}/seans")
                            }.joinToString(" • ")
                            if (ayrinti.isNotBlank()) {
                                Text(
                                    ayrinti,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        HorizontalDivider()
                    }
                }
                if (sonuclar.isEmpty()) {
                    Text("Sonuç yok.", style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = { TextButton(onClick = { acik = false }) { Text("Kapat") } }
    )
} // MerkezSecici: üstünde arama kutusu olan, elle yazım gerektirmeyen hastane listesi.

// İki koordinat arasındaki kuş uçuşu mesafe (km).
private fun mesafeKm(e1: Double, b1: Double, e2: Double, b2: Double): Double {
    if (e2 == 0.0 && b2 == 0.0) return Double.MAX_VALUE
    val sonuc = FloatArray(1)
    Location.distanceBetween(e1, b1, e2, b2, sonuc)
    return sonuc[0] / 1000.0
} // mesafeKm: hastaneleri adrese yakınlığa göre sıralar.

// OSM haritasından adres ve koordinat seçimini sağlar; seçilen nokta raptiyeyle işaretlenir.
@SuppressLint("MissingPermission")
@Composable
internal fun HaritaSecDiyalogu(
    baslangicEnlem: Double,
    baslangicBoylam: Double,
    il: String,
    ilce: String,
    ilIlceyeOdaklan: Boolean,
    onAdresSec: (String, Double, Double) -> Unit,
    onKapat: () -> Unit,
    baslangicSecili: Boolean = false,
    onIlIlce: (List<String>, List<String>) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    val repo = remember { OpenStreetMapRepository() }
    val scope = rememberCoroutineScope()
    val baslangic = if (baslangicEnlem != 0.0 || baslangicBoylam != 0.0) {
        GeoPoint(baslangicEnlem, baslangicBoylam)
    } else {
        GeoPoint(39.933, 32.858) // Konum yoksa Ankara merkezinden başlar.
    }
    var merkez by remember { mutableStateOf(baslangic) }
    var secilenNokta by remember { mutableStateOf(if (baslangicSecili) baslangic else null) }
    var adres by remember { mutableStateOf("") }
    var adresAdaylari by remember { mutableStateOf<TersAdres?>(null) }
    var yukleniyor by remember { mutableStateOf(false) }
    var konumAraniyor by remember { mutableStateOf(false) }
    var hata by remember { mutableStateOf<String?>(null) }
    val locationManager = remember {
        context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
    }
    var merkezBilgisi by remember {
        mutableStateOf(if (il.isNotBlank() && ilce.isNotBlank()) "$ilce, $il" else "")
    }

    LaunchedEffect(il, ilce, ilIlceyeOdaklan) {
        if (ilIlceyeOdaklan && il.isNotBlank() && ilce.isNotBlank()) {
            repo.konumAra(il, ilce).fold(
                onSuccess = { (enlem, boylam) ->
                    merkez = GeoPoint(enlem, boylam)
                    merkezBilgisi = "$ilce, $il"
                },
                onFailure = {
                    merkezBilgisi = "$ilce, $il merkezi bulunamadı; haritadan seçin."
                }
            )
        }
    } // LaunchedEffect: seçilen il/ilçe merkezini haritanın başlangıcına taşır.

    fun adresGetir(hedef: GeoPoint) {
        scope.launch {
            yukleniyor = true
            hata = null
            repo.adresTersineCevir(hedef.latitude, hedef.longitude).fold(
                onSuccess = {
                    adres = it.adres
                    adresAdaylari = it
                },
                onFailure = {
                    adres = ""
                    adresAdaylari = null
                    hata = it.message
                }
            )
            yukleniyor = false
        }
    } // adresGetir: seçilen koordinatı Nominatim ile adrese ve il/ilçeye çevirir.

    fun noktaSec(nokta: GeoPoint, ortala: Boolean) {
        secilenNokta = nokta
        if (ortala) merkez = nokta
        adresGetir(nokta)
    } // noktaSec: raptiyeyi taşır ve adresi yeniler.

    fun izinVarMi(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
    } // izinVarMi: konum izinlerinden en az biri verilmiş mi?

    fun sonKonum(): Location? {
        if (!izinVarMi()) return null
        return runCatching {
            listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER)
                .mapNotNull { locationManager?.getLastKnownLocation(it) }
                .maxByOrNull { it.time }
        }.getOrNull()
    } // sonKonum: cihazın bildiği en yeni konum.

    // Önbellekte taze konum yoksa cihazdan tek seferlik güncel konum ister (ilk açılışta da çalışır).
    fun guncelKonumIste() {
        val lm = locationManager
        if (lm == null || !izinVarMi()) {
            hata = "Konum alınamadı; haritadan bir noktaya dokunun."
            return
        }
        val bilinen = sonKonum()
        if (bilinen != null && System.currentTimeMillis() - bilinen.time < 2 * 60 * 1000) {
            noktaSec(GeoPoint(bilinen.latitude, bilinen.longitude), ortala = true)
            return
        }
        val saglayici = listOf(LocationManager.NETWORK_PROVIDER, LocationManager.GPS_PROVIDER)
            .firstOrNull { runCatching { lm.isProviderEnabled(it) }.getOrDefault(false) }
        if (saglayici == null) {
            hata = "Telefonun konum servisi kapalı. Açıp tekrar deneyin."
            return
        }
        konumAraniyor = true
        hata = null
        LocationManagerCompat.getCurrentLocation(
            lm,
            saglayici,
            null as android.os.CancellationSignal?,
            ContextCompat.getMainExecutor(context)
        ) { konum ->
            konumAraniyor = false
            val sonuc = konum ?: sonKonum()
            if (sonuc == null) {
                hata = "Konum bulunamadı; haritadan bir noktaya dokunun."
            } else {
                noktaSec(GeoPoint(sonuc.latitude, sonuc.longitude), ortala = true)
            }
        }
    } // guncelKonumIste: getLastKnownLocation boş dönse bile konumu bulur.

    val izinLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { sonuc ->
        if (sonuc.values.any { it }) {
            guncelKonumIste()
        } else {
            hata = "Konum izni verilmedi; haritadan seçebilirsiniz."
        }
    } // izinLauncher: konum izni sonucunu işler.

    fun konumAl() {
        if (!izinVarMi()) {
            izinLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        } else {
            guncelKonumIste()
        }
    } // konumAl: izin varsa güncel konumu bulur, yoksa izin ister.

    AlertDialog(
        onDismissRequest = onKapat,
        title = { Text("Haritadan adres seç") },
        text = {
            Column {
                // clipToBounds + clipToOutline: harita yakınlaştırılırken alttaki yazıların üstüne taşmaz.
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .clipToBounds()
                ) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            OsmConfiguration.getInstance().load(
                                ctx,
                                PreferenceManager.getDefaultSharedPreferences(ctx)
                            )
                            OsmConfiguration.getInstance().userAgentValue = ctx.packageName
                            MapView(ctx).apply {
                                clipToOutline = true
                                outlineProvider = ViewOutlineProvider.BOUNDS
                                setTileSource(TileSourceFactory.MAPNIK)
                                setMultiTouchControls(true)
                                controller.setZoom(15.0)
                                controller.setCenter(merkez)
                                overlays.add(
                                    MapEventsOverlay(
                                        object : MapEventsReceiver {
                                            override fun singleTapConfirmedHelper(p: GeoPoint): Boolean {
                                                noktaSec(p, ortala = false)
                                                return true
                                            }

                                            override fun longPressHelper(p: GeoPoint): Boolean = false
                                        }
                                    )
                                )
                                overlays.add(
                                    Marker(this).apply {
                                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                                        title = "Seçilen konum"
                                        setVisible(false)
                                    }
                                )
                            }
                        },
                        update = { map ->
                            map.controller.animateTo(merkez)
                            val raptiye = map.overlays.filterIsInstance<Marker>().firstOrNull()
                            val nokta = secilenNokta
                            if (raptiye != null) {
                                if (nokta != null) raptiye.position = nokta
                                raptiye.setVisible(nokta != null)
                            }
                            map.invalidate()
                        }
                    )
                }
                if (merkezBilgisi.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Harita konumu: $merkezBilgisi",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = when {
                        konumAraniyor -> "Konumunuz aranıyor..."
                        yukleniyor -> "Adres alınıyor..."
                        adres.isNotBlank() -> adres
                        else -> "Haritada bir noktaya dokunun."
                    },
                    style = MaterialTheme.typography.bodySmall
                )
                if (hata != null) {
                    Text(
                        text = hata.orEmpty(),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Row {
                    TextButton(onClick = { konumAl() }, enabled = !konumAraniyor) {
                        Text("Konumumu bul")
                    }
                    TextButton(
                        onClick = { secilenNokta?.let { adresGetir(it) } },
                        enabled = secilenNokta != null
                    ) {
                        Text("Adresi yenile")
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val nokta = secilenNokta
                    if (adres.isNotBlank() && nokta != null) {
                        adresAdaylari?.let { onIlIlce(it.ilAdaylari, it.ilceAdaylari) }
                        onAdresSec(adres, nokta.latitude, nokta.longitude)
                    }
                },
                enabled = adres.isNotBlank() && secilenNokta != null && !yukleniyor
            ) {
                Text("Bu adresi kullan")
            }
        },
        dismissButton = {
            TextButton(onClick = onKapat) {
                Text("Vazgeç")
            }
        }
    )
} // HaritaSecDiyalogu: OSM haritası, raptiye, güncel konum ve ters geocoding'i tek akışta sunar.
