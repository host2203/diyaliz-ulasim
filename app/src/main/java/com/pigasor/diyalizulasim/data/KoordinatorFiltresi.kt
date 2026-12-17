package com.pigasor.diyalizulasim.data

import com.pigasor.diyalizulasim.model.OncelikKategorisi
import com.pigasor.diyalizulasim.model.ReadinessStatus
import com.pigasor.diyalizulasim.model.ReturnPlanStatus
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.TransportStatus

// Koordinatör panelindeki filtre seçenekleri.
enum class TalepFiltresi(val etiket: String) {
    TUMU("Tümü"),
    ISLEM_BEKLEYEN("İşlem bekleyen"),
    YOLDA("Yolda"),
    TAMAMLANAN("Tamamlanan")
}

object KoordinatorFiltresi {

    // Gecikme onayı bekliyor mu? (Paneldeki "Gecikmeyi onayla" düğmesiyle aynı koşul.)
    fun gecikmeOnayiBekliyor(t: TransportRequest): Boolean =
        t.readiness == ReadinessStatus.DELAYED && !t.delayOverride && t.delayMinutes > 0 &&
            (t.status == TransportStatus.REQUESTED || t.status == TransportStatus.PLANNED)

    // Koordinatörün bir şey yapması gereken talep mi?
    fun islemBekliyor(t: TransportRequest): Boolean =
        (t.status == TransportStatus.REQUESTED && t.vehicleName.isBlank()) ||
            gecikmeOnayiBekliyor(t) ||
            t.returnPlanStatus == ReturnPlanStatus.PENDING ||
            (t.priorityCategory != OncelikKategorisi.NONE && !t.priorityVerified &&
                t.status != TransportStatus.CANCELLED)

    fun uyarMi(t: TransportRequest, filtre: TalepFiltresi): Boolean = when (filtre) {
        TalepFiltresi.TUMU -> true
        TalepFiltresi.ISLEM_BEKLEYEN -> islemBekliyor(t)
        TalepFiltresi.YOLDA -> t.status in setOf(
            TransportStatus.ON_THE_WAY, TransportStatus.PICKED_UP, TransportStatus.AT_CENTER
        )
        TalepFiltresi.TAMAMLANAN -> t.status == TransportStatus.DROPPED_HOME ||
            t.status == TransportStatus.CANCELLED
    } // uyarMi: talebin seçili filtreye girip girmediğini söyler.
}
