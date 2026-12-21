package com.pigasor.diyalizulasim.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

// Telefon uygulamasını numara yazılı olarak açar; arama izni gerekmez (ACTION_DIAL).
fun telefonuAra(context: Context, numara: String) {
    harichiAc(context, Intent(Intent.ACTION_DIAL, Uri.parse("tel:${numara.filter { it.isDigit() || it == '+' }}")))
} // telefonuAra: kullanıcı aramayı telefon uygulamasında kendisi başlatır.

// Harita uygulamasında hedefe doğrudan yol tarifi menüsünü açar; koordinat yoksa adresle arar.
fun yolTarifiAc(context: Context, lat: Double, lng: Double, adres: String) {
    val hedef = if (lat != 0.0 || lng != 0.0) "$lat,$lng" else Uri.encode(adres)
    val url = "https://www.google.com/maps/dir/?api=1&travelmode=driving&destination=$hedef"
    harichiAc(context, Intent(Intent.ACTION_VIEW, Uri.parse(url)))
} // yolTarifiAc: "geo:" yalnızca konumu gösterdiği için Maps yön tarifi bağlantısı kullanılır.

// Durakları sırayla içeren Google Maps yol tarifini açar (koordinatı olan duraklar).
// shortcut: en fazla 9 ara durak (Maps URL sınırı); daha uzun rotada fazlası atlanır.
fun rotaAc(context: Context, duraklar: List<Pair<Double, Double>>) {
    val gecerli = duraklar.filter { it.first != 0.0 || it.second != 0.0 }
    if (gecerli.isEmpty()) {
        Toast.makeText(context, "Rotada konumu bilinen durak yok.", Toast.LENGTH_SHORT).show()
        return
    }
    val hedef = gecerli.last().let { "${it.first},${it.second}" }
    val ara = gecerli.dropLast(1).take(9).joinToString("|") { "${it.first},${it.second}" }
    val url = "https://www.google.com/maps/dir/?api=1&travelmode=driving&destination=$hedef" +
        if (ara.isNotEmpty()) "&waypoints=${Uri.encode(ara)}" else ""
    harichiAc(context, Intent(Intent.ACTION_VIEW, Uri.parse(url)))
} // rotaAc: günlük rotayı tek dokunuşla navigasyona aktarır.

private fun harichiAc(context: Context, intent: Intent) {
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "Bu işlem için uygun uygulama bulunamadı.", Toast.LENGTH_SHORT).show()
    }
} // harichiAc: uygun uygulama yoksa çökmeden kullanıcıyı bilgilendirir.
