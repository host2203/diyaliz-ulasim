package com.pigasor.diyalizulasim.data

import com.pigasor.diyalizulasim.model.OncelikKategorisi
import com.pigasor.diyalizulasim.model.ReadinessStatus
import com.pigasor.diyalizulasim.model.ReturnPlanStatus
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.TransportStatus
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// Koordinatör filtrelerinin doğru talepleri seçtiğini denetler.
class KoordinatorFiltresiTest {

    @Test
    fun atanmamisTalepIslemBekler() {
        assertTrue(KoordinatorFiltresi.islemBekliyor(TransportRequest(status = TransportStatus.REQUESTED)))
        assertFalse(
            KoordinatorFiltresi.islemBekliyor(
                TransportRequest(status = TransportStatus.PLANNED, vehicleName = "A")
            )
        )
    }

    @Test
    fun gecikmeDonusVeOncelikIslemBekler() {
        val atanmis = TransportRequest(status = TransportStatus.PLANNED, vehicleName = "A")
        assertTrue(
            KoordinatorFiltresi.islemBekliyor(
                atanmis.copy(readiness = ReadinessStatus.DELAYED, delayMinutes = 10)
            )
        )
        assertFalse(
            KoordinatorFiltresi.islemBekliyor(
                atanmis.copy(readiness = ReadinessStatus.DELAYED, delayMinutes = 10, delayOverride = true)
            )
        )
        assertTrue(KoordinatorFiltresi.islemBekliyor(atanmis.copy(returnPlanStatus = ReturnPlanStatus.PENDING)))
        assertTrue(
            KoordinatorFiltresi.islemBekliyor(atanmis.copy(priorityCategory = OncelikKategorisi.AGE_65_PLUS))
        )
    }

    @Test
    fun durumFiltreleri() {
        val yolda = TransportRequest(status = TransportStatus.PICKED_UP, vehicleName = "A")
        val biten = TransportRequest(status = TransportStatus.DROPPED_HOME, vehicleName = "A")
        val iptal = TransportRequest(status = TransportStatus.CANCELLED)
        assertTrue(KoordinatorFiltresi.uyarMi(yolda, TalepFiltresi.YOLDA))
        assertFalse(KoordinatorFiltresi.uyarMi(biten, TalepFiltresi.YOLDA))
        assertTrue(KoordinatorFiltresi.uyarMi(biten, TalepFiltresi.TAMAMLANAN))
        assertTrue(KoordinatorFiltresi.uyarMi(iptal, TalepFiltresi.TAMAMLANAN))
        assertTrue(KoordinatorFiltresi.uyarMi(iptal, TalepFiltresi.TUMU))
    }
}
