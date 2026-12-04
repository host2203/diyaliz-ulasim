# Proje 2 — Küçükbaş Hayvanlarda Geviş Sesinden Hastalık Erken Uyarısı (TinyML Tasma)

**Önerilen alan:** Gıda ve Tarım

---

## 0. Tek cümlede proje

> "Koyun ve keçilerin boynuna takılan, geviş getirme sesini cihazın kendi
> üzerinde yapay zekâ ile tanıyan, her hayvanın günlük geviş süresini izleyip
> normalden saptığında üreticiyi uyaran düşük maliyetli bir tasma."

### Özgün yön (tek cümle)
> "Bir sistematik derleme koyun için tasarlanmış ticari geviş sensörü olmadığını
> söylüyor. Biz koyuna özgü, kontak mikrofonlu ve sesi buluta göndermeden
> cihaz üzerinde sınıflandıran ilk düşük maliyetli tasmayı ve açık bir koyun
> geviş veri setini sunuyoruz."

---

## 1. Bilimsel arka plan

### 1.1 Geviş getirme nedir?
- Geviş getiren hayvanlar yemi önce az çiğneyip yutar, sonra işkembeden küçük
  lokmalar (**bolus**) halinde ağza geri getirip (**regürjitasyon**) tekrar çiğner.
- **Bolus döngüsü:** Lokma ağza gelir → ritmik çiğneme → yutma → kısa duraklama →
  yeni lokma. Genel geviş getiren literatüründe bir lokmanın 30–70 sn
  çiğnendiği, sonraki lokmanın 2–4 sn sonra geldiği bildirilir (çoğunlukla sığır
  verisi).
- **Koyuna özgü klasik veri (Gordon, kafeste tek koyun):** Kuru otla beslenince
  günde ortalama ~8 saat geviş; sadece kesif yemle ~2,5 saate düşüyor. Günde
  yaklaşık 500 lokma, lokma başına ~78 çiğneme, dakikada 83–99 çiğneme.
  ⚠️ Bu eski ve küçük örneklemli bir çalışma. "Gösterge niteliğinde" diye yazın.
- Bir derlemeye göre fizyolojik üst sınır günde 10–12 saattir.

### 1.2 Bu bilgilerden çıkan sinyal özellikleri (tasarımın temeli)
| Davranış | Ses/ivme deseni |
|---|---|
| **Geviş** | ~1,4–1,7 Hz düzenli çiğneme ritmi, ~30–70 sn süren seriler, aralarda 2–4 sn sessizlik (yutma + yeni lokma). Baş genellikle yukarıda, hayvan çoğunlukla yatıyor veya dinleniyor. |
| **Otlama / yem yeme** | Daha düzensiz ritim, koparma sesleri, **baş aşağıda**, yürüme hareketi var |
| **Dinlenme** | Çiğneme yok, hareket az |
| **Meleme, öksürme** | Kısa, yüksek enerjili, ritimsiz olaylar |

**Kilit fikir:** Geviş, "ritmik çiğneme + düzenli aralıklarla kesilen seriler +
baş yukarıda" üçlüsüyle diğer davranışlardan ayrılır. Hem ses hem ivme
kullanmamızın gerekçesi bu.

### 1.3 Geviş süresi neden hastalığın erken işaretidir?
- Ağrı, ateş, stres, işkembe asidozu, şişkinlik, doğum öncesi dönem ve
  metabolik hastalıklarda geviş süresi azalır.
- Bu ilişki sığırda ticari sistemlerin temelidir. Küçükbaş için de benzer
  ilişki beklenir, ancak raporda **"hipotez"** olarak yazın ve veteriner
  danışmanla kaynak seçin.

### 1.4 Problem büyüklüğü (TÜİK)
- 31 Aralık 2025 itibarıyla Türkiye'de **46.689.000 koyun** ve **11.186.000 keçi**
  var (küçükbaş toplamı 57,9 milyon). Haziran 2026 verisinde koyun sayısı
  49,5 milyon.
- Küçükbaş üreticisinin büyük kısmı küçük işletme ve meralarda çalışıyor.
  Veteriner ziyaretleri seyrek.
