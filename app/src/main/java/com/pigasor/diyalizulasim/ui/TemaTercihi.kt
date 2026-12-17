package com.pigasor.diyalizulasim.ui

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// Kullanıcının seçtiği tema modu.
enum class TemaModu(val etiket: String) {
    SISTEM("Sistem"),
    ACIK("Aydınlık"),
    KOYU("Karanlık")
}

// Tema seçimini cihazda saklar; değişince tüm arayüz anında yeniden çizilir.
object TemaTercihi {
    private const val DOSYA = "ayarlar"
    private const val ANAHTAR = "tema"

    var mod by mutableStateOf(TemaModu.SISTEM)
        private set

    fun yukle(context: Context) {
        val kayitli = context.getSharedPreferences(DOSYA, Context.MODE_PRIVATE).getString(ANAHTAR, null)
        mod = TemaModu.entries.firstOrNull { it.name == kayitli } ?: TemaModu.SISTEM
    } // yukle: uygulama açılışında kayıtlı seçimi okur.

    fun degistir(context: Context, yeni: TemaModu) {
        mod = yeni
        context.getSharedPreferences(DOSYA, Context.MODE_PRIVATE).edit().putString(ANAHTAR, yeni.name).apply()
    } // degistir: seçimi uygular ve kalıcı olarak saklar.
}
