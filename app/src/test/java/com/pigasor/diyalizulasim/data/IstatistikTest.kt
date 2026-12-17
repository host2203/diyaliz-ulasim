package com.pigasor.diyalizulasim.data

import com.pigasor.diyalizulasim.model.ReadinessStatus
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.TransportStatus
import org.junit.Assert.assertEquals
import org.junit.Test

// İstatistik sayımlarının doğru gruplara düştüğünü denetler.
class IstatistikTest {

    private val bugun = "2026-12-17"

    @Test
    fun sayimlarDogru() {
        val talepler = listOf(
            TransportRequest(id = "1", sessionDate = bugun, status = TransportStatus.REQUESTED),
            TransportRequest(
                id = "2", sessionDate = bugun, status = TransportStatus.ON_THE_WAY,
                vehicleName = "Araç A", wheelchairRequired = true
            ),
            TransportRequest(
                id = "3", sessionDate = "2026-12-18", status = TransportStatus.DROPPED_HOME,
                vehicleName = "Araç A", readiness = ReadinessStatus.DELAYED
            ),
            TransportRequest(
                id = "4", sessionDate = "2026-12-18", status = TransportStatus.CANCELLED,
                vehicleName = "Araç B"
            ),
            TransportRequest(
                id = "5", sessionDate = "2026-12-18", status = TransportStatus.PLANNED,
                vehicleName = "Araç B"
            )
        )

        val ozet = Istatistik.hesapla(talepler, bugun)

        assertEquals(5, ozet.toplam)
        assertEquals(2, ozet.bugun)
        assertEquals(1, ozet.atamaBekleyen)
        assertEquals(1, ozet.aktif)
        assertEquals(1, ozet.tamamlanan)
        assertEquals(1, ozet.iptal)
        assertEquals(1, ozet.gecikmeli)
        assertEquals(1, ozet.tekerlekli)
        assertEquals(1, ozet.durumDagilimi[TransportStatus.PLANNED])
        // İptal edilen iş araç yüküne sayılmaz.
        assertEquals(listOf("Araç A" to 2, "Araç B" to 1), ozet.aracBasinaIs)
    }

    @Test
    fun bosListeSifirDoner() {
        val ozet = Istatistik.hesapla(emptyList(), bugun)
        assertEquals(0, ozet.toplam)
        assertEquals(emptyList<Pair<String, Int>>(), ozet.aracBasinaIs)
    }
}