- **Rapor için:** Küçükbaşta hastalık kaynaklı verim ve hayvan kaybına dair
  Türkiye verisi arayın (Tarım ve Orman Bakanlığı, TEPGE raporları). Rakamı
  bulamazsanız uydurmayın, nitel anlatın.

---

## 2. Literatür ve farkımız

| Çalışma / ürün | Ne yapmış | Eksik yönü | Bizim farkımız |
|---|---|---|---|
| Koyunda geviş tespiti sistematik derlemesi (2023) | Sensör tabanlı yaklaşımları derlemiş | "Koyun için tasarlanmış ticari sensör yok" | Koyuna özel tasma |
| Ticari sığır tasmaları | Mikrofon/ivme ile geviş süresi | Sığır anatomisine göre, pahalı | Ucuz, küçükbaş anatomisi |
| Northwestern — sığır için mekano-akustik sensör | Çiğneme, kalp, solunum | Sığır, araştırma prototipi | Küçükbaş, cihaz üstünde çıkarım |
| Yaban hayatı ses kayıt tasmaları | ~280 g, ~200 $ | Sadece kayıt, sınıflandırma yok | Cihaz üstünde sınıflandırma, ~50–70 $ |
| Hayvancılık için çok modlu TinyML çalışmaları | İvme ile davranış tanıma | Ses yok / geviş odaklı değil | Ses + ivme, geviş odaklı |

---

## 3. Araştırma soruları ve hipotezler

| # | Soru | Hedef |
|---|---|---|
| AS1 | Kontak (piezo) mikrofon, hava mikrofonuna göre geviş tespitinde daha mı başarılı? | F1 farkı anlamlı (eşleştirilmiş test) |
| AS2 | Ses + ivme birleşimi, sadece sesten daha mı iyi? | F1 artışı |
| AS3 | Cihaz üstünde çalışan model, saatlik geviş süresini videoya göre ne kadar doğru tahmin ediyor? | MAE ≤ 5 dk/saat |
| AS4 | Tasma pil ömrü sahada yeterli mi? | ≥ 7 gün |
| AS5 (isteğe bağlı) | Geviş süresindeki düşüş, veterinerin tespit ettiği sağlık sorunlarından önce gözlenebiliyor mu? | Vaka bazlı gözlem |

---

## 4. Sistem mimarisi

```
┌───────────────────────── TASMA (hayvan başına) ──────────────────────────┐
│ Arduino Nano 33 BLE Sense Rev2  (nRF52840, 256 KB RAM, 1 MB flash)       │
│  ├─ Dahili PDM mikrofon (MP34DT06JTR)  : hava mikrofonu                  │
│  ├─ Piezo disk + ön yükselteç → A0     : kontak mikrofon (çene altı)     │
│  ├─ Dahili IMU (BMI270)                : baş pozisyonu, hareket          │
│  ├─ RFM95W LoRa (SPI)                  : özet gönderimi                  │
│  ├─ microSD (sadece veri toplama aşamasında)                             │
│  └─ 2× 18650 paralel + şarj/koruma, IP65 kutu                            │
└────────────────┬─────────────────────────────────────────────────────────┘
                 │ LoRa, 15 dakikada bir 8–12 baytlık özet
┌────────────────▼──────────────── AĞIL / ÇİFTLİK ─────────────────────────┐
│ Alıcı: Arduino + RFM95W  ──USB seri──>  Raspberry Pi 4                   │
│                                          ├─ SQLite + Grafana paneli      │
│                                          ├─ Hayvan bazlı anomali modeli  │
│                                          └─ Telegram botu / SMS          │
└──────────────────────────────────────────────────────────────────────────┘
```

**Neden alıcı olarak ayrı bir Arduino?** Raspberry Pi'ye LoRa HAT takmak da olur,
ama Arduino + USB seri daha basit ve sorunsuz. Ayrıca alıcıyı ağılın en uygun
yerine uzun USB kablosuyla koyabilirsiniz.

