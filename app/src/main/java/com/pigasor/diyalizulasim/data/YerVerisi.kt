package com.pigasor.diyalizulasim.data

import android.content.Context
import com.pigasor.diyalizulasim.model.DiyalizMerkezi
import com.pigasor.diyalizulasim.model.IlVerisi
import org.json.JSONArray

// İl/ilçe verisini uygulamaya gömülü JSON dosyasından okur.
object YerVerisi {

    // assets/iller-ilceler.json dosyasını okuyup il ve ilçe listesine dönüştürür.
    fun illeriYukle(context: Context): List<IlVerisi> {
        return try {
            val json = context.assets
                .open("iller-ilceler.json")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            val dizi = JSONArray(json)
            (0 until dizi.length()).map { index ->
                val nesne = dizi.getJSONObject(index)
                val ilcelerDizisi = nesne.getJSONArray("ilceler")
                val ilceler = (0 until ilcelerDizisi.length()).map { ilcelerDizisi.getString(it) }
                IlVerisi(
                    il = nesne.getString("il"),
                    ilceler = ilceler
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    } // illeriYukle: uygulamanın internet olmadan il/ilçe listesi göstermesini sağlar.

    // Türkiye'deki hastaneler (OpenStreetMap verisi, uygulama içinde gömülü).
    fun hastaneleriYukle(context: Context): List<DiyalizMerkezi> {
        return try {
            val json = context.assets.open("hastaneler.json")
                .bufferedReader(Charsets.UTF_8).use { it.readText() }
            val dizi = JSONArray(json)
            (0 until dizi.length()).map { index ->
                val nesne = dizi.getJSONObject(index)
                DiyalizMerkezi(
                    il = nesne.optString("il"),
                    ilce = nesne.optString("ilce"),
                    ad = nesne.getString("ad"),
                    enlem = nesne.optDouble("lat", 0.0),
                    boylam = nesne.optDouble("lng", 0.0)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    } // hastaneleriYukle: merkez seçicide aranabilir hastane listesini sağlar.
}
