# Proje 3 — Otizmli Öğrenciler İçin Sınıf Duyusal Ortam Ölçer (Titreşim Odaklı)

**Önerilen alan:** Sosyal Yenilikçilik ve Girişimcilik · **Alternatif:** Eğitim

---

## 0. Tek cümlede proje

> "Sınıflardaki gözle görülmeyen ışık titreşimini (flicker), gürültüyü, ışık
> seviyesini ve hava kalitesini ölçüp tek bir 'Duyusal Yük İndeksi'ne çeviren
> ve öğretmene somut iyileştirme önerisi veren düşük maliyetli bir cihaz."

### Özgün yön (tek cümle)
> "Okullardaki duyusal denetim listeleri titreşimi sadece 'lamba titriyor mu?'
> diye gözle kontrol ediyor. Biz gözle görülmeyen titreşimi IEEE 1789
> standardına göre ölçen ve diğer duyusal etkenlerle birlikte uzman görüşüne
> dayalı bir indekse çeviren ilk okul aracını öneriyoruz."

---

## 1. Bilimsel arka plan

### 1.1 Otizm ve duyusal hassasiyet
- DSM-5'te otizm tanı ölçütleri arasında **duyusal girdilere aşırı veya az
  tepki** (B4 ölçütü) yer alır. Yani duyusal farklılık tanının parçasıdır.
- Çalışmaların çoğu otizmli bireylerde duyusal farklılıkların çok yaygın
  olduğunu bildirir. **Oran için rapora koyacağınız kaynağı okuyun**, oranlar
  çalışmadan çalışmaya değişiyor.
- Sınıfta aşırı duyusal yük: dikkat dağınıklığı, kulak kapama, ağlama krizi,
  sınıftan kaçma gibi davranışlarla ilişkilendirilir.

### 1.2 Işık titreşimi (flicker) nedir?
- Şebeke 50 Hz olduğu için lambalar saniyede **100 kez** parlayıp söner
  (alternatif akımın her yarım dalgasında bir).
- **Eski manyetik balastlı floresanlar:** Belirgin 100 Hz titreşim.
- **Ucuz LED armatürler:** Sürücü devresi kötüyse ya 100 Hz'de yüksek oranlı
  titreşim, ya da dimmer için kullanılan **PWM** nedeniyle birkaç yüz Hz ile
  birkaç kHz arası titreşim.
- **Gözle görülür titreşim** yaklaşık 60–80 Hz'in altında algılanır. Daha
  yüksek frekanslar gözle görülmez, ancak:
  - **Stroboskopik etki:** Hareket eden nesneler kesik kesik görünür.
  - **Hayalet dizi (phantom array):** Göz hareket ettiğinde ışık kaynağı
    noktalar halinde görünür.
  - Baş ağrısı, göz yorgunluğu gibi etkilerle ilişkilendirilir.
- Hassas bireyler bu etkilerden daha çok etkileniyor olabilir. Bu, raporda
  **hipotez** olarak sunulmalı, kesin bilgi olarak değil.

### 1.3 IEEE 1789-2015 — titreşim risk sınıflandırması
**Titreşim yüzdesi (modülasyon yüzdesi):**

```
Mod% = 100 × (Lmax − Lmin) / (Lmax + Lmin)
```

**Titreşim indeksi:** Bir periyottaki ışık eğrisinin ortalamanın üstünde kalan
alanının toplam alana oranı (0–1).

**Standardın önerdiği sınırlar (f = titreşim frekansı, Hz):**