### 4.1 Kontak mikrofon devresi
- 27 mm piezo disk, çene altına (mandibula yakınına) yumuşak silikon pedle bastırılır.
- Piezo yüksek empedanslıdır. Doğrudan ADC'ye bağlanırsa sinyal zayıf ve
  gürültülü olur. **Ön yükselteç:** Op-amp (ör. MCP6002) ile gerilim izleyici +
  10–50× kazanç, 1,65 V ofset (sinyal 0–3,3 V aralığında kalsın).
- Çiğneme enerjisi düşük frekanslarda yoğundur. 20 Hz–2 kHz arası yeterli,
  örnekleme 4–8 kHz.

### 4.2 Tasma mekaniği
- Ağırlık hedefi: **< 250 g** (yetişkin koyun 40–80 kg; ağırlık oranı çok düşük kalır).
- Elektronik kutu boynun **altında** (karşı ağırlık sayesinde mikrofon yerinde kalır).
- Kayış: Ayarlanabilir, iki parmak girecek boşluk. Sürtünme yapan kenarlar yumuşatılmış.
- Kutu: IP65, conta, kablo girişleri silikonlu. Hayvanlar tasmayı birbirine
  sürter, çite takar. **Kopma noktası** (belli bir kuvvette açılan klips)
  hayvanın takılıp kalmasını önler. Bu bir hayvan refahı detayıdır ve jüriye
  güzel görünür.

### 4.3 Güç bütçesi
| Mod | Akım (yaklaşık) | Süre |
|---|---|---|
| Uyku (IMU uyanma kesmesi açık) | < 1 mA | Hayvan hareketsizken |
| Ses işleme + çıkarım | 10–20 mA | Çene hareketi algılandığında |
| LoRa gönderimi | ~120 mA, ~0,1–0,3 sn | 15 dakikada bir |

İki 18650 (~5000 mAh) ile ortalama 10 mA çekilirse kabaca **20 gün**. Gerçek
değeri ölçüp raporlayın (USB güç ölçer veya INA219 ile).

### 4.4 LoRa ve mevzuat
- Türkiye'de 868 MHz bandı kısa menzilli cihazlar için kullanılır. Avrupa
  düzenlemelerine benzer şekilde **görev döngüsü sınırı (çoğu alt bantta %1)**
  vardır. 15 dakikada bir kısa paket bu sınırın çok altında kalır.
- **BTK'nın kısa menzilli cihazlar düzenlemesini kontrol edin** ve raporda atıf yapın.

---

## 5. Yazılım

### 5.1 Aşama 1 — Veri toplama yazılımı (model yokken)
Amaç: Ham ses + ivmeyi SD karta yazmak, videoyla eşleştirmek için zaman damgası
koymak.

```cpp
// Arduino Nano 33 BLE Sense Rev2 – ham veri kaydedici (iskelet)
#include <PDM.h>
#include <SD.h>
#include "Arduino_BMI270_BMM150.h"

#define SD_CS 10
#define FS_AIR 16000
short pdmBuf[512];
volatile int pdmCount = 0;
File f;
uint32_t fileIndex = 0;

void onPDM() {
  int bytes = PDM.available();
  PDM.read(pdmBuf, bytes);
  pdmCount = bytes / 2;
}

void setup() {
  IMU.begin();
  SD.begin(SD_CS);
  PDM.onReceive(onPDM);
  PDM.begin(1, FS_AIR);              // mono, 16 kHz
  f = SD.open("rec000.bin", FILE_WRITE);
}

void loop() {
  // 1) Hava mikrofonu
  if (pdmCount) {
    uint8_t tag = 'A';
    uint32_t t = micros();
    f.write(&tag, 1); f.write((uint8_t*)&t, 4);
    f.write((uint8_t*)pdmBuf, pdmCount * 2);
    pdmCount = 0;
  }
  // 2) Kontak mikrofon: 4 kHz civarı analog örnekleme (zamanlayıcı ile yapmak daha doğru)
  // 3) IMU: 25–50 Hz
  float ax, ay, az;
  if (IMU.accelerationAvailable()) {
    IMU.readAcceleration(ax, ay, az);
    uint8_t tag = 'I';
    uint32_t t = micros();
    f.write(&tag, 1); f.write((uint8_t*)&t, 4);
    f.write((uint8_t*)&ax, 4); f.write((uint8_t*)&ay, 4); f.write((uint8_t*)&az, 4);
  }
  // Her 10 dakikada dosyayı kapatıp yenisini açın (veri kaybı riskini azaltır)
}
```

