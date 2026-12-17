package com.pigasor.diyalizulasim.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// Tekrarlayan talep tarihlerini üretir (ör. 4 hafta boyunca Pzt-Çar-Cum).
object Tekrar {

    const val MAKS_HAFTA = 4

    // Haftanın günü kısaltmaları; indeks + 1 = ISO gün numarası (1 = Pazartesi).
    val GUN_KISALTMALARI = listOf("Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz")

    // "YYYY-MM-DD" tarihinin ISO gün numarası (1 = Pazartesi); geçersizse null.
    fun isoGun(tarihIso: String): Int? {
        val tarih = runCatching { bicim().parse(tarihIso) }.getOrNull() ?: return null
        val takvim = Calendar.getInstance().apply { time = tarih }
        return (takvim.get(Calendar.DAY_OF_WEEK) + 5) % 7 + 1
    }

    // Başlangıç tarihinin günü her zaman seçili sayılır (ör. Pzt başlayan Pzt-Çar-Cum her hafta Pzt'yi içerir).
    fun tarihler(baslangicIso: String, isoGunler: Set<Int>, hafta: Int): List<String> {
        val bicim = bicim()
        val baslangic = runCatching { bicim.parse(baslangicIso) }.getOrNull() ?: return emptyList()
        val gunler = isoGunler + (isoGun(baslangicIso) ?: return emptyList())
        val takvim = Calendar.getInstance().apply { time = baslangic }
        val gunSayisi = hafta.coerceIn(1, MAKS_HAFTA) * 7
        return (0 until gunSayisi).mapNotNull {
            val gun = (takvim.get(Calendar.DAY_OF_WEEK) + 5) % 7 + 1
            val tarih = bicim.format(takvim.time)
            takvim.add(Calendar.DAY_OF_MONTH, 1)
            tarih.takeIf { gun in gunler }
        }
    } // tarihler: "YYYY-MM-DD" listesi döndürür; geçersiz başlangıçta boş liste.

    private fun bicim() = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
}
