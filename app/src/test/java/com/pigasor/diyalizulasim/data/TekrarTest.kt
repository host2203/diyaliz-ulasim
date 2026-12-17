package com.pigasor.diyalizulasim.data

import org.junit.Assert.assertEquals
import org.junit.Test

// Tekrarlayan talep tarihlerinin doğru günlere ve hafta sınırına düştüğünü denetler.
class TekrarTest {

    @Test
    fun pazartesiCarsambaCumaIkiHafta() {
        // 2026-12-21 Pazartesi.
        val sonuc = Tekrar.tarihler("2026-12-21", setOf(1, 3, 5), 2)
        assertEquals(
            listOf(
                "2026-12-21", "2026-12-23", "2026-12-25",
                "2026-12-28", "2026-12-30", "2027-01-01"
            ),
            sonuc
        )
    }

    @Test
    fun baslangicGunuHerHaftaTekrarlanir() {
        // 2026-12-21 Pazartesi; yalnızca Çar+Cum seçili olsa da Pazartesiler dahil.
        val sonuc = Tekrar.tarihler("2026-12-21", setOf(3, 5), 2)
        assertEquals(
            listOf(
                "2026-12-21", "2026-12-23", "2026-12-25",
                "2026-12-28", "2026-12-30", "2027-01-01"
            ),
            sonuc
        )
    }

    @Test
    fun baslangicSeciliGunDegilseYineDeEklenir() {
        // 2026-12-22 Salı; yalnızca Pazartesi seçili.
        val sonuc = Tekrar.tarihler("2026-12-22", setOf(1), 1)
        assertEquals(listOf("2026-12-22", "2026-12-28"), sonuc)
    }

    @Test
    fun haftaSiniriVeGecersizTarih() {
        assertEquals(Tekrar.MAKS_HAFTA, Tekrar.tarihler("2026-12-21", setOf(1), 10).size)
        assertEquals(emptyList<String>(), Tekrar.tarihler("2026-13-45", setOf(1), 2))
    }
}