> **Zaman eşleştirme:** Kayda başlarken kameranın önünde tasmaya üç kez hafifçe
> vurun. Bu darbe hem videoda hem ses kaydında görünür ve iki kaydı saniyenin
> altında hassasiyetle eşleştirmenizi sağlar. Basit ama hayat kurtaran bir yöntem.

### 5.2 Etiketleme
- Araç: **Label Studio** veya **ELAN** (video + ses birlikte etiketlenebilir).
- Etiketler: `GEVİŞ`, `YEME`, `DİNLENME`, `MELEME`, `DİĞER`, `BELİRSİZ`.
- İki kişi aynı videonun bir kısmını bağımsız etiketlesin, **Cohen's kappa**
  hesaplayın (≥0,8 iyi). Etiket güvenilirliğini göstermek Yöntem puanını artırır.

### 5.3 Özellik çıkarma ve klasik yöntem (karşılaştırma için)
```python
import numpy as np
from scipy.signal import butter, sosfiltfilt

def chewing_features(x, fs, win_s=10):
    """Kontak mikrofon sinyalinden çiğneme ritmi özellikleri."""
    sos = butter(4, [20, 1500], btype="band", fs=fs, output="sos")
    y = sosfiltfilt(sos, x)
    # Zarf: 50 Hz'e indirilmiş enerji
    hop = fs // 50
    env = np.sqrt(np.convolve(y**2, np.ones(hop)/hop, mode="same"))[::hop]
    env = env - env.mean()
    ac = np.correlate(env, env, mode="full")[len(env)-1:]
    ac /= ac[0] + 1e-9
    lags = np.arange(len(ac)) / 50.0
    band = (lags > 0.4) & (lags < 1.2)          # 0,8–2,5 Hz çiğneme ritmi
    peak = ac[band].max()
    rate = 60 / lags[band][ac[band].argmax()]   # çiğneme/dk
    return {"rhythm_strength": peak, "chew_rate": rate,
            "energy": float(np.mean(y**2))}

def head_up(acc_xyz):
    """İvmeölçerden baş eğimi (kutunun takılış yönüne göre ekseni ayarlayın)."""
    ax, ay, az = acc_xyz.mean(axis=0)
    pitch = np.degrees(np.arctan2(ax, np.sqrt(ay**2 + az**2)))
    return pitch
```
Basit kural: `rhythm_strength > 0.5` **ve** `chew_rate` 70–110/dk **ve** baş
yukarıda → geviş. Bu klasik yöntemi TinyML modeliyle karşılaştırın.

### 5.4 TinyML modeli
- **Araç:** Edge Impulse (ücretsiz öğrenci kullanımı) veya TensorFlow Lite Micro.
- **Girdi:** 2 sn'lik pencere, kontak mikrofon → MFE/log-mel spektrogram
  (32 bant, 4 kHz), + IMU'dan 3 eksen istatistikleri.
- **Model:** 2–3 katmanlı küçük 1D/2D CNN. Hedef: <50 KB, int8 kuantize,
  çıkarım <100 ms.
- **Son işlem:** 2 sn'lik tahminlerin 30 sn'lik kayan çoğunluk oylaması
  (tek tük hatalı tahminleri düzeltir).
- **Değerlendirme:** **Hayvan bazlı çapraz doğrulama (leave-one-animal-out).**
  Bir hayvanın verisi hem eğitimde hem testte olursa sonuç şişer. Jüri bunu sorar.

### 5.5 Tasmadan giden LoRa paketi
```cpp
struct __attribute__((packed)) Summary {
  uint16_t animalId;
  uint8_t  rumMin;      // son 15 dk'daki geviş dakikası (0–15)
  uint8_t  eatMin;
  uint8_t  restMin;
  uint8_t  battPct;
  uint8_t  flags;       // bit0: tasma ters takılmış, bit1: SD hatası...
  uint8_t  seq;
};                       // 8 bayt
```