| Frekans | Düşük risk sınırı | Gözlemlenebilir etki yok (NOEL) sınırı |
|---|---|---|
| f < 90 Hz | Mod% < 0,025 × f | Mod% < 0,01 × f |
| 90 ≤ f ≤ 1250 Hz | Mod% < 0,08 × f | Mod% < 0,0333 × f (3000 Hz'e kadar) |
| f > 1250 Hz | Sınır yok (düşük risk) | 3000 Hz üstü sınır yok |

**Örnek:** 100 Hz'de düşük risk için Mod% < 8, NOEL için Mod% < 3,33.
Eski floresanlarda Mod% sıklıkla bunun üzerindedir.

> ⚠️ Bu tabloyu standardın kendisinden veya güvenilir bir özetinden doğrulayın.
> Standart metni ücretli olabilir, ancak üniversite kütüphanesi IEEE Xplore
> erişimi sağlıyorsa oradan okuyun.

### 1.4 Diğer duyusal ve çevresel etkenler (referans değerler)
| Etken | Referans | Kaynak |
|---|---|---|
| Sınıf arka plan gürültüsü | Ders sırasında LAeq ≤ 35 dB(A) | WHO Toplumsal Gürültü Rehberi (1999) |
| Sınıf aydınlatması | ~300 lx (yetişkin/akşam eğitimi için 500 lx) | EN 12464-1 |
| CO₂ | ~1000 ppm üstü yaygın olarak "havalandırma gerekli" eşiği | Çeşitli iç hava kalitesi kılavuzları |
| Renk sıcaklığı | Standart sınır yok, ama soğuk beyaz (>5000 K) bazı bireylerde rahatsızlık bildirimleri var | İndekste düşük ağırlıkla |

Türkiye'deki okullarda bu değerlerin genellikle aşıldığı bilinir. Sizin ölçüm
sonuçlarınız bu konuda **yerel bir veri** üretecek.

---

## 2. Literatür ve farkımız

| Çalışma / araç | Ne yapmış | Eksik yönü | Bizim farkımız |
|---|---|---|---|
| Otizmli çocuklar için IoT ortam + fizyoloji izleme (Sensors 2022) | Sıcaklık, nem, ışık, gürültü + fizyolojik sinyal, 1 Hz | Titreşim yok, 1 Hz ile ölçülemez | kHz düzeyinde örnekleme ile titreşim |
| İngiltere duyusal denetim listeleri (AET, Suffolk, Solihull) | Öğretmen elle dolduruyor | Titreşim gözle kontrol ediliyor | Ölçüme dayalı, nesnel |
| Çin'de otizm sınıflarında gürültü ölçümü | 18 sınıfta LAeq | Sadece gürültü | Çoklu etken + indeks |
| Suudi Arabistan 2026 — hava kalitesi/gürültü ve davranış | İlişki incelenmiş | Titreşim yok | Titreşim + öneriler |
| Ticari titreşim ölçerler | Laboratuvar/aydınlatma sektörü | Pahalı, okul için değil | Ucuz, okul odaklı, yorum ve öneri üretiyor |

---

## 3. Araştırma soruları ve hipotezler

| # | Soru | Hedef |
|---|---|---|
| AS1 | Düşük maliyetli fotodiyot devresi, titreşim yüzdesini referans ölçüme göre doğru ölçebilir mi? | Mutlak hata ≤ 2 yüzde puanı, frekans hatası ≤ %1 |
| AS2 | Ses seviyesi ölçümü kalibre edilmiş ses seviye ölçere göre doğru mu? | ≤ ±2 dB(A) |
| AS3 | Ölçülen sınıfların ne kadarında IEEE 1789'a göre "risk" bölgesinde titreşim var? | Betimsel saha bulgusu |
| AS4 | Uzman görüşüyle oluşturulan Duyusal Yük İndeksi tutarlı mı? | AHP tutarlılık oranı < 0,10 |
| AS5 (isteğe bağlı) | İndeks, öğretmenin gözlediği duyusal kaynaklı davranışlarla ilişkili mi? | Korelasyon (izin gerektirir) |

---

## 4. Sistem mimarisi

```
┌───────────────────────── ÖLÇÜM CİHAZI (sınıf başına) ─────────────────────┐
│ ESP32-S3 (Arduino IDE)                                                    │
│  ├─ BPW34 fotodiyot → TIA (op-amp) → ADC  : titreşim, 20–40 kHz örnekleme │
│  ├─ INMP441 (I²S)                          : ses seviyesi dB(A)           │
│  ├─ BH1750 (I²C)                           : aydınlık (lx)                │
│  ├─ TCS34725 (I²C)                         : renk sıcaklığı (K)           │
│  ├─ SCD40 (I²C)                            : CO₂, sıcaklık, nem           │
│  └─ USB besleme (sınıfta prize takılı) veya powerbank                     │
└────────────────┬──────────────────────────────────────────────────────────┘
                 │ Wi-Fi (MQTT), 1 dk'da bir özet + anlık olaylar
┌────────────────▼──────────────── OKUL SUNUCUSU ───────────────────────────┐
│ Raspberry Pi 4: Mosquitto (MQTT) + InfluxDB/SQLite + web paneli           │
│  ├─ Sınıf bazlı Duyusal Yük İndeksi                                       │
│  ├─ Haftalık PDF raporu (öğretmen/idare için)                             │
│  └─ Öneri motoru: "3. armatür yüksek riskli, değiştirilmesi önerilir"     │
└───────────────────────────────────────────────────────────────────────────┘
```

### 4.1 Titreşim ölçüm devresi (projenin kalbi)
```
          Rf (100k–1M, ışık seviyesine göre)
        ┌────/\/\/───┐
        │   Cf (pF)  │
        ├────||──────┤
        │            │
 BPW34  │   ┌──────┐ │
  ─|<───┴──►│ −    │ │
            │  OPA ├─┴──► Vout → ADC (ESP32-S3)
     Vref──►│ +    │
            └──────┘
```
- **Transempedans yükselteç (TIA):** Fotodiyot akımını gerilime çevirir.
  `Vout = Vref + I_pd × Rf`.
- **Op-amp seçimi:** Düşük gürültülü, raydan raya, birkaç MHz bant genişliği
  (ör. MCP6022, OPA344). Cf, salınımı önlemek için küçük bir kapasitör.
- **Rf seçimi:** Sınıf aydınlığında (~300 lx) çıkış ADC aralığının ~%70'ine
  çıkacak şekilde deneyerek belirleyin. Farklı ışık seviyeleri için 2–3 kademeli
  anahtarlı Rf yapılabilir.
- **Spektral uyum:** BPW34 kızılötesine de duyarlıdır. Mutlak lüks ölçümü için
  BH1750 kullanıyoruz. Titreşim **oransal** bir ölçü olduğu için BPW34'ün
  spektral yanıtı titreşim yüzdesini çok etkilemez, ama sınırlılık olarak yazın.
- **Örnekleme:** PWM titreşimlerini (birkaç kHz) yakalamak için en az 20 kHz,
  tercihen 40 kHz. ESP32-S3'ün sürekli (DMA) ADC modu kullanılır. Yetmezse
  harici SPI ADC (ör. MCP3202, 100 ksps) kullanın.
- **Ölçüm protokolü:** Cihaz masa yüksekliğinde, armatüre doğru, 2 sn kayıt,
  her armatür altında ayrı ölçüm (armatür bazlı öneri için).

### 4.2 Ses ölçümü
- INMP441 dijital MEMS mikrofon, I²S, 48 kHz.
- A-ağırlıklı filtre + LAeq hesaplama. Açık kaynaklı **esp32-i2s-slm** projesi
  (ESP32 ile ses seviye ölçer) bunu INMP441 için yapıyor, inceleyin.
- **Kalibrasyon:** Sınıf 2 bir ses seviye ölçerle aynı noktada, 94 dB kalibratör
  veya pembe gürültü kaynağıyla ofset belirlenir.
- **Gizlilik:** Ses kaydedilmez, sadece seviye ve "ani gürültü olayı" sayısı
  tutulur (ör. 1 sn içinde ortalamanın 15 dB üstüne çıkış).

---

## 5. Yazılım

### 5.1 ESP32-S3 — titreşim ölçümü (iskelet)
Arduino-ESP32 çekirdek 3.x'teki sürekli ADC API'si kullanılır. API adlarını
kurulu sürümünüzün belgelerinden doğrulayın.

```cpp
#include <Arduino.h>
#include <arduinoFFT.h>

#define PD_PIN 1                  // fotodiyot TIA çıkışı (ADC1 kanalı)
#define FS 40000                  // Hz
#define N 4096                    // ~0,1 sn pencere, frekans çözünürlüğü ~9,8 Hz

double vReal[N], vImag[N];
ArduinoFFT<double> FFT(vReal, vImag, N, FS);

volatile bool adcDone = false;
void ARDUINO_ISR_ATTR onAdc() { adcDone = true; }

void setup() {
  Serial.begin(115200);
  analogContinuousSetWidth(12);
  analogContinuousSetAtten(ADC_11db);
  uint8_t pins[] = {PD_PIN};
  analogContinuous(pins, 1, 1, FS, &onAdc);
  analogContinuousStart();
}

int collect() {
  int n = 0;
  while (n < N) {
    if (!adcDone) continue;
    adcDone = false;
    adc_continuous_data_t *res = nullptr;
    if (analogContinuousRead(&res, 0)) {
      vReal[n] = res[0].avg_read_raw;
      vImag[n] = 0;
      n++;
    }
  }
  return n;
}

void loop() {
  collect();

  double mx = vReal[0], mn = vReal[0], sum = 0;
  for (int i = 0; i < N; i++) {
    mx = max(mx, vReal[i]); mn = min(mn, vReal[i]); sum += vReal[i];
  }
  double mean = sum / N;
  // TIA çıkışı Vref ofseti içerir. Sensörün üstü tamamen kapalıyken okunan
  // değeri (DARK_RAW) bir kez ölçüp sabit olarak yazın ve çıkarın.
  // Çıkarmazsanız Mod% olduğundan düşük çıkar.
  const double DARK_RAW = 0;          // kendi ölçtüğünüz değerle değiştirin
  double modPct = 100.0 * (mx - mn) / ((mx - DARK_RAW) + (mn - DARK_RAW));

  for (int i = 0; i < N; i++) vReal[i] -= mean;   // DC'yi çıkar
  FFT.windowing(FFTWindow::Hann, FFTDirection::Forward);
  FFT.compute(FFTDirection::Forward);
  FFT.complexToMagnitude();
  double fDom = FFT.majorPeak();

  Serial.printf("f=%.1f Hz  Mod%%=%.2f\n", fDom, modPct);
  delay(1000);
}
```

> **Önemli:** Örnekleme hızı 40 kHz iken tek kanallı sürekli okumada her
> callback birden fazla örnek içerebilir. Yukarıdaki kod her callback'te tek
> bir ortalama alıyor, bu da efektif hızı düşürür. Gerçek uygulamada ham DMA
> tamponunu doğrudan okuyun veya ESP-IDF'nin `adc_continuous_read()`
> fonksiyonunu kullanın. **Örnekleme hızını bilinen bir sinyalle (fonksiyon
> üreteci) mutlaka doğrulayın.** Jüri "örnekleme hızınızı nasıl doğruladınız?"
> diye sorabilir.

### 5.2 IEEE 1789 sınıflandırma (Python, Pi tarafında)
```python
def ieee1789(f_hz: float, mod_pct: float) -> str:
    if f_hz > 3000:
        return "Gözlemlenebilir etki yok"
    noel = 0.01 * f_hz if f_hz < 90 else 0.0333 * f_hz
    if f_hz < 90:
        low = 0.025 * f_hz
    elif f_hz <= 1250:
        low = 0.08 * f_hz
    else:
        low = float("inf")
    if mod_pct <= noel:
        return "Gözlemlenebilir etki yok"
    if mod_pct <= low:
        return "Düşük risk"
    return "Risk"

assert ieee1789(100, 2) == "Gözlemlenebilir etki yok"
assert ieee1789(100, 5) == "Düşük risk"
assert ieee1789(100, 30) == "Risk"
```

### 5.3 Duyusal Yük İndeksi — AHP ile ağırlık belirleme
**Adımlar:**
1. Etkenler: Titreşim (T), Gürültü (G), Aydınlık uygunluğu (A), CO₂ (C), Renk sıcaklığı (R).
2. 5–10 uzmana (özel eğitim öğretmeni, ergoterapist, çocuk psikiyatrisi
   akademisyeni) ikili karşılaştırma anketi: "Titreşim mi gürültü mü otizmli bir
   öğrenci için daha rahatsız edicidir? 1–9 ölçeğinde."
3. Her uzmanın matrisinden ağırlık vektörü hesaplanır. Tutarlılık oranı
   (CR) < 0,10 olmayanlar yeniden sorulur.
4. Uzman ağırlıklarının geometrik ortalaması alınır.

```python
import numpy as np

RI = {1: 0, 2: 0, 3: 0.58, 4: 0.90, 5: 1.12, 6: 1.24, 7: 1.32}

def ahp(M):
    M = np.asarray(M, dtype=float)
    vals, vecs = np.linalg.eig(M)
    k = np.argmax(vals.real)
    w = np.abs(vecs[:, k].real); w /= w.sum()
    n = len(M)
    ci = (vals[k].real - n) / (n - 1)
    cr = ci / RI[n] if RI[n] else 0
    return w, cr

# Sadece biçim örneği: bu sayılar uydurmadır, gerçek değerler uzman anketinden gelecek
M = [[1,   2,   5,   4,   6],
     [1/2, 1,   4,   3,   5],
     [1/5, 1/4, 1,   1/2, 2],
     [1/4, 1/3, 2,   1,   3],
     [1/6, 1/5, 1/2, 1/3, 1]]
w, cr = ahp(M)
```

5. Her etken 0–100 arası bir "rahatsızlık puanına" çevrilir (normalizasyon):
   - Titreşim: "Gözlemlenebilir etki yok" = 0, "Düşük risk" = 50, "Risk" = 100
     (veya sürekli bir fonksiyon: Mod% / düşük risk sınırı).
   - Gürültü: 35 dB(A) → 0, 65 dB(A) ve üstü → 100, arası doğrusal.
   - Aydınlık: 300–500 lx → 0, uzaklaştıkça artan.
   - CO₂: ≤ 800 ppm → 0, ≥ 2000 ppm → 100.
6. **İndeks = Σ (ağırlık × puan).** Sonuç 0–100.

> Normalizasyon eşiklerini raporda gerekçelendirin (WHO, EN 12464-1, IEEE 1789).
> Gerekçesiz eşik jüride sorulur.

### 5.4 Öneri motoru (kural tabanlı)
| Koşul | Öneri |
|---|---|
| Armatürde "Risk" titreşim | "Armatür X'in sürücüsü/lambası değiştirilmeli (titreşimsiz sürücülü LED önerilir)." |
| LAeq > 45 dB(A) ders sırasında sürekli | "Akustik panel, masa-sandalye ayağına keçe, kapı/pencere sızdırmazlığı" |
| Ani gürültü olayı sık | "Zil sesinin seviyesini kontrol edin; koridor gürültüsü için kapı contası" |
| CO₂ > 1000 ppm | "Her ders arası 5 dk havalandırma" |
| Aydınlık < 300 lx | "Aydınlatma yetersiz" |
| Renk sıcaklığı > 5000 K ve öğretmen rahatsızlık bildiriyor | "Daha sıcak renk sıcaklığında lamba denenebilir" |

---

## 6. Deney protokolleri

### 6.1 Aşama 0 — Laboratuvar doğrulama (AS1, AS2)
**Titreşim:**
1. LED'i fonksiyon üreteci + MOSFET ile 50, 100, 200, 500, 1000, 2000 Hz'de ve
   %10, 25, 50, 75, 100 modülasyonda sür.
2. Referans: Hızlı fotodiyot + osiloskop (laboratuvar), mümkünse ticari bir
   titreşim ölçer (aydınlatma firmaları veya üniversite laboratuvarı).
3. Her kombinasyonda cihaz ölçümü ile referansı karşılaştır.
4. Gerçek lambalar: eski floresan, ucuz LED ampul, kaliteli LED panel, akkor
   ampul (titreşimi en düşük referans), telefon ekranı (PWM'li olabilir).

**Ses:**
1. Sınıf 2 ses seviye ölçer ile aynı noktada pembe gürültü, 40–90 dB arası 6
   seviye.
2. Fark tablosu ve Bland-Altman.

### 6.2 Aşama 1 — Saha ölçümü (AS3)
- **Hedef:** 10–20 sınıf. Farklı okul türleri: özel eğitim sınıfı, kaynaştırma
  sınıfı, normal sınıf, üniversite dersliği (karşılaştırma için).
- **Her sınıf için:**
  - Her armatür altında titreşim ölçümü (anlık, 2 sn × 3 tekrar).
  - 1 hafta (en az 3 gün) sürekli kayıt: gürültü, aydınlık, CO₂ (1 dk'lık
    özetler).
  - Sınıf bilgileri: pencere yönü, öğrenci sayısı, aydınlatma tipi, perde var/yok.
- **Çıktı:** "Ölçülen N armatürün %X'i IEEE 1789'a göre risk bölgesinde",
  "Sınıfların %Y'sinde ders sırasında ortalama gürültü 35 dB(A)'nın üstünde".

### 6.3 Aşama 2 — Uzman anketi (AS4)
- 5–10 uzman, AHP ikili karşılaştırma formu (Google Forms olmaz çünkü yurt dışı
  sunucu; ya basılı form ya da üniversitenin anket sistemi).
- Ayrıca uzmanlara "Bu indeks ve öneriler sizin için anlamlı mı?" diye 5'li
  Likert kullanılabilirlik anketi (SUS ölçeği de olabilir).

### 6.4 Aşama 3 (isteğe bağlı) — Davranış ilişkisi (AS5)
- Öğretmen, ders saatlerine göre basit bir gözlem formu doldurur: "Bu derste
  duyusal kaynaklı olduğunu düşündüğünüz huzursuzluk oldu mu? (0–3)".
- **Çocuk adı/kimliği yok**, sadece sınıf + ders saati düzeyinde veri.
- İndeks ile gözlem puanı arasında Spearman korelasyonu.
- MEB araştırma izni + etik kurul gerektirir. Zaman yetmezse çıkarın.

### 6.5 Aşama 4 (en güçlü kanıt, imkân olursa) — Müdahale
- Bir sınıfta riskli armatürler değiştirilir (okul idaresinin kararıyla).
- Önce/sonra ölçüm + öğretmen gözlemi. Tek sınıf bile güçlü bir vaka sunar.

---

## 7. İstatistik analiz planı
| Analiz | Yöntem |
|---|---|
| Titreşim doğruluğu | Mutlak hata, Bland-Altman, frekans hatası (%) |
| Ses doğruluğu | Ortalama fark ± SD, Bland-Altman |
| Saha bulgusu | Oranlar ve %95 güven aralığı (Wilson yöntemi) |
| Okul türleri arası fark | Kruskal-Wallis |
| AHP | Ağırlıklar, CR, uzmanlar arası uyum (Kendall's W) |
| İndeks-davranış ilişkisi | Spearman ρ (sınıf-ders saati düzeyinde) |

---

## 8. Bütçe (yaklaşık dolar)

| Kalem | Adet | Birim ($) | Not |
|---|---|---|---|
| ESP32-S3 DevKit | 4 (3 + 1 yedek) | 8–15 | |
| BPW34 + op-amp + pasifler + PCB | 4 set | 5–10 | |
| INMP441 | 4 | 3–6 | |
| BH1750 | 4 | 2–4 | |
| TCS34725 | 4 | 5–10 | |
| SCD40 | 4 | 25–45 | En pahalı sensör, isteğe bağlı |
| 3D baskı kutu, powerbank | 4 | 10–20 | |
| Raspberry Pi 4 + SD + güç | 1 | 70–90 | |
| Referans cihazlar (ödünç alınabilir) | — | — | Ses seviye ölçer, osiloskop, fonksiyon üreteci, lüksmetre: bölüm laboratuvarından |
| **Toplam** | | **~250–450 $** | |

---

## 9. İş paketleri

| İP | İçerik | Süre | Çıktı |
|---|---|---|---|
| İP1 | Literatür, IEEE 1789 erişimi, MEB izni + etik başvurusu | Ay 1–2 | Başvurular |
| İP2 | TIA devresi + titreşim yazılımı | Ay 1–2 | Prototip |
| İP3 | Ses, ışık, CO₂ entegrasyonu | Ay 2 | Tam cihaz |
| İP4 | Laboratuvar doğrulama | Ay 2–3 | AS1–AS2 |
| İP5 | Pi sunucu, panel, PDF rapor, öneri motoru | Ay 2–4 | Yazılım |
| İP6 | Uzman AHP anketi | Ay 3–4 | Ağırlıklar |
| İP7 | Saha ölçümleri | Ay 3–5 | AS3 bulguları |
| İP8 | (İsteğe bağlı) davranış/müdahale | Ay 4–6 | AS5 |
| İP9 | İş modeli, rapor, sunum | Sürekli | Teslim |

---

## 10. İş modeli (Sosyal Yenilikçilik ve Girişimcilik alanı için önemli)

| Bileşen | İçerik |
|---|---|
| Müşteri segmentleri | Özel eğitim okulları, RAM'lar, özel eğitim ve rehabilitasyon merkezleri, otizm dernekleri, belediyeler, okul yapan hayırseverler/vakıflar |
| Değer önerisi | Ucuz, nesnel, anlaşılır rapor ve somut öneri |
| Gelir modeli | (1) Cihaz kiralama + ölçüm/rapor hizmeti, (2) belediye/vakıf sponsorluğuyla ücretsiz "okul tarama kampanyası", (3) açık kaynak cihaz + ücretli danışmanlık |
| Ortaklar | Aydınlatma firmaları (titreşimsiz ürün önerisi), otizm dernekleri, üniversite |
| Etki ölçütü | Taranan sınıf sayısı, değiştirilen armatür sayısı, öğretmen memnuniyeti |

---

## 11. Senaryolar ve B planları

| # | Senaryo | Ne yapılır |
|---|---|---|
| O1 | MEB araştırma izni gelmiyor | Üniversite derslikleri, özel eğitim ve rehabilitasyon merkezleri (özel kurumlar, MEB'e bağlı ama izin süreci farklı olabilir), otizm derneklerinin binaları, kütüphaneler. |
| O2 | ESP32-S3 ADC hızı yetmiyor / gürültülü | Harici SPI ADC (MCP3202). Analog toprak ayrımı, kısa kablolar, kalkanlı fotodiyot. |
| O3 | Referans titreşim ölçer bulunamıyor | Fonksiyon üreteciyle bilinen modülasyonda LED (kendi referansınızı oluşturursunuz) + osiloskop. Bu yeterli bir doğrulama yöntemidir. |
| O4 | Sahada hiç riskli titreşim çıkmıyor | Bu da bir bulgudur ("ölçülen okullarda LED dönüşümü sonrası titreşim düşük"). İndeksin diğer bileşenleri (gürültü, CO₂) sonuçları taşır. Ayrıca farklı lamba türlerinin laboratuvar karşılaştırması tek başına değerli. |
| O5 | Uzmanlar ankete katılmıyor | Otizm dernekleri, üniversitelerin özel eğitim bölümleri, ergoterapi bölümleri. 5 uzman bile AHP için yeterlidir. Tutarlılık oranı ile kaliteyi gösterin. |
| O6 | Jüri "sadece bir sensör kutusu" diyor | Üç farkı vurgulayın: (1) kHz düzeyinde titreşim ölçümü ve IEEE 1789 sınıflandırması, (2) uzman görüşüne dayalı indeks, (3) somut öneri motoru + saha bulgusu. |
| O7 | Öğretmenler cihazı kapatıyor / yerini değiştiriyor | Cihazı küçük, sessiz, ışıksız yapın. Öğretmene ne yaptığını anlatan kısa bir bilgi kartı bırakın. "Ses kaydetmiyor" vurgusu güveni artırır. |
| O8 | Okulda Wi-Fi yok veya kısıtlı | Cihaz SD karta yazsın, ya da Pi kendi erişim noktasını açsın. |
| O9 | Velilerden "sınıfa mikrofon koymuşlar" şikâyeti | Ses kaydedilmediğini, sadece seviye ölçüldüğünü anlatan veli bilgilendirme yazısı. Okul idaresiyle birlikte gönderin. |
| O10 | Jüri "titreşimin otizme etkisi kanıtlanmış mı?" diyor | "Kesin kanıt yok, bu yüzden 'risk faktörü' ve 'hipotez' diyoruz. Bizim katkımız, bu etkiyi araştırmak için gereken ölçüm aracını ucuzlatmak ve okullarda ilk saha verisini üretmek." |

---

## 12. Jüri soru bankası

**S1. Lambalar neden titreşir, LED'ler titreşmez mi?**
C: Şebeke 50 Hz, ışık 100 Hz'de dalgalanır. LED'ler sürücü devresine bağlıdır.
Kaliteli sürücü titreşimi bastırır, ucuz sürücü bastırmaz. PWM ile kısılan
LED'lerde kHz düzeyinde titreşim olur.

**S2. Gözle görülmeyen bir şey neden önemli?**
C: Stroboskopik etki ve hayalet dizi etkisi görülebilir frekansın üstünde de
algılanabilir. IEEE 1789 bu yüzden 3 kHz'e kadar risk sınırları tanımlıyor.

**S3. Neden telefon kamerasıyla ölçmüyorsunuz? (Bazı uygulamalar bunu yapıyor)**
C: Telefon kamerası kare hızı ve rolling shutter yüzünden titreşimi sadece
nitel gösterir, modülasyon yüzdesini ölçemez. Biz 40 kHz örnekleme ile nicel
ölçüyoruz. (İsterseniz ikisini karşılaştırın, güzel bir ek deney olur.)

**S4. Örnekleme hızınızı nasıl doğruladınız?**
C: Fonksiyon üreteciyle bilinen frekanslarda sürülen LED, FFT tepe frekansı ±[x] Hz.

**S5. Neden AHP? Ağırlıkları kendiniz verseniz?**
C: Kendi verdiğimiz ağırlıklar keyfi olurdu. AHP uzman görüşünü sistematik
toplar ve tutarlılığını ölçer (CR < 0,10).

**S6. Kaç uzman?**
C: [n]. AHP'de grup kararı için küçük uzman grupları yaygındır. Uzmanlar arası
uyumu Kendall's W ile gösterdik.

**S7. Çocuklardan veri topladınız mı?**
C: Hayır (veya sadece sınıf düzeyinde, kimliksiz öğretmen gözlemi, izinli).
Cihaz sadece ortamı ölçüyor.

**S8. Ses kaydı yapıyor musunuz?**
C: Hayır. Sadece desibel seviyesi ve ani gürültü sayısı tutuluyor. Kod açık,
denetlenebilir.

**S9. Sonuçlarınız okullar için ne söylüyor?**
C: [Saha bulgusu: "N armatürün %X'i riskli"]. Bu bulgu okul aydınlatma
alımlarında titreşim şartı konulması önerisine dayanak olabilir.

**S10. Bu bir girişime dönüşebilir mi?**
C: İş modeli slaytı.

**S11. Sadece otizmli öğrenciler mi?**
C: Hayır. Migren, epilepsi (fotosensitif), DEHB, disleksi olan öğrenciler ve
öğretmenler de titreşim ve gürültüden etkilenebilir. Ofisler ve hastaneler de
hedef. Ama başlangıç noktamız en hassas grup.

---

## 13. Sunum önerileri
- **Açılış demosu (çok etkili):** Jüriye telefonlarının kamerasını slow-motion
  modunda bir floresan veya ucuz LED'e tutmalarını önerin. Titreşim çizgileri
  görünür. Sonra cihazınızın aynı lambayı ölçüp "Risk" dediğini gösterin.
- Yanınıza iki lamba götürün: titreşimli (ucuz LED veya floresan) ve titreşimsiz
  (akkor veya kaliteli LED). Cihaz ikisini ayırsın.
- **Grafikler:** Lamba türlerine göre Mod%–frekans grafiği, üzerinde IEEE 1789
  bölgeleri. Bu grafik tek başına projeyi anlatır.

---

## 14. Kaynaklar
- [Otizmli çocuklar için IoT ortam izleme (PMC)](https://pmc.ncbi.nlm.nih.gov/articles/PMC9371185)
- [Sensors 2022 – duyusal ortam ve makine öğrenmesi](https://uhra.herts.ac.uk/id/eprint/9836/2/sensors_22_05803.pdf)
- [Sensors 2024 – ilgili çalışma (MDPI)](https://www.mdpi.com/1424-8220/24/22/7184)
- [Suffolk – Sensory audit tool](https://www.suffolk.gov.uk/asset-library/sensory-audit-tool-for-environments.pdf)
- [Solihull – SEND sensory audit](https://www.solihull.gov.uk/sites/default/files/2021-12/SEND-Sensory-audit-for-schools-and-classrooms.pdf)
- [Locala – Environmental sensory audit](https://www.locala.org.uk/fileadmin/Environmental_Sensory_Audit_and_Checklist_for_Schools_and_Classrooms.pdf)
- [Reading Üniversitesi – sınıf duyusal ortamı ve davranış tezi](https://centaur.reading.ac.uk/123849/1/Marcham_Thesis.pdf)
- [2026 – sınıf hava kalitesi/gürültü ve otizm davranışı](https://centaur.reading.ac.uk/129229/3/1-s2.0-S0269749126003623-main.pdf)
- IEEE Std 1789-2015, *Recommended Practices for Modulating Current in High-Brightness LEDs for Mitigating Health Risks to Viewers* — IEEE Xplore'dan okuyun.
- WHO, *Guidelines for Community Noise* (1999) — sınıf 35 dB(A).
- EN 12464-1 — iç mekân aydınlatma gereksinimleri.
- American Psychiatric Association, DSM-5 — otizm tanı ölçütleri (B4).
- esp32-i2s-slm (GitHub, açık kaynak ESP32 ses seviye ölçer) — INMP441 ile A-ağırlıklı ölçüm örneği.
