# Proje 4 — Kaynak Eğitiminde Ark Sesi ve Akımdan Anlık Geri Bildirim

**Önerilen alan:** Makine İmalatı ve Otomotiv · **Alternatif:** Eğitim

---

## 0. Tek cümlede proje

> "Elektrik ark kaynağı öğrenen öğrencinin kaynak yaparken çıkan sesi ve kaynak
> akımını anlık analiz edip hatalı ark boyu ve ilerleme hızı gibi hataları
> kaynak sırasında kaskın içindeki ışıkla bildiren, düşük maliyetli bir eğitim
> sistemi."

### Özgün yön (tek cümle)
> "Ark sesiyle kalite sınıflandırması sanayi robotları için yapılmış, kaynakçıya
> geri bildirim veren eski sistemler ise sadece akım ve gerilime bakıyor. Biz
> ses ve akımı birlikte kullanan, gerçek kaynak sırasında öğrenciye anlık
> geri bildirim veren ucuz bir sistem geliştiriyor ve eğitim etkisini kontrollü
> bir deneyle ölçüyoruz."

---

## 1. Bilimsel ve teknik arka plan

### 1.1 Örtülü elektrot ark kaynağı (SMAW / MMA) temelleri
- Elektrot ile iş parçası arasında elektrik arkı oluşur, elektrot erir ve
  dikişi doldurur. Elektrotun örtüsü yanarak koruyucu gaz ve cüruf oluşturur.
- Kaynak makinesi **sabit akım** karakteristiğindedir: Öğrenci ark boyunu
  değiştirince akım az, **gerilim çok** değişir.
- **IEC 60974-1 konvansiyonel yük gerilimi (MMA için):** U₂ = 20 + 0,04 × I₂
  (V, A). Örneğin 100 A'de ~24 V. Bu, "normal" ark geriliminin kabaca
  referansıdır.
- **Boşta çalışma gerilimi** (ark yokken) genellikle 50–80 V civarındadır.
  ⚠️ Ölçüm devresi bu gerilime dayanmalı.
- **Akım ayarı:** Elektrot çapına ve tipine göre üretici kutusunda yazar
  (örneğin 2,5 mm rutil elektrot için kabaca 60–90 A). Rapora koyacağınız
  değerleri kullandığınız elektrotun kutusundan alın.