### 5.6 Raspberry Pi — anomali tespiti
```python
import pandas as pd

def daily_alerts(df):
    """df: animal_id, date, rum_minutes (günlük toplam)"""
    df = df.sort_values(["animal_id", "date"])
    g = df.groupby("animal_id")["rum_minutes"]
    df["base_mean"] = g.transform(lambda s: s.shift(1).rolling(7, min_periods=4).mean())
    df["base_std"]  = g.transform(lambda s: s.shift(1).rolling(7, min_periods=4).std())
    df["z"] = (df["rum_minutes"] - df["base_mean"]) / df["base_std"]
    df["drop_pct"] = 100 * (df["base_mean"] - df["rum_minutes"]) / df["base_mean"]
    df["alert"] = (df["z"] < -2) & (df["drop_pct"] > 25)
    return df[df["alert"]]
```
- **Sürü etkisini ayırın:** Tüm sürünün gevişi aynı gün düştüyse (yem değişti,
  hava çok sıcak) bu bireysel hastalık değildir. Hayvanın değerini sürü medyanına
  göre de normalleştirin. **Bu ayrım projenin akıllıca bir detayıdır**, raporda
  vurgulayın.
- Daha ileri: CUSUM ile yavaş düşüşleri de yakalayın.
- Uyarı mesajı: "17 numaralı koyunun dünkü geviş süresi kendi ortalamasının %38
  altında. Sürünün geri kalanı normal. Kontrol etmeniz önerilir."

---

## 6. Deney protokolleri

### 6.1 Aşama 0 — Laboratuvar
- Piezo ve hava mikrofonunu kendi çenenizde sakız çiğnerken deneyin (gülmeyin,
  gerçekten işe yarıyor). Ritim çıkarma algoritmasını burada test edin.
- Pil ömrü testi: tasmayı masada 3 gün çalıştırın, akımı ölçün.

### 6.2 Aşama 1 — Çiftlikte veri toplama
- **Hayvan sayısı:** 6–10 (farklı yaş, cinsiyet; ırk bilgisi kaydedilsin).
- **Süre:** Her hayvandan 3–5 gün. Gündüz kamera kaydı (gece görüşlü kamera
  varsa gece de).
- **Kamera:** Raspberry Pi + kamera modülü, ağıla sabitlenmiş, 1080p, saat
  senkronizasyonu NTP ile.
- **Günlük kontrol listesi:** tasmalar yerinde mi, deride tahriş var mı,
  SD kartlar doluyor mu, pil durumu.
- **Kayıt defteri:** yem değişikliği, hava durumu, hastalık, tedavi,
  doğum. Bunlar anomali analizinde açıklayıcı değişkendir.

### 6.3 Aşama 2 — Model eğitimi ve cihaz üstü test
- Etiketli veriyle model eğitimi → tasmaya yükleme → aynı çiftlikte 1–2 hafta
  sadece özet gönderen modda çalıştırma.
- Bu süre boyunca birkaç saatlik videoyla tasma çıktısını karşılaştırın (AS3).

### 6.4 Aşama 3 (isteğe bağlı) — Vaka gözlemi
- Veteriner hekim düzenli kontrol yapar. Sağlık sorunu tespit edilen hayvanda
  geviş eğrisine geriye dönük bakılır.
- **Bunu garanti edemezsiniz.** Vaka çıkmazsa sorun değil, raporda "gelecek
  çalışma" olarak yazın.

---

## 7. İstatistik analiz planı
| Analiz | Yöntem |
|---|---|
| Sınıflandırma başarısı | Sınıf bazlı duyarlılık, kesinlik, F1, karışıklık matrisi (hayvan bazlı çapraz doğrulama) |
| Kontak vs hava mikrofonu (AS1) | Hayvan bazlı F1 değerleri üzerinde Wilcoxon işaretli sıralar testi |
| Ses vs ses+ivme (AS2) | Aynı şekilde |
| Geviş süresi doğruluğu (AS3) | Saatlik MAE, Bland-Altman, Lin uyum katsayısı (CCC) |
| Etiketleyiciler arası uyum | Cohen's kappa |
| Pil ömrü (AS4) | Ölçülen ortalama akım → tahmini gün, sahadaki gerçek gün |

