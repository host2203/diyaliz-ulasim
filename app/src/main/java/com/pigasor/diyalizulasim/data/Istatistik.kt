package com.pigasor.diyalizulasim.data

import com.pigasor.diyalizulasim.model.ReadinessStatus
import com.pigasor.diyalizulasim.model.TransportRequest
import com.pigasor.diyalizulasim.model.TransportStatus

// Koordinatör istatistik ekranında gösterilen özet sayılar.
data class IstatistikOzeti(
    val toplam: Int,
    val bugun: Int,
    val atamaBekleyen: Int,
    val aktif: Int,
    val tamamlanan: Int,
    val iptal: Int,
    val gecikmeli: Int,
    val tekerlekli: Int,
    val durumDagilimi: Map<TransportStatus, Int>,
    val aracBasinaIs: List<Pair<String, Int>>
) // IstatistikOzeti: ekranın ihtiyaç duyduğu tüm sayılar tek nesnede.

object Istatistik {

    private val aktifDurumlar = setOf(
        TransportStatus.ON_THE_WAY,
        TransportStatus.PICKED_UP,
        TransportStatus.AT_CENTER
    )

    // Talep listesinden özet çıkarır; bugunIso "YYYY-MM-DD" biçimindedir.
    fun hesapla(talepler: List<TransportRequest>, bugunIso: String): IstatistikOzeti {
        return IstatistikOzeti(
            toplam = talepler.size,
            bugun = talepler.count { it.sessionDate == bugunIso },
            atamaBekleyen = talepler.count {
                it.status == TransportStatus.REQUESTED && it.vehicleName.isBlank()
            },
            aktif = talepler.count { it.status in aktifDurumlar },
            tamamlanan = talepler.count { it.status == TransportStatus.DROPPED_HOME },
            iptal = talepler.count { it.status == TransportStatus.CANCELLED },
            gecikmeli = talepler.count { it.readiness == ReadinessStatus.DELAYED },
            tekerlekli = talepler.count { it.wheelchairRequired },
            durumDagilimi = TransportStatus.entries.associateWith { durum ->
                talepler.count { it.status == durum }
            },
            aracBasinaIs = talepler
                .filter { it.vehicleName.isNotBlank() && it.status != TransportStatus.CANCELLED }
                .groupingBy { it.vehicleName }
                .eachCount()
                .toList()
                .sortedByDescending { it.second }
        )
    } // hesapla: Firestore'a ek sorgu atmadan, panelde zaten yüklü talepleri sayar.
}