### 1.2 Yaygın öğrenci hataları ve sinyal karşılıkları
| Hata | Sonucu | Akım/gerilim belirtisi | Ses belirtisi |
|---|---|---|---|
| **Ark çok uzun** | Sıçrama, gözenek (porozite), yanma oluğu | Gerilim yüksek, akım biraz düşük, kararsız | Yüksek, düzensiz, "patlama/tıslama" |
| **Ark çok kısa** | Elektrot yapışması, cüruf kalıntısı | Sık kısa devre (gerilim ~0'a düşer, akım sıçrar) | Boğuk, sık kesilme |
| **Çok hızlı ilerleme** | İnce, dar dikiş, eksik nüfuziyet | Belirgin değil (IMU gerekir) | Ses karakteri değişebilir |
| **Çok yavaş ilerleme** | Kalın dikiş, aşırı ısı girdisi | Belirgin değil | — |
| **Ark kesilmesi / sönmesi** | Dikişte süreksizlik | Akım sıfıra düşer, gerilim boşta değerine çıkar | Sessizlik |
| **İyi kaynak** | Düzgün dikiş | Kararlı gerilim, düzenli kısa devre deseni | "Kızartma/cızırtı" benzeri düzenli ses (ustalar bu benzetmeyi kullanır) |

> **Ustaların bilgisi:** Deneyimli kaynakçılar doğru arkı "tavada yağda kızaran
> pastırma sesi"ne benzetir. Projeniz bu sezgisel bilgiyi ölçülebilir hale
> getiriyor. Bu cümle sunumda çok iyi çalışır.

### 1.3 Kalite değerlendirme standardı: ISO 5817
- Ark kaynaklı birleştirmelerde **kusurlar için kalite seviyeleri:** B (yüksek),
  C (orta), D (düşük).
- Gözle değerlendirilebilen kusurlar: gözenek, yanma oluğu, aşırı dikiş
  yüksekliği, dikiş genişliği düzensizliği, sıçrama, krater, eksik dolgu.
- Etiketleme için bu standardın tablosunu kullanın. Eğitim kurumunun kaynak
  öğretmeni/ustası bu standarda aşinadır.

### 1.4 Problem büyüklüğü
- Kaynak, metal ve makine sektörlerinde en çok aranan mesleklerden biridir.
  **Rakam koymadan önce** İŞKUR İşgücü Piyasası Araştırması'nda kaynakçı
  açığına bakın.
- Kaynak eğitimi Mesleki ve Teknik Anadolu Liselerinde (metal teknolojisi
  alanı), MYO kaynak teknolojisi programlarında ve İŞKUR/halk eğitim kurslarında
  verilir. Öğretmen başına öğrenci sayısını ve atölye sayısını MEB
  istatistiklerinden alın.
- Ticari sanal kaynak simülatörleri pahalıdır ve gerçek ark oluşturmaz.

---

## 2. Literatür ve farkımız

| Çalışma | Ne yapmış | Eksik yönü | Bizim farkımız |
|---|---|---|---|
| MDPI Sensors 2026 — SMAW ark sesiyle kabul/ret sınıflandırması | Zaman-frekans + makine öğrenmesi | Eğitim/geri bildirim yok | Anlık geri bildirim |
| WAAM 2026 — ucuz elektret mikrofon + ResNet18 | Ucuz mikrofonla sınıflandırma | Katmanlı imalat, robotik | Elle kaynak, öğrenci |
| arXiv 2024 — ses + kamera ile robotik kaynak kusur tespiti | Gerçek zamanlı | Robotik, kamera pahalı/zor | Ses + akım, ucuz |
| ABD patenti US6242711 — ark kaynağı izleme | Akım/gerilim ile operatöre sesli uyarı | Ses analizi yok, makine öğrenmesi yok | Ses + akım birleşimi |
| ABD patenti US5306893 — Weld Acoustic Monitor | Sinir ağı + ark sesi | 1990'lar, endüstriyel | Ucuz, eğitim odaklı |
| Ticari sanal kaynak simülatörleri | Sanal ortamda hareket takibi | Gerçek ark yok, pahalı | Gerçek kaynak, ucuz |

---

## 3. Araştırma soruları ve hipotezler

| # | Soru | Hedef |
|---|---|---|
| AS1 | Ses + akım birleşimi, tek başına sesten veya akımdan daha iyi hata sınıflandırması yapar mı? | F1 artışı (öğrenci bazlı çapraz doğrulama) |
| AS2 | Sistem, gerçek zamanlı geri bildirim için yeterince hızlı mı? | Hata başlangıcından uyarıya < 0,5 sn |
| AS3 | Geri bildirim alan öğrencilerin dikiş kalitesi, almayanlara göre daha hızlı gelişir mi? | Gruplar arası kusur oranı farkı (etki büyüklüğü raporlanır) |
| AS4 | Öğrenciler sistemi kullanışlı buluyor mu? | SUS (Sistem Kullanılabilirlik Ölçeği) ≥ 68 |

---

## 4. Sistem mimarisi

```
┌─────────────────────────── KAYNAK MASASI ───────────────────────────────┐
│ [Kaynak makinesi] ──pense kablosu──┬──> [Pense + elektrot]              │
│                                    │                                     │
│              Split-core Hall akım sensörü (kablonun etrafına, temassız)  │
│                                    │                                     │
│  Gerilim ölçümü (isteğe bağlı): pense–şase arası, İZOLASYONLU devre      │
│                                    │                                     │
│  ESP32 (akım + gerilim, 5–10 kHz) ─┼── USB / ESP-NOW ──┐                 │
│  USB ses kartı + mikrofon (~1 m)  ─┼───────────────────┤                 │
│  (isteğe bağlı) IMU pense üzerinde ┘                   ▼                 │
│                                          Raspberry Pi 4                  │
│                                          ├─ Senkronizasyon               │
│                                          ├─ Özellik + sınıflandırma      │
│                                          ├─ Öğrenci seans kaydı          │
│                                          └─ Geri bildirim komutu ─┐      │
│                                                                   ▼      │
│                           Kask içi LED şeridi (yeşil/sarı/kırmızı)       │
│                           veya kemik iletimli kulaklık (kısa ton)        │
└──────────────────────────────────────────────────────────────────────────┘
                 Öğretmen paneli: öğrenci bazlı seans geçmişi ve ilerleme
```

### 4.1 Akım ölçümü
- **Split-core (açılabilir) Hall akım sensörü**, ≥200 A ölçüm aralığı. Kabloyu
  sökmeden etrafına takılır, kaynak devresine **elektriksel bağlantı yoktur**.
  Bu güvenlik açısından en önemli tasarım kararıdır.
- Kaynak makinesi DC veya AC olabilir. DC ölçebilen bir Hall sensörü seçin
  (akım trafosu tipi CT sensörler DC ölçmez).
- Çıkış genellikle 0–5 V veya 2,5 V ± x V'dir. ESP32 ADC'si 3,3 V'tur: gerilim
  bölücü ve koruma diyotları kullanın.
- Örnekleme: kısa devre olayları milisaniye mertebesindedir. 5–10 kHz yeterli.

### 4.2 Gerilim ölçümü (isteğe bağlı ama değerli)
⚠️ **Güvenlik:** Pense ile şase arası boşta 50–80 V olabilir. Bilgisayara veya
Raspberry Pi'ye **galvanik bağlantı olmamalı.**

Seçenekler (kolaydan zora):
1. **Hiç ölçmemek:** Sadece akım + ses ile başlayın. Kısa devreler akımda da
   görünür.
2. **Kablosuz izolasyon:** Pilli ayrı bir ESP32, yüksek dirençli gerilim
   bölücüyle pense–şase arasını ölçer ve veriyi ESP-NOW ile kablosuz gönderir.
   Bu ESP32'nin başka hiçbir yere kablo bağlantısı olmaz. Ucuz ve güvenli bir
   izolasyon yöntemi. (Ark yakınında yoğun elektromanyetik gürültü olur, metal
   kutu ile ekranlayın.)
3. **İzolasyonlu yükselteç** (ör. AMC1311 türü) veya **Hall etkili gerilim
   sensörü**: endüstriyel çözüm, daha pahalı.

Hangisini seçerseniz seçin, **elektronik bilen danışmanınıza devreyi onaylatın.**

### 4.3 Ses ölçümü
- USB ses kartı + elektret veya dinamik mikrofon, 16–44,1 kHz.
- Mikrofon kaynaktan ~1 m uzakta, sıçrayan çapağa karşı metal ızgara + köpük
  rüzgâr süngeri. Isıya dayanıklı konum.
- Atölyede başka kaynakçılar da çalışır. Bu yüzden **yönlü mikrofon** ve
  **akım tetiklemeli analiz** (sadece bu masada ark varken sesi işle) kullanın.
  Bu iki önlem "başkasının sesi" sorununun büyük kısmını çözer.

### 4.4 Geri bildirim arayüzü
- **Kask içi LED:** Kask camının kenarına, öğrencinin görüş alanının köşesine
  3 renkli LED. Kaynak camı çok koyu olduğu için LED parlak olmalı ama göz
  kamaştırmamalı. Renk yerine **yanıp sönme deseni** de kullanılabilir (renk
  körlüğü olan öğrenciler için).
- **Ses:** Kemik iletimli kulaklık, kısa ton. Atölye gürültüsünde kulaklık
  takmak iş güvenliği açısından tartışmalı olabilir: kurumun iş güvenliği
  sorumlusuna danışın.
- **Öğretmen paneli:** Her öğrencinin seans grafikleri, hata türü dağılımı,
  seanslar arası ilerleme.

---

## 5. Yazılım

### 5.1 ESP32 — akım örnekleme (iskelet)
```cpp
#include <Arduino.h>

#define I_PIN 34              // Hall sensör çıkışı (bölücüden sonra)
#define FS 5000               // Hz
#define BLOCK 250             // 50 ms'lik blok

hw_timer_t *timer = nullptr;
volatile uint16_t buf[BLOCK];
volatile int idx = 0;
volatile bool ready = false;

void IRAM_ATTR onTimer() {
  buf[idx++] = analogRead(I_PIN);  // basitlik için; yüksek hızda DMA tercih edin
  if (idx >= BLOCK) { idx = 0; ready = true; }
}

void setup() {
  Serial.begin(921600);
  analogReadResolution(12);
  timer = timerBegin(1000000);                 // 1 MHz taban (çekirdek 3.x API)
  timerAttachInterrupt(timer, &onTimer);
  timerAlarm(timer, 1000000 / FS, true, 0);
}

void loop() {
  if (!ready) return;
  ready = false;
  uint32_t t = millis();
  Serial.write(0xAA); Serial.write(0x55);      // çerçeve başlangıcı
  Serial.write((uint8_t*)&t, 4);
  Serial.write((uint8_t*)buf, sizeof(buf));
}
```
> `analogRead` kesme içinde yavaş olabilir. 5 kHz'de genellikle çalışır, ama
> zamanlamayı bilinen bir sinyalle doğrulayın. Arduino-ESP32 çekirdeği 2.x
> kullanıyorsanız zamanlayıcı API'si farklıdır (`timerBegin(0, 80, true)` vb.).

### 5.2 Kalibrasyon
- Kaynak makinesinin göstergesi kalibre değildir. **Referans:** DC akım
  ölçebilen bir pens ampermetre. 4–5 farklı akım ayarında sensör çıkışı ile
  pens ampermetre değeri → doğrusal regresyon (eğim + ofset).

### 5.3 Raspberry Pi — özellik çıkarma (iskelet)
```python
import numpy as np
import sounddevice as sd
from scipy.signal import stft

FS_I, FS_A = 5000, 16000
WIN_S = 0.5                                   # 500 ms karar penceresi

def current_features(i_amp):
    """i_amp: kalibre edilmiş akım (A), 0,5 sn"""
    arc_on = i_amp > 20
    if arc_on.mean() < 0.5:
        return None                            # ark yok
    i = i_amp[arc_on]
    d = np.diff(i_amp)
    shorts = np.sum(d > 40)                    # ani akım sıçraması ≈ kısa devre
    return {
        "i_mean": i.mean(),
        "i_std": i.std(),
        "i_cv": i.std() / i.mean(),
        "short_rate": shorts / WIN_S,          # olay/sn
        "arc_ratio": arc_on.mean(),
    }

def audio_features(a):
    f, t, Z = stft(a, fs=FS_A, nperseg=512, noverlap=256)
    P = np.abs(Z) ** 2
    spec = P.mean(axis=1)
    centroid = (f * spec).sum() / spec.sum()
    flat = np.exp(np.mean(np.log(spec + 1e-12))) / (spec.mean() + 1e-12)
    rms = np.sqrt(np.mean(a ** 2))
    band = lambda lo, hi: spec[(f >= lo) & (f < hi)].sum() / spec.sum()
    return {
        "rms_db": 20 * np.log10(rms + 1e-9),
        "centroid": centroid,
        "flatness": flat,
        "b_lo": band(0, 1000),
        "b_mid": band(1000, 4000),
        "b_hi": band(4000, 8000),
    }
```
> `short_rate` için kullanılan eşik (40 A) bir örnektir. Kendi verinizdeki
> kısa devre olaylarına bakarak belirleyin.

### 5.4 Model
1. **Klasik model:** Yukarıdaki özellikler + Rastgele Orman / Gradient Boosting.
   Özellik önemi grafiği çıkarın (jüride "model neye bakıyor?" sorusu için).
2. **Derin model:** Log-mel spektrogram (ses) + akım dizisi → küçük 1D/2D CNN.
3. **Karşılaştırma (AS1):** Sadece akım / sadece ses / ikisi birlikte.
4. **Doğrulama:** **Öğrenci bazlı çapraz doğrulama** (leave-one-subject-out).
   Model test edilen öğrenciyi eğitimde hiç görmemeli.
5. **Son işlem:** Ardışık 2–3 pencere aynı hatayı gösterirse uyarı ver (titrek
   geri bildirimi önler).

### 5.5 Etiketleme stratejisi (en kritik kısım)
İki tür etiket var, ikisini de toplayın:

**a) Kontrollü hata etiketleri (pencere düzeyinde):**
- Deneyimli bir usta veya öğretmen, **bilerek** belirli hataları yapar:
  "Şimdi 20 sn uzun ark, sonra 20 sn normal, sonra 20 sn kısa ark."