---

## 8. Bütçe (yaklaşık dolar)

| Kalem | Adet | Birim ($) | Not |
|---|---|---|---|
| Arduino Nano 33 BLE Sense Rev2 | 8 (6 + 2 yedek) | 40–50 | En büyük kalem |
| RFM95W LoRa | 9 | 8–15 | 8 tasma + 1 alıcı |
| Piezo disk + op-amp + pasifler | 8 set | 2–4 | |
| microSD modül + kart | 8 | 5–8 | |
| 18650 pil ×2 + koruma/şarj kartı | 8 | 10–15 | |
| IP65 kutu + kayış + klips | 8 | 8–15 | |
| Alıcı için Arduino (Uno/Nano) | 1 | 5–25 | |
| Raspberry Pi 4 + kamera + güç + SD | 1 | 100–130 | |
| Anten (868 MHz) | 9 | 2–5 | |
| **Toplam** | | **~650–900 $** | Kart sayısını 4'e düşürerek yarıya indirilebilir |

**Maliyet düşürme:** Nano 33 BLE Sense yerine Seeed XIAO nRF52840 Sense
(mikrofon + IMU içerir, daha ucuz) kullanılabilir. Pin ve kütüphane farklarını
kontrol edin.

---

## 9. İş paketleri

| İP | İçerik | Süre | Çıktı |
|---|---|---|---|
| İP1 | Literatür, HADYEK yazışması, çiftlik anlaşması | Ay 1 | Etik görüşü + çiftlik yazısı |
| İP2 | Tasma donanımı v1 (masa), v2 (sahaya dayanıklı) | Ay 1–3 | 6–8 tasma |
| İP3 | Veri toplama yazılımı + video senkronizasyonu | Ay 2 | Kaydedici |
| İP4 | Çiftlikte veri toplama | Ay 3 | Ham veri seti |
| İP5 | Etiketleme + kappa | Ay 3–4 | Etiketli veri seti |
| İP6 | Klasik yöntem + TinyML modeli | Ay 4–5 | Model + karşılaştırma |
| İP7 | LoRa + Raspberry Pi + anomali + Telegram | Ay 4–5 | Uçtan uca sistem |
| İP8 | Sahada cihaz üstü doğrulama | Ay 5–6 | AS3–AS4 sonuçları |
| İP9 | Açık veri seti yayını (Zenodo vb.) | Ay 6 | DOI |

---

## 10. Senaryolar ve B planları

