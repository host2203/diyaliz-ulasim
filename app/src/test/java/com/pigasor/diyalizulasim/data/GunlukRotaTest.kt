package com.pigasor.diyalizulasim.data

import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.TransportStatus
import org.junit.Assert.assertEquals
import org.junit.Test

// Günlük rotanın yalnızca bugünkü aktif işleri alınma saatine göre sıraladığını denetler.
class GunlukRotaTest {

    @Test
    fun bugunkuAktifIslerSaatSirasinda() {
        val bugun = "2026-12-17"
        val talepler = listOf(
            TransportRequest(id = "a", sessionDate = bugun, sessionTime = "10:00", status = TransportStatus.PLANNED),
            TransportRequest(
                id = "b", sessionDate = bugun, sessionTime = "11:00",
                plannedPickupTime = "08:15", status = TransportStatus.PLANNED
            ),
            TransportRequest(id = "c", sessionDate = "2026-12-18", sessionTime = "07:00", status = TransportStatus.PLANNED),
            TransportRequest(id = "d", sessionDate = bugun, sessionTime = "06:00", status = TransportStatus.CANCELLED)
        )
        assertEquals(listOf("b", "a"), gorevliGunlukRota(talepler, bugun).map { it.id })
    }
}