- Bir kişi bu sırada zaman damgalı not tutar (veya usta bir pedal/butona basar).
- Bu sayede net etiketli veri elde edilir.

**b) Dikiş kalitesi etiketleri (dikiş düzeyinde):**
- Öğrenci dikişleri numaralanır, fotoğraflanır.
- Öğretmen ISO 5817'ye göre gözle değerlendirir (B/C/D veya geçti/kaldı +
  kusur türleri).
- Mümkünse bazı numuneler kesilip makro kesit incelemesi veya eğme testi
  yapılır (nüfuziyet için).

---

## 6. Deney protokolleri

### 6.1 Aşama 0 — Kurulum ve kalibrasyon
- Akım sensörü kalibrasyonu (pens ampermetre ile).
- Ses ve akım senkronizasyonu: Ark başlangıcı her iki sinyalde de keskin bir
  olaydır, bunu senkron noktası olarak kullanın.
- Gecikme ölçümü (AS2): Hata başlangıcı (usta butona basar) → LED yanması.

### 6.2 Aşama 1 — Usta verisi (model eğitimi için)
- 1–3 usta/öğretmen, her biri 30–60 dk kontrollü hata senaryosu.
- Aynı elektrot tipi, aynı sac kalınlığı, aynı pozisyon (yatay/düz) ile başlayın.
  Değişkenleri sabit tutmak sonuçları yorumlanabilir kılar.