| # | Senaryo | Ne yapılır |
|---|---|---|
| K1 | Çiftlik bulunamıyor | Ziraat/veteriner fakültesi uygulama çiftlikleri, il/ilçe tarım müdürlüğü, koyun-keçi yetiştiricileri birliği, hayvanat bahçesi/çiftlik parkları. Son çare: aile/tanıdık üretici. |
| K2 | Hayvanlar tasmayı kırıyor, birbirinin tasmasını kemiriyor | Sağlam kutu, kabloları içeride tutun, keçilerde daha dikkatli olun (keçiler meraklıdır ve kemirir). Yedek tasma. |
| K3 | Tasma boyunda dönüyor, mikrofon yerinden kayıyor | Alt kısımda ağırlık (karşı ağırlık), IMU ile "tasma ters" tespiti (paketteki `flags`). Bu durumu tespit etmek de projenin bir özelliği olur. |
| K4 | Rüzgâr ve sürü gürültüsü hava mikrofonunu bozuyor | Zaten kontak mikrofon bu yüzden var. Bu durum AS1'in sonucunu sizin lehinize çevirir. |
| K5 | Etiketli veri az kaldı | Önce ikili sınıflandırma (geviş var/yok), veri artırma (zaman kaydırma, gürültü ekleme, hız değiştirme), klasik ritim yöntemi zaten veri gerektirmez. |
| K6 | Pil hedeflenen süreye yetmiyor | Görev döngüsü: IMU "çene hareketi var" demeden ses işlenmesin. LoRa gönderim aralığını 30 dk'ya çıkarın. |
| K7 | Hiç hastalık vakası yok | Beklenen bir durum. AS5'i gelecek çalışma olarak yazın. Bunun yerine **yem değişikliği** gibi bilinen bir olayın geviş süresine etkisini gösterin (ör. kuru ottan kesif yeme geçiş günü). Bu, sistemin değişimi yakaladığının kanıtı olur. |
| K8 | LoRa sinyali ağıl içinde zayıf | Anteni yükseğe alın, alıcıyı ağılın ortasına koyun, yayılma faktörünü (SF) artırın. Mera için birkaç km menzil beklenir, ağıl içi sorun olmaz. |
| K9 | Nano 33 BLE Sense stokta yok veya pahalı | Seeed XIAO nRF52840 Sense, ya da ESP32-S3 + INMP441 + MPU6050 kombinasyonu. |
| K10 | Jüri "koyunun sesi değil, yanındakinin sesi" diyor | Kontak mikrofon ve iki mikrofon arası enerji oranı ile kendi/yabancı ses ayrımı. Bunu ölçüp gösterin. |
| K11 | Etik kurul "deney" sayıyor ve uzun sürüyor | Çalışma girişimsiz. Kurul onayı gecikirse sadece kendi hayvanlarıyla çalışan üretici çiftliğinde, üreticinin rutin uygulaması (tasma takmak) kapsamında olup olmadığını kurula sorun. **Kurul onayı olmadan hayvanlı aşamaya başlamayın.** |
| K12 | Sıcak havada kutu aşırı ısınıyor | Açık renk kutu, gölgede kalan alt konum, pil koruma kartının sıcaklık kesmesi. |

---

## 11. Jüri soru bankası

**S1. Sığırlar için bu ürünler zaten var, neden koyun?**
C: Derleme açıkça koyun için ticari sensör olmadığını ve sığır sensörlerinin
koyun anatomisine uymadığını söylüyor. Türkiye'de ~47 milyon koyun ve ~11
milyon keçi var ve bu hayvanlar küçük işletmelerde. Pahalı sığır ürünleri bu
üreticiye uygun değil.

**S2. Neden ses? İvmeölçer yetmez mi?**
C: İvme, baş hareketi ve yürümeyi iyi ayırır ama çiğnemenin ritmini ve
yeme/geviş farkını sesten daha iyi yakalarız. İkisini birlikte kullanıyoruz,
karşılaştırma sonuçları şöyle: [sonuç].

**S3. Neden kontak mikrofon?**
C: Hava mikrofonu rüzgârı, yan hayvanı ve meleme seslerini de alıyor. Kontak
mikrofon titreşimi doğrudan çeneden alıyor. Karşılaştırmamız: [AS1 sonucu].

**S4. Neden cihaz üzerinde çıkarım (TinyML)? Sesi buluta gönderseniz?**
C: Merada internet yok, LoRa ile ses gönderilemez (bant genişliği çok düşük).
Ayrıca sürekli ses göndermek pili birkaç saatte bitirir. Cihaz sadece özet
gönderiyor: 15 dakikada 8 bayt.

**S5. Modeliniz başka sürüde, başka ırkta çalışır mı?**
C: Hayvan bazlı çapraz doğrulama yaptık, yani model hiç görmediği hayvanda test
edildi. Farklı ırk ve çiftliklerde test etmek gelecek çalışmamız.

**S6. Geviş süresi düştüğünde hayvan gerçekten hasta mı?**
C: Literatürde geviş süresindeki düşüşün birçok sağlık sorununa eşlik ettiği
biliniyor (sığırda güçlü kanıt var). Biz uyarı veriyoruz, tanıyı veteriner
koyuyor. Sistemin amacı "kontrol edilmesi gereken hayvanı" işaretlemek.

**S7. Bütün sürü aynı anda gevişi azaltırsa?**
C: Sürü medyanına göre normalleştirme yapıyoruz. Toplu düşüş yem, hava veya
stres kaynaklıdır ve ayrı bir "sürü uyarısı" olarak gösteriliyor.

**S8. Tasma hayvana zarar veriyor mu?**
C: Ağırlığı <250 g, yetişkin koyun ağırlığının binde birkaçı. Kopma klipsi var.
Günlük deri kontrolü yaptık, tahriş gözlemlemedik / şunu gözlemledik.

**S9. Pil ömrü ne kadar?**
C: Ölçtüğümüz ortalama akım [x] mA, tahmini [y] gün. Sahada [z] gün çalıştı.

**S10. Üretici bu sistemi nasıl kullanacak?**
C: Telegram mesajı veya SMS. Uygulama kurmak gerekmiyor. Mesaj hayvan
numarasını ve önerilen eylemi içeriyor.

**S11. Maliyet?**
C: Tasma başına ~[x] $. Seri üretimde, özel PCB ile [y] $'a iner. Ticari sığır
tasmalarının çok altında.

**S12. Veri setinizi paylaşacak mısınız?**
C: Evet, anonim (zaten kişisel veri yok) etiketli veri setini açık lisansla
yayımlıyoruz. Bildiğimiz kadarıyla koyun geviş sesi için açık bir veri seti yok.

**S13. Etiketlerinize neden güvenelim?**
C: İki bağımsız etiketleyici, Cohen's kappa = [x].

---

## 12. Sunum önerileri
- **Açılış:** Bir koyun sürüsü videosu ve "Bu sürüde hangi hayvan hasta? Çoban
  da bilmiyor, çünkü hayvanlar hastalığı saklar" cümlesi. (Avlanan hayvanların
  zayıflığı gizleme eğilimi literatürde bilinen bir kavramdır, rapora koyarsanız
  kaynak bulun.)
- **Demo:** Tasmayı kendi çenenize takın, sakız çiğneyin, ekranda "GEVİŞ"
  yazsın. Sonra konuşun, "DİĞER" yazsın. Jüri bunu unutmaz.
- **Grafikler:** Bir hayvanın 24 saatlik geviş/yeme/dinlenme zaman çizelgesi
  (renkli şerit), kontak vs hava mikrofonu karşılaştırma grafiği, karışıklık
  matrisi, anomali örneği.

---

## 13. Kaynaklar
- [Rumination Detection in Sheep: A Systematic Review (2023)](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC10740880/)
- [Gordon – The act of rumination (Journal of Agricultural Science)](https://www.cambridge.org/core/journals/journal-of-agricultural-science/article/act-of-rumination/E4CF60617D8D20B3C9A27E29836DC697)
- [Geviş ve yeme davranışı derlemesi (Frontiers in Animal Science 2022)](https://www.frontiersin.org/journals/animal-science/articles/10.3389/fanim.2022.1047829/pdf)
- [Sığırda yeme ve geviş aktivitesi üzerine güncel bakış](https://www.webpages.uidaho.edu/ruminant_nutrition/Optional%20Reading%20Materials/Current%20perspectives%20on%20eating%20and%20rumination%20activity%20in%20dairy%20cows.pdf)
- [Hayvan üstü akustik kayıt cihazları (PMC)](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC3728944/)
- [Northwestern – sığır mekano-akustik sensör](https://rogersgroup.northwestern.edu/files/2026/bovinedevice.pdf)
- [Hayvancılık için çok modlu TinyML (arXiv)](https://arxiv.org/html/2504.11467v3)
- [TÜİK 2025 hayvan sayıları haberi](https://www.dha.com.tr/gundem/tuik-buyukbas-sayisi-yuzde-4-3-kucukbas-yuzde-5-4-artti-2815796)
- [Küçükbaş Tarım Ürünleri Piyasaları Raporu – TEPGE Temmuz 2025](https://arastirma.tarimorman.gov.tr/tepge/Belgeler/PDF%20Tarım%20Ürünleri%20Piyasaları/2025-Temmuz%20Tarım%20Ürünleri%20Raporu/Küçükbaş%20Tarım%20Ürünleri%20Piyasaları%20Raporu%20Temmuz-2025.pdf)