### 6.3 Aşama 2 — Öğrenci verisi (model testi)
- 10–20 öğrenci, her biri birkaç dikiş, geri bildirim **kapalı**.
- Model bu veride test edilir (öğrenci bazlı).

### 6.4 Aşama 3 — Öğrenme deneyi (AS3)
**Tasarım:** Rastgele atamalı iki grup, ön test – son test.

| Adım | Kontrol grubu | Deney grubu |
|---|---|---|
| Ön test | Standart dikiş görevi (geri bildirim yok) | Aynı |
| Eğitim seansları (4–6 seans) | Normal öğretmen eğitimi | Normal eğitim + **anlık geri bildirim** |
| Son test | Standart dikiş görevi (geri bildirim yok) | Aynı (geri bildirim **kapalı**) |

- **Ölçüt:** Öğretmenin kör değerlendirmesiyle kusur sayısı / kalite seviyesi.
  Değerlendiren öğretmen hangi dikişin hangi gruba ait olduğunu bilmemeli
  (**kör değerlendirme**). Bu detay Yöntem puanını belirgin şekilde artırır.
- Ayrıca her seanstaki sistem tarafından ölçülen hata oranı (öğrenme eğrisi).
- **Örneklem:** 8+8 veya 10+10. Küçük örneklem; sonuçları **etki büyüklüğü** ile
  raporlayın, "pilot çalışma" olarak sunun.
- **Etik not:** Kontrol grubu dezavantajlı kalmasın diye deney bitince onlara
  da sistemi kullanma imkânı verin. Bunu onam formuna yazın.

### 6.5 Aşama 4 — Kullanılabilirlik (AS4)
- Deney grubuna SUS anketi + kısa açık uçlu sorular ("Geri bildirim dikkatinizi
  dağıttı mı?").
- Öğretmene kısa görüşme.

---

## 7. İstatistik analiz planı
| Analiz | Yöntem |
|---|---|
| Sınıflandırma (AS1) | Sınıf bazlı F1, karışıklık matrisi. Model karşılaştırması: öğrenci bazlı F1 değerleri üzerinde Friedman + post-hoc Wilcoxon |
| Gecikme (AS2) | Medyan, %95'lik dilim |
| Öğrenme etkisi (AS3) | Son test – ön test farkı, gruplar arası Mann-Whitney U, etki büyüklüğü (r veya Cliff's delta). Alternatif: ön testi ortak değişken alan ANCOVA (varsayımlar sağlanıyorsa) |
| Öğrenme eğrisi | Seans bazında hata oranı, karma etkiler modeli (öğrenci rastgele etki) |
| Kullanılabilirlik (AS4) | SUS puanı ortalaması ± SD |
| Değerlendirici güvenilirliği | İki öğretmen değerlendirdiyse sınıf içi korelasyon (ICC) veya ağırlıklı kappa |

---

## 8. Bütçe (yaklaşık dolar)

| Kalem | Adet | Birim ($) | Not |
|---|---|---|---|
| Split-core DC Hall akım sensörü (≥200 A) | 2 (1 + yedek) | 20–50 | DC ölçebildiğinden emin olun |
| ESP32 DevKit | 3 | 5–10 | Biri gerilim için (pilli) |
| USB ses kartı + yönlü mikrofon | 1–2 | 15–40 | |
| Raspberry Pi 4 + SD + güç + ekran | 1 | 90–130 | Öğretmen paneli için küçük ekran |
| Kask içi LED, kablo, konnektör | 2 | 5–10 | |
| Pens ampermetre (DC) | 1 | 30–60 | Kalibrasyon için, ödünç alınabilir |
| Metal ekranlı kutular, ferrit, kalkanlı kablo | set | 15–30 | Elektromanyetik gürültü |
| Sarf: elektrot, sac | — | Okul atölyesinden | Bütçede belirtin |
| **Toplam** | | **~200–350 $** | |

---

## 9. İş paketleri

| İP | İçerik | Süre | Çıktı |
|---|---|---|---|
| İP1 | Literatür, kurum (MYO/meslek lisesi) anlaşması, etik başvurusu, iş güvenliği görüşmesi | Ay 1–2 | Yazılar |
| İP2 | Akım ölçümü + kalibrasyon, ses kaydı, senkronizasyon | Ay 1–2 | Veri toplama sistemi |
| İP3 | Usta verisi toplama (kontrollü hatalar) | Ay 2–3 | Etiketli veri |
| İP4 | Özellik çıkarma, klasik ve derin model, karşılaştırma | Ay 3–4 | AS1 |
| İP5 | Gerçek zamanlı geri bildirim + kask LED + öğretmen paneli | Ay 3–4 | AS2 |
| İP6 | Öğrenci verisi + öğrenme deneyi | Ay 4–6 | AS3–AS4 |
| İP7 | Rapor, sunum, demo videosu | Sürekli | Teslim |

---

## 10. Senaryolar ve B planları

| # | Senaryo | Ne yapılır |
|---|---|---|
| W1 | Atölye bulunamıyor | MYO kaynak programları, Mesleki ve Teknik Anadolu Liseleri, belediye meslek edindirme kursları, OSB'lerdeki eğitim merkezleri, üniversitenizin makine bölümü atölyesi. |
| W2 | Elektromanyetik gürültü ölçümü bozuyor | Ekranlı kutular, kısa kablolar, ferrit halkalar, diferansiyel ölçüm, yazılımda medyan filtre. Ark başlangıcındaki (yüksek frekanslı ateşleme varsa) yüksek gürültüye dikkat. Sorunu ve çözümünü raporda anlatın. |
| W3 | Atölyedeki diğer kaynak sesleri karışıyor | Akım tetiklemeli analiz (sadece bu masada ark varken), yönlü mikrofon, mikrofonu yakına alma, ses + akım birleşiminin bu durumda daha da üstün olduğunu göstermek (AS1 lehine). |
| W4 | Mikrofon sıçrayan çapaktan zarar görüyor | Metal ızgara, uzaklık, yedek mikrofon. |
| W5 | Öğrenme deneyi zamana sığmıyor | AS3'ü küçük bir pilot (ör. 4+4) olarak yapın ya da "gelecek çalışma" yapın. AS1 + AS2 + kullanılabilirlik tek başına güçlü bir proje. |
| W6 | Model öğrenciler arasında genelleşmiyor | Usta verisine öğrenci verisi ekleyin, kişiye özel kısa kalibrasyon (ilk 30 sn), özellikleri akım ayarına göre normalize edin. |
| W7 | Kask içi LED dikkat dağıtıyor | Sadece kırmızı (hata) yansın, yeşil sürekli yanmasın. Ya da geri bildirimi dikiş bitince özet olarak verin (anlık + özet karşılaştırması da bir deney olur). |
| W8 | Gerilim ölçümü güvenlik riski taşıyor | Gerilimi tamamen çıkarın, akım + ses ile devam edin. Güvenlik her zaman önce gelir, jüri bunu takdir eder. |
| W9 | AC kaynak makinesi | Hall sensörü AC'yi de ölçer. Özellikleri RMS üzerinden hesaplayın. Raporda makine tipini belirtin. |
| W10 | Jüri "TIG/MIG için de olur mu?" diyor | "Algoritma yapısı aynı, ama ark karakteristiği farklı olduğu için yeni veriyle yeniden eğitim gerekir. MIG/MAG'da kısa devre transferi akımda çok net görünür, uyarlaması kolay olur." |
| W11 | Kontrol grubundaki öğrenciler sistemden haberdar olup etkileniyor | Grupları farklı günlerde/saatlerde çalıştırın. Bu sınırlılığı raporda yazın. |

---

## 11. Jüri soru bankası

**S1. Sanal kaynak simülatörleri varken neden bu sistem?**
C: Simülatörler pahalı ve gerçek ark oluşturmuyor: ısı, ses, cüruf, ark
kararsızlığı gerçek değil. Bizim sistem gerçek kaynak sırasında çalışıyor ve
çok daha ucuz.

**S2. Neden ses? Akım yetmez mi?**
C: Sabit akımlı makinede ark boyu değişince akım çok az değişir. Gerilim daha
duyarlıdır ama güvenli ölçmek zordur. Ses ise ark boyu ve kararlılığı hakkında
temassız bilgi verir. Karşılaştırma sonuçlarımız: [AS1].

**S3. Atölyedeki diğer sesler ne olacak?**
C: Akım tetiklemeli analiz ve yönlü mikrofon. Ayrıca akım verisi diğer
masalardan etkilenmez. [Gürültülü ortam testi sonucu].

**S4. Geri bildirim ne kadar hızlı?**
C: Medyan [x] ms. 500 ms'lik pencereler ve iki ardışık pencere kuralı.

**S5. Kaynak sırasında öğrencinin dikkatini dağıtmıyor mu?**
C: Kullanılabilirlik anketimizde [sonuç]. Sadece hata olduğunda uyarı veriyoruz.

**S6. Etiketleriniz güvenilir mi?**
C: İki tür etiket: kontrollü hata senaryosu (net) ve ISO 5817'ye göre kör
değerlendirme. [İki öğretmen varsa ICC/kappa].

**S7. Öğrenme etkisini nasıl ölçtünüz?**
C: Rastgele atamalı iki grup, ön test – son test, kör değerlendirme. Son testte
geri bildirim kapalıydı, yani ölçülen şey sistemin kendisi değil öğrencinin
öğrendiği beceriydi.

**S8. Örneklem küçük değil mi?**
C: Evet, pilot çalışma. Etki büyüklüğünü raporladık ve daha büyük bir çalışma
için gereken örneklemi tahmin ettik.

**S9. Güvenlik?**
C: Akım sensörü temassız. Gerilim ölçümü [izolasyon yöntemi] ile veya hiç
yapılmadı. Deneyler usta gözetiminde ve kişisel koruyucu ekipmanla yapıldı.

**S10. Hangi kurumlar kullanır?**
C: Meslek liseleri, MYO'lar, İŞKUR kursları, büyük firmaların iç eğitim
merkezleri. [Görüştüğünüz kurum].

**S11. Model neye bakarak karar veriyor?**
C: Özellik önemi grafiği. Kısa devre sıklığı ve ses enerjisinin yüksek frekans
payı en önemli özellikler çıktı [kendi sonucunuz].

**S12. Gerçek üretimde kalite kontrol için de kullanılır mı?**
C: Eğitim odaklı tasarladık. Üretimde kalite kontrol daha yüksek doğruluk ve
sertifikasyon ister. Ama elle kaynak yapan küçük atölyeler için bir ön uyarı
aracı olabilir.

---

## 12. Sunum önerileri
- **Demo:** Salonda kaynak yapamazsınız. **Video şart:** Kaynak yapan
  öğrencinin kask içi LED'i ve ekrandaki canlı grafik, bölünmüş ekran (split
  screen) şeklinde. Ayrıca kaydedilmiş sesleri salonda çalıp modelin canlı
  sınıflandırmasını gösterebilirsiniz (bilgisayarda çalışan demo).
- **Yanınıza getirin:** İyi ve kötü kaynak numuneleri (kesilmiş ve kesiti
  görünür). Jüri eline alıp bakabilsin.
- **Grafikler:** İyi ark ile uzun arkın spektrogramları yan yana, akım zaman
  serisi (kısa devre olayları işaretli), öğrenme eğrisi (seans bazlı hata oranı,
  iki grup).

---

## 13. Kaynaklar
- [SMAW ark sesiyle kaynak kalitesi değerlendirmesi (MDPI Sensors 2026)](https://www.mdpi.com/1424-8220/26/8/2357)
- [WAAM – ucuz elektret mikrofon ile sınıflandırma (SAGE 2026)](https://journals.sagepub.com/doi/10.1177/09544054261452058)
- [Ses ve kamera ile gerçek zamanlı kaynak kusuru tespiti (arXiv 2024)](https://arxiv.org/html/2409.02290v1)
- [ABD patenti US6242711 – Arc welding monitoring system](https://patents.google.com/patent/US6242711)
- [ABD patenti US5306893 – Weld acoustic monitor](https://patents.google.com/patent/US5306893)
- [ABD patenti US8884177 – Kaynak kalitesi izleme](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/8884177)
- [Wisconsin – kaynak izleme çalışması](https://minds.wisc.edu/items/41d2a948-9663-4e0e-ab0d-8b1c7eeac18f)
- [OSTI – kaynak akustiği](https://www.osti.gov/biblio/33210)
- IEC 60974-1 — Ark kaynağı ekipmanı, güç kaynakları (konvansiyonel yük gerilimi).
- ISO 5817 — Kaynaklı birleştirmeler, kusurlar için kalite seviyeleri.
- Brooke, J. (1996). SUS: A "quick and dirty" usability scale — kullanılabilirlik ölçeği.
