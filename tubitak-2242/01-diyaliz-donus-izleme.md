# Proje 1 — Diyaliz Sonrası Eve Dönüşte Akıllı Hasta İzleme

**Önerilen alan:** Sağlık · **Alternatif:** Akıllı Şehirler ve Ulaşım

---

## 0. Tek cümlede proje (ezberleyin)

> "Hemodiyaliz seansından sonra servis aracıyla eve dönen hastaları, ucuz bir
> bileklik ve araç içi bir Raspberry Pi ile izleyerek tansiyon düşmesine eşlik
> eden belirtileri yolda fark eden ve şoförü, koordinatörü ve yakını uyaran bir
> sistem."

### Özgün yön (tek cümle)
> "Diyaliz **sırasında** izleme çalışmaları var, ama seans **sonrasında**,
> **hareket halindeki bir araçta**, **birden fazla hastayı aynı anda** izleyen ve
> araç sarsıntısını ikinci bir ivmeölçerle ayıklayan bir sistem bulamadık."

---

## 1. Bilimsel arka plan (jüri sorularına hazırlık)

### 1.1 Hemodiyaliz neden tansiyon düşürür?
- Seansta hastadan birkaç saat içinde litrelerce sıvı çekilir (**ultrafiltrasyon**).
- Kan hacmi azalır. Damar dışındaki sıvının damar içine geri dolması
  (**plazma geri dolumu**) bu hızı yakalayamazsa tansiyon düşer.
- Diyaliz hastalarında, özellikle diyabetiklerde, **otonom sinir sistemi
  bozukluğu** sık görülür. Normalde kalp hızının artması ve damarların büzülmesiyle
  dengelenen tansiyon dengelenemez.
- **Tanım (KDOQI):** İntradiyalitik hipotansiyon; sistolik tansiyonda ≥20 mmHg
  veya ortalama arter basıncında ≥10 mmHg düşüş **ve** buna eşlik eden belirtiler
  (baş dönmesi, kramp, bulantı, esneme, bayılma).
- Seanstan sonra da risk devam eder. Hasta yatar pozisyondan kalkıp araca
  yürüdüğünde ve oturduğunda **ortostatik hipotansiyon** görülebilir. Literatürde
  diyaliz sonrası ortostatik hipotansiyon ayrı bir konu olarak incelenir.
  Rapora koymadan önce sıklık rakamı veren bir kaynağı okuyun.

### 1.2 Bileklik neyi ölçer, neyi ölçemez?
| Ölçülen | Ne anlama gelir | Tansiyon düşmesiyle ilişkisi |
|---|---|---|
| Kalp hızı (KH) | PPG tepeleri arası süre | Tansiyon düşünce vücut kalp hızını artırarak telafi etmeye çalışır |
| HRV (RMSSD) | Ardışık atımlar arası sürelerdeki değişkenlik | Otonom sistem tepkisini yansıtır |
| Perfüzyon indeksi (PI) | PPG'nin AC/DC oranı (%) | Damarlar büzülünce veya kan akımı azalınca düşer |
| Nabız dalga şekli | Tepe genliği, yükselme eğimi | Atım hacmindeki değişimi dolaylı yansıtır |

⚠️ **Tansiyonu ölçmüyoruz.** PPG ile manşonsuz tansiyon ölçümü klinik olarak
doğrulanmış değil. Jüriye: "Tansiyon düşmesine **eşlik eden** fizyolojik
değişimleri izliyoruz, tansiyon ölçtüğümüzü iddia etmiyoruz" deyin.

### 1.3 Diyaliz hastasına özgü tuzaklar (jüri bunları sorabilir)
| Tuzak | Etkisi | Çözümümüz |
|---|---|---|
| **AV fistül kolu** | Fistül kolundan tansiyon ölçülmez, sıkı bir şey takılmaz | Bileklik ve referans tansiyon aleti **fistülsüz kola** takılır. Onam formuna da yazılır. |
| Beta bloker kullanımı | Kalp hızı artışı baskılanır | Tek değişkene bakmıyoruz, PI ve hasta butonu da var. Kişisel referans kullanıyoruz. |
| Otonom bozukluk | HRV zaten düşük | Mutlak eşik değil, **kişinin kendi seans sonu değerine göre değişim** |
| Soğuk ortam / periferik damar hastalığı | PI düşük | Kişisel referans. Ayrıca bileklik sıcaklığı ölçülebilir (isteğe bağlı). |
| Kalp ritim bozukluğu (atriyal fibrilasyon) | HRV anlamsızlaşır | AF şüphesi olan pencereyi işaretle, HRV'yi skordan çıkar |

### 1.4 Problem büyüklüğü (resmi kaynaklarla)
- Türk Nefroloji Derneği 2024 kayıt raporu: 2024 sonunda böbrek yerine koyma
  tedavisi gören hasta sayısı **92.461** (hemodiyaliz + periton diyalizi + nakil
  toplamı). Bu sadece hemodiyaliz sayısı değil, rapora öyle yazmayın.
- Diyaliz hastası sayısı için kaynaklar farklı: Sağlık Bakanlığı Ekim 2024 için
  yaklaşık **70 bin** diyaliz hastası derken, TND başkanı **85–90 bin** demiş.
  **Rapora koymadan önce kayıt raporunun tam metninden hemodiyaliz sayısını alın.**
- Hastaların çoğu haftada 3 seans alır. Yani yılda kişi başı yaklaşık 150 dönüş
  yolculuğu demektir.

---

## 2. Literatür ve farkımız (rapordaki tablonun iskeleti)

| Çalışma | Ne yapmış | Eksik yönü | Bizim farkımız |
|---|---|---|---|
| MDPI Biomedicines 2024 — kolluk/bileklik PPG ile diyaliz sırasında tansiyon izleme | Seans sırasında manşonla iyi korelasyon | Sadece seans sırasında, hasta sabit yatıyor | Seans sonrası, araçta, hareket varken |
| NCT04680039 — giyilebilir PPG ile intradiyalitik hipotansiyon erken uyarısı | Klinik çalışma | Merkez içi | Merkez dışı, ulaşım sırasında |
| ABD patenti — bileklik PPG + nabız geçiş süresi ile diyaliz sırasında anormal kan hacmi tespiti | Patent | Diyaliz sırasında | Bağlam farklı, çok hastalı |
| Intelomed pilot (NCT02264522) — PPG dalga şekliyle ultrafiltrasyonu yönlendirme | Pilot | Sadece seans | — |
| Genel sürücü/yolcu izleme sistemleri | Sürücü yorgunluğu vb. | Hasta yolcuya değil sürücüye odaklı | Hasta yolcuya odaklı |

**Rapor cümlesi önerisi (kendi cümlelerinizle yeniden yazın):**
"Literatürdeki giyilebilir PPG çalışmaları diyaliz seansı sırasındaki
hipotansiyona odaklanmaktadır. Seans sonrası ulaşım sürecinde hastanın
izlenmesine yönelik bir çalışmaya rastlanmamıştır."

---

## 3. Araştırma soruları ve hipotezler

| # | Soru | H₀ | H₁ |
|---|---|---|---|
| AS1 | Bileklik, hareket halindeki araçta yeterli kalitede PPG verisi toplayabilir mi? | Araç içinde kullanılabilir pencere oranı %70'in altındadır | ≥%70 |
| AS2 | Araç IMU'su ile artefakt ayıklama kalp hızı hatasını azaltır mı? | Ayıklamalı ve ayıklamasız KH hatası arasında fark yoktur | Ayıklamalı hata anlamlı olarak düşüktür |
| AS3 | Bileklik kalp hızı referans cihazla uyumlu mu? | Ortalama mutlak hata >5 atım/dk | ≤5 atım/dk |
| AS4 | Risk skoru, belirti veya tansiyon düşüşü olan dönemleri ayırt edebilir mi? | AUC = 0,5 | AUC > 0,5 (hedef ≥0,75) |

---

## 4. Sistem mimarisi

```
┌──────────────────────── HASTA (her hasta için 1) ─────────────────────────┐
│  ESP32-C3 SuperMini (Arduino IDE)                                         │
│   ├─ MAX30102 (I²C 0x57)  : PPG, 100 Hz                                   │
│   ├─ MPU6050  (I²C 0x68)  : bilek ivmesi, 50 Hz                           │
│   ├─ Buton (GPIO)         : "kendimi kötü hissediyorum" / "iyiyim"        │
│   ├─ Titreşim motoru      : hastaya soru sorma                            │
│   └─ LiPo 500 mAh + TP4056                                                │
└───────────────┬───────────────────────────────────────────────────────────┘
                │ BLE (her 100 ms'de 1 paket)
┌───────────────▼──────────── ARAÇ İÇİ MERKEZ ──────────────────────────────┐
│  Raspberry Pi 4 (veya Zero 2W)                                            │
│   ├─ Python + bleak : birden fazla bileklikten veri alma                  │
│   ├─ MPU6050 (araç ivmesi, I²C)                                           │
│   ├─ Sinyal işleme + risk skoru                                           │
│   ├─ Hoparlör: şoföre Türkçe sesli uyarı                                  │
│   ├─ SQLite (şifreli disk): ham veri **sadece burada**                    │
│   └─ 4G dongle / telefon hotspot                                          │
└───────────────┬───────────────────────────────────────────────────────────┘
                │ HTTPS (yalnızca olay: hasta kodu, seviye, zaman)
┌───────────────▼──────────── MEVCUT ANDROID UYGULAMASI ────────────────────┐
│  Firestore: transportRequests/{id}/history → type: HEALTH_ALERT           │
│  Koordinatör ve hasta yakınına bildirim                                   │
└───────────────────────────────────────────────────────────────────────────┘
```

### 4.1 Mevcut uygulamaya eklenecekler
- `history` olay tiplerine `HEALTH_ALERT` ekleyin (değer: `LEVEL_1` / `LEVEL_2` / `LEVEL_3`).
- Dönüş ayağında `PICKED_UP` sonrası "İzleniyor" rozeti.
- Koordinatör ekranında aktif uyarılar listesi.
- `firestore.rules`: Raspberry Pi için ayrı bir servis hesabı ya da
  Cloud Function üzerinden yazma. Pi'ye geniş yetkili anahtar koymayın.
- **Firestore'a ham sağlık verisi yazılmayacak** (PLAN.md 2.1 ile uyumlu).

### 4.2 Bağlantı tablosu (bileklik)
| Bileşen | Pin | ESP32-C3 SuperMini |
|---|---|---|
| MAX30102 VIN | 3V3 | 3V3 |
| MAX30102 GND | GND | GND |
| MAX30102 SDA | SDA | GPIO8 |
| MAX30102 SCL | SCL | GPIO9 |
| MPU6050 VCC/GND/SDA/SCL | aynı I²C hattı | 3V3/GND/GPIO8/GPIO9 |
| Buton | bir ucu GND | GPIO3 (dahili pull-up) |
| Titreşim motoru | NPN transistör + diyot üzerinden | GPIO4 |
| Pil | TP4056 çıkışı | 5V/VBAT girişi (kartın pil girişine göre ayarlayın) |

> Kartın pin numaraları üreticiye göre değişebilir. Kendi kartınızın pin şemasını
> kontrol edin. I²C hattında genellikle modüllerin üzerinde pull-up dirençleri
> vardır. İki modül de pull-up içeriyorsa sorun olmaz, ama sinyal bozuksa birini
> devreden çıkarın.

### 4.3 Güç bütçesi (yaklaşık)
| Bileşen | Akım (yaklaşık) |
|---|---|
| ESP32-C3, BLE aktif | 30–60 mA |
| MAX30102, 2 LED | 5–15 mA (LED akımına bağlı) |
| MPU6050 | ~4 mA |
| **Toplam** | ~50–80 mA |

500 mAh pil ile kabaca **6–10 saat**. Bir dönüş yolculuğu 1 saatten kısa
olduğu için yeterli. Daha uzun pil ömrü gerekirse: BLE bağlantı aralığını
artırın, veriyi bileklikte paketleyip seyrek gönderin.

---

## 5. Yazılım

### 5.1 Bileklik — Arduino kodu (iskelet)
Gerekli kütüphaneler: `SparkFun MAX3010x Pulse and Proximity Sensor Library`,
`Adafruit MPU6050`, ESP32 Arduino çekirdeğindeki `BLEDevice`.

```cpp
#include <Wire.h>
#include "MAX30105.h"
#include <Adafruit_MPU6050.h>
#include <BLEDevice.h>
#include <BLEServer.h>
#include <BLE2902.h>

#define DEVICE_NAME "DYZ-01"            // her bileklik için farklı
#define SERVICE_UUID "6e400001-b5a3-f393-e0a9-e50e24dcca9e"
#define CHAR_UUID    "6e400003-b5a3-f393-e0a9-e50e24dcca9e"
#define BTN_PIN 3
#define VIB_PIN 4
#define SAMPLES_PER_PACKET 10           // 100 Hz / 10 = 10 paket/sn

MAX30105 ppg;
Adafruit_MPU6050 imu;
BLECharacteristic *ch;
bool connected = false;

struct __attribute__((packed)) Packet {
  uint32_t seq;
  uint32_t ir[SAMPLES_PER_PACKET];
  int16_t ax, ay, az;                   // mg cinsinden
  uint8_t button;                       // 0: yok, 1: basıldı
};                                      // 4 + 40 + 6 + 1 = 51 bayt

class Cb : public BLEServerCallbacks {
  void onConnect(BLEServer*) override { connected = true; }
  void onDisconnect(BLEServer* s) override {
    connected = false;
    s->getAdvertising()->start();       // bağlantı koparsa yeniden yayın yap
  }
};

void setup() {
  pinMode(BTN_PIN, INPUT_PULLUP);
  pinMode(VIB_PIN, OUTPUT);
  Wire.begin(8, 9);

  if (!ppg.begin(Wire, I2C_SPEED_FAST)) { while (1) delay(1000); }
  // parlaklık, ortalama, mod(2=kırmızı+IR), örnekleme, darbe genişliği, ADC aralığı
  // 400 Hz örnekleme, 4'lü ortalama => efektif 100 Hz
  ppg.setup(60, 4, 2, 400, 411, 4096);

  if (!imu.begin()) { while (1) delay(1000); }
  imu.setAccelerometerRange(MPU6050_RANGE_4_G);

  BLEDevice::init(DEVICE_NAME);
  BLEDevice::setMTU(185);
  BLEServer *srv = BLEDevice::createServer();
  srv->setCallbacks(new Cb());
  BLEService *svc = srv->createService(SERVICE_UUID);
  ch = svc->createCharacteristic(CHAR_UUID, BLECharacteristic::PROPERTY_NOTIFY);
  ch->addDescriptor(new BLE2902());
  svc->start();
  srv->getAdvertising()->addServiceUUID(SERVICE_UUID);
  srv->getAdvertising()->start();
}

void loop() {
  static Packet p = {};
  static uint8_t n = 0;

  ppg.check();                          // FIFO'yu oku
  while (ppg.available() && n < SAMPLES_PER_PACKET) {
    p.ir[n++] = ppg.getFIFOIR();
    ppg.nextSample();
  }
  if (digitalRead(BTN_PIN) == LOW) p.button = 1;

  if (n == SAMPLES_PER_PACKET) {
    sensors_event_t a, g, t;
    imu.getEvent(&a, &g, &t);
    p.ax = (int16_t)(a.acceleration.x / 9.81f * 1000);
    p.ay = (int16_t)(a.acceleration.y / 9.81f * 1000);
    p.az = (int16_t)(a.acceleration.z / 9.81f * 1000);
    if (connected) {
      ch->setValue((uint8_t*)&p, sizeof(p));
      ch->notify();
    }
    p.seq++; p.button = 0; n = 0;
  }
}
```

> Not: Bu bir iskelettir. Gerçek kullanımda paket kaybını `seq` ile tespit edin,
> kırmızı LED verisini de gönderip SpO₂ eklemeyi düşünebilirsiniz ve titreşim
> motorunu merkezden gelen bir komutla (ikinci bir "write" özelliği) tetikleyin.

### 5.2 Araç içi merkez — Python (iskelet)
Gerekli paketler: `bleak`, `numpy`, `scipy`, `smbus2`.

```python
import asyncio, struct, time, collections
import numpy as np
from scipy.signal import butter, filtfilt, find_peaks
from bleak import BleakScanner, BleakClient

CHAR_UUID = "6e400003-b5a3-f393-e0a9-e50e24dcca9e"
FS = 100                       # Hz
WIN = 30 * FS                  # 30 sn pencere
PKT = struct.Struct("<I10I3hB")

class Patient:
    def __init__(self, code):
        self.code = code
        self.ir = collections.deque(maxlen=WIN)
        self.acc = collections.deque(maxlen=WIN // 10)
        self.baseline = None   # seans sonu referansı
        self.last_seq = None
        self.lost = 0
        self.button = False

patients = {}

def on_packet(code):
    def handler(_, data: bytearray):
        p = patients[code]
        seq, *rest = PKT.unpack(data)
        ir, (ax, ay, az, btn) = rest[:10], rest[10:]
        if p.last_seq is not None and seq != p.last_seq + 1:
            p.lost += seq - p.last_seq - 1
        p.last_seq = seq
        p.ir.extend(ir)
        p.acc.append(np.sqrt(ax*ax + ay*ay + az*az))
        p.button |= bool(btn)
    return handler

b, a = butter(2, [0.5, 5.0], btype="band", fs=FS)

def features(p: Patient, vehicle_motion: float):
    if len(p.ir) < WIN:
        return None
    x = np.asarray(p.ir, dtype=float)
    dc = x.mean()
    y = filtfilt(b, a, x)
    ac = np.percentile(y, 95) - np.percentile(y, 5)
    pi = 100 * ac / dc                                  # perfüzyon indeksi (%)
    peaks, _ = find_peaks(-y, distance=int(0.33 * FS),  # IR'de tepe aşağı bakar
                          prominence=0.3 * ac)
    ibi = np.diff(peaks) / FS                           # saniye
    ibi = ibi[(ibi > 0.33) & (ibi < 1.5)]               # 40–180 atım/dk
    if len(ibi) < 10:
        return None
    hr = 60 / np.median(ibi)
    rmssd = 1000 * np.sqrt(np.mean(np.diff(ibi) ** 2))  # ms
    wrist_motion = np.std(p.acc)                        # mg
    quality = 1.0 - min(1.0, np.std(ibi) / np.median(ibi))  # basit kalite indeksi
    usable = (wrist_motion < 80) and (vehicle_motion < 150) and quality > 0.6
    return dict(hr=hr, rmssd=rmssd, pi=pi, quality=quality, usable=usable)

def risk_level(f, base, button):
    if button:
        return 3
    if f is None or not f["usable"]:
        return 0                                         # karar verme
    dhr = (f["hr"] - base["hr"]) / base["hr"]
    dpi = (f["pi"] - base["pi"]) / base["pi"]
    score = 0
    if dhr > 0.20: score += 1
    if dpi < -0.30: score += 1
    if f["rmssd"] < 0.5 * base["rmssd"]: score += 1
    return 2 if score >= 2 else (1 if score == 1 else 0)

async def main(codes):
    for code in codes:
        patients[code] = Patient(code)
    devices = await BleakScanner.discover(timeout=10)
    targets = [d for d in devices if d.name in codes]
    clients = []
    for d in targets:
        c = BleakClient(d)
        await c.connect()
        await c.start_notify(CHAR_UUID, on_packet(d.name))
        clients.append(c)
    while True:
        vehicle_motion = read_vehicle_motion()           # araç MPU6050'si
        for p in patients.values():
            f = features(p, vehicle_motion)
            if p.baseline and f:
                lvl = risk_level(f, p.baseline, p.button)
                handle_alert(p, lvl)                     # titreşim / ses / bulut olayı
            p.button = False
        await asyncio.sleep(5)                           # 5 sn'de bir değerlendir
```

`read_vehicle_motion()`, `handle_alert()` ve başlangıç değeri (`baseline`)
toplama fonksiyonlarını siz yazacaksınız. `handle_alert` için:
- Seviye 1: bilekliğe titreşim komutu, 60 sn içinde "iyiyim" butonu beklenir.
- Seviye 2: `espeak-ng` veya önceden kaydedilmiş Türkçe ses dosyası ile şoföre uyarı +
  Firestore'a olay.
- Seviye 3: Seviye 2'ye ek olarak en yakın sağlık kuruluşu bilgisi.
- Aynı hasta için uyarılar arasına en az 2–3 dakika "susma süresi" koyun.
  Yoksa şoför sürekli alarm duyar.

### 5.3 Eşikler nereden geliyor?
Yukarıdaki %20, %30 gibi değerler **başlangıç tahminidir**, bilimsel değildir.
Doğru yaklaşım:
1. Aşama A verisiyle (sağlıklı gönüllüler) eşikleri ROC eğrisinden seçin.
2. Raporda "eşikler pilot veriden ROC analiziyle belirlendi" yazın.
3. Kural tabanlı skoru, lojistik regresyon ile karşılaştırın. Basit modeli
   seçmeniz bir zayıflık değil, açıklanabilirlik avantajıdır.

---

## 6. Deney protokolleri

### 6.1 Aşama 0 — Laboratuvar (etik kurul gerektirmez, takım üyeleriyle)
1. Bileklik sabit masada: kalp hızı, parmak tipi oksimetreyle karşılaştırılır.
2. Bileklik + araç: takım üyesi arka koltukta, 3 farklı yol tipi (şehir içi,
   bozuk yol, otoyol), her biri 10 dk.
3. Çıktı: kullanılabilir pencere oranı, artefakt ayıklamanın etkisi.

> Not: Takım üyeleriyle yapılan ölçümler için de bazı kurullar onay isteyebilir.
> Danışmanınıza sorun.

### 6.2 Aşama A — Sağlıklı gönüllüler (etik kurul onaylı)
**Amaç:** Hafif ortostatik değişimde sistemin tepkisini görmek.

1. Gönüllü 10 dk sırtüstü yatar (başlangıç kaydı).
2. Referans tansiyon (fistül sorunu yok ama standart olsun diye hep aynı kol),
   bileklik diğer kolda.
3. Ayağa kalkar, 5 dk ayakta durur. 1., 3. ve 5. dakikalarda tansiyon ölçülür.
4. Oturur, 5 dk araçta oturuyormuş gibi (gerçek araçta da yapılabilir).
5. Her gönüllü 2 kez tekrar eder (farklı günlerde).

**Dahil etme:** 18–65 yaş, sağlıklı.
**Hariç tutma:** Bilinen kalp hastalığı, tansiyon ilacı kullanımı, hamilelik,
bayılma öyküsü.
**Güvenlik:** Gönüllü fenalaşırsa hemen yatırılır. Yanında her zaman bir kişi
bulunur.

### 6.3 Aşama B — Diyaliz hastaları (nefrolog + hastane etik kurulu)
1. Seans sonunda hemşire tansiyonu ölçer (standart uygulama), bileklik fistülsüz
   kola takılır, 3 dk başlangıç kaydı alınır.
2. Hasta servisle eve döner. Yanında bir araştırmacı bulunur, belirti
   günlüğü tutar (zaman + belirti).
3. Eve varınca araştırmacı tansiyonu ölçer.
4. **Sistem bu aşamada sadece kayıt yapar, uyarı vermez** (gözlemsel çalışma).
   Uyarı mantığı kayıt üzerinden sonradan çalıştırılır. Bu sayede çalışma
   "girişimsel olmayan" sayılır ve etik onay kolaylaşır.
5. Hasta başına 3–5 yolculuk.

**Örneklem:** 8–15 hasta × 3–5 yolculuk = 24–75 yolculuk. Bu bir fizibilite
çalışmasıdır. Raporda böyle yazın.

---

## 7. İstatistik analiz planı

| Analiz | Ne için | Yöntem |
|---|---|---|
| KH doğruluğu | AS3 | Ortalama mutlak hata (MAE), Bland-Altman (ortalama fark ± 1,96 SD), Pearson/Spearman r |
| Artefakt ayıklamanın etkisi | AS2 | Aynı pencerelerde ayıklamalı vs ayıklamasız hata → Wilcoxon işaretli sıralar testi |
| Kullanılabilir veri oranı | AS1 | Yol tipine göre oran, %95 güven aralığı |
| Risk skoru ayırt ediciliği | AS4 | ROC eğrisi, AUC, duyarlılık, özgüllük, saatlik yanlış alarm |
| Uyarı gecikmesi | — | Belirti başlangıcı ile uyarı arasındaki süre (medyan, çeyrekler) |

**Tekrarlanan ölçüm uyarısı:** Aynı kişiden birden fazla ölçüm var. Hepsini
bağımsız sayarsanız istatistik şişer. Ya kişi bazında ortalama alın ya da
karma etkiler modeli kullanın. Jüride istatistik bilen biri varsa bunu sorar.

---

## 8. Bütçe (yaklaşık dolar fiyatlarıyla; güncel TL karşılığını tedarikçiden alın)

| Kalem | Adet | Birim (yaklaşık $) | Not |
|---|---|---|---|
| ESP32-C3 SuperMini | 6 (5 + 1 yedek) | 3–6 | |
| MAX30102 modül | 6 | 3–6 | |
| MPU6050 modül | 7 | 2–4 | 6 bileklik + 1 araç |
| 500 mAh LiPo + TP4056 | 6 | 4–6 | |
| Titreşim motoru, buton, transistör vb. | set | 5–10 | |
| Raspberry Pi 4 (4 GB) + güç + SD | 1 | 70–90 | |
| USB hoparlör | 1 | 10–15 | |
| 4G USB modem (isteğe bağlı) | 1 | 25–40 | Yerine telefon hotspotu kullanılabilir |
| Bluetooth'lu tansiyon aleti (doğrulanmış marka) | 1 | 40–80 | **En önemli kalem** |
| Parmak tipi oksimetre | 1 | 15–30 | KH referansı |
| 3D baskı + bileklik kayışı | 6 | 3–5 | |
| **Toplam** | | **~250–400 $** | |

---

## 9. İş paketleri

| İP | İçerik | Sorumlu | Süre | Çıktı |
|---|---|---|---|---|
| İP1 | Literatür, etik dosyası, kurum yazışmaları | Lider + alan uzmanı öğrenci | Ay 1–2 | Etik başvurusu |
| İP2 | Bileklik donanımı ve yazılımı | Gömülü | Ay 1–3 | Çalışan bileklik v1, v2 |
| İP3 | Araç içi merkez yazılımı | Yazılım | Ay 2–3 | Çok hastalı veri alma |
| İP4 | Sinyal işleme ve risk skoru | Veri | Ay 2–5 | Algoritma + ROC |
| İP5 | Uygulama entegrasyonu | Yazılım | Ay 3–4 | HEALTH_ALERT olayı |
| İP6 | Aşama 0 ve A deneyleri | Hepsi | Ay 3–5 | Doğruluk tabloları |
| İP7 | Aşama B (varsa) | Alan uzmanı + hepsi | Ay 4–6 | Fizibilite sonuçları |
| İP8 | Rapor ve sunum | Hepsi | Sürekli | Teslim |

---

## 10. Senaryolar ve B planları (projeye özel)

| # | Senaryo | Ne yapılır |
|---|---|---|
| D1 | Hastane etik kurulu zamanında onay vermiyor | Aşama 0 + A ile proje tamamlanır. Aşama B "gelecek çalışma" olur. Raporda baştan "iki aşamalı tasarım" diye yazın. |
| D2 | Hiçbir diyaliz merkezi işbirliği yapmıyor | Özel diyaliz merkezlerine, il sağlık müdürlüğüne, böbrek hastaları derneğine başvurun. Olmazsa Aşama A'yı araçta yapıp ulaşım senaryosunu orada test edin. |
| D3 | Araçta PPG sinyali çok kötü | Parmak tipi PPG'ye geçin (sinyal daha güçlü). LED akımını artırın. Kişiye özel artefakt modeli için adaptif filtre (LMS, referans: araç ivmesi) deneyin. Bu çözüm sürecini raporda "yaşanan zorluk" olarak anlatın. |
| D4 | BLE bağlantısı aracın içinde kopuyor | Bileklik veriyi kendi belleğinde tamponlasın (birkaç dakikalık), bağlantı gelince göndersin. `seq` ile kayıp ölçülsün. |
| D5 | 5 bilekliği aynı anda Pi 4 kaldırmıyor | Pi 4 genellikle kaldırır. Kaldırmazsa paket hızını düşürün (bileklikte özellik çıkarıp sadece 1 sn'lik özet gönderin). |
| D6 | Yanlış alarm çok fazla | Seviye 1'i sadece hastaya (titreşim) gönderin, şoföre gitmesin. Uyarı için iki ardışık pencere şartı koyun. Kullanılamaz pencerelerde karar vermeyin. |
| D7 | Hiç gerçek tansiyon düşmesi olayı yakalanmıyor | Çok olası. Bu durumda AS4'ü "ortostatik test ile oluşturulan değişimde" cevaplayın. Gerçek olay yakalanmaması bir başarısızlık değil, olayın seyrek olmasının sonucudur. Raporda olay sıklığını ve gereken örneklemi tartışın. |
| D8 | Jüri "bu tıbbi cihaz mı, ruhsat lazım mı" diyor | "Hayır, araştırma prototipidir. Ürünleşirse Tıbbi Cihaz Yönetmeliği (AB MDR uyumlu) kapsamında sınıflandırma ve klinik değerlendirme gerekir." |
| D9 | Hasta bilekliği takmak istemiyor | Kolay takılan, hafif, fistülsüz kola uygun kayış. Kabul oranını da bir metrik olarak raporlayın (kullanılabilirlik). |
| D10 | Raspberry Pi araçta kapanıyor (güç dalgalanması) | Kaliteli 12V→5V 3A dönüştürücü, salt okunur dosya sistemi veya düzenli `sync`, açılışta otomatik başlayan servis (systemd). |
| D11 | Şoför sesli uyarıyı duymuyor / dikkatini dağıtıyor | Kısa, sakin bir ses + gösterge ışığı. Şoförün sürüş güvenliği öncelikli: sistem "aracı güvenli yerde durdurun" der, ekrana bakmayı gerektirmez. |
| D12 | Firebase entegrasyonu güvenlik açığı yaratıyor | Pi'ye sadece belirli bir koleksiyona olay yazabilen sınırlı bir hesap/Cloud Function verin. Kuralları emülatörde test edin (deponuzda `firestore-tests` zaten var). |

---

## 11. Jüri soru bankası

**S1. Bu sistem neden gerekli? Hastaneden çıkmadan önce zaten tansiyon ölçülüyor.**
C: Seans sonu ölçüm tek bir andır. Hasta kalkar, yürür, araçta oturur. Tansiyon
düşmesi bu süreçte de gelişebilir. Servis şoförü araç kullanırken birden fazla
hastayı izleyemez.

**S2. PPG ile tansiyon ölçülebilir mi?**
C: Klinik olarak doğrulanmış değil, biz de iddia etmiyoruz. Tansiyon düşmesine
eşlik eden kalp hızı, perfüzyon ve HRV değişimlerini izliyoruz.

**S3. Hareket halindeki araçta PPG sinyali bozulmaz mı?**
C: Bozulur. Bu yüzden araçta ikinci bir ivmeölçer var. Bilek ve araç hareketini
ayırıyor, gürültülü pencereleri atıyoruz. Kullanılabilir pencere oranını yol
tipine göre ölçtük: [sonuç].

**S4. Beta bloker kullanan hastada kalp hızı artmaz, ne yapıyorsunuz?**
C: Tek değişkene güvenmiyoruz. Perfüzyon indeksi ve hastanın kendi bildirimi de
skorda. Ayrıca mutlak değere değil, kişinin kendi referansına göre değişime
bakıyoruz.

**S5. Bileklik hangi kola takılıyor?**
C: Fistülsüz kola. Fistül koluna sıkı bir şey takılmaz, tansiyon ölçülmez.

**S6. Neden kural tabanlı skor, neden derin öğrenme değil?**
C: Veri az, açıklanabilirlik önemli. Klinisyen "neden alarm verdi?" sorusunun
cevabını görmeli. Lojistik regresyonla karşılaştırdık: [sonuç].

**S7. Yanlış alarm oranınız ne?**
C: Saatte [x]. Seviye 1 uyarılar sadece hastaya gidiyor, şoföre gitmiyor. Bu
tasarım yanlış alarmların sürüş güvenliğini etkilemesini önlüyor.

**S8. Veriler nerede saklanıyor?**
C: Ham veri sadece araçtaki cihazda, şifreli diskte. Buluta sadece "hasta kodu,
uyarı seviyesi, zaman" gidiyor. Kimlik bilgisi yok.

**S9. Sistem kaç para?**
C: Bileklik başı [x] $, araç merkezi [y] $. Bir servis aracı için toplam [z] $.

**S10. Kim kullanacak, kim parasını ödeyecek?**
C: Diyaliz servisi işleten belediyeler, özel diyaliz merkezleri ve hasta
taşıma hizmeti veren firmalar. [Varsa görüştüğünüz kurum].

**S11. Gerçek bir tansiyon düşmesi yakaladınız mı?**
C: Dürüst cevap. Yakalamadıysanız: "Bu olay seyrek ve fizibilite örneklemimiz
küçük. Ortostatik testle oluşturulan değişimlerde sistemin tepkisini gösterdik."

**S12. Bilek PPG'si neden, parmak daha iyi değil mi?**
C: Parmakta sinyal daha güçlü ama hasta için daha rahatsız ve hareketle daha
kolay düşer. İkisini karşılaştırdık: [sonuç]. (Karşılaştırmadıysanız: "Parmak
tipine geçmek B planımızdı.")

**S13. Aynı sistem başka nerede kullanılabilir?**
C: Kemoterapi sonrası, ameliyat sonrası taburculuk yolculuğu, yaşlı bakım
servisleri, engelli taşıma.

**S14. Atriyal fibrilasyonlu hastada ne olur?**
C: Atımlar arası süre düzensiz olur, HRV anlamını yitirir. Düzensizlik yüksekse
HRV'yi skordan çıkarıyoruz ve pencereyi işaretliyoruz.

**S15. Etik kurul onayınız var mı?**
C: Belge numarası. Yoksa hangi aşamada olduğunu ve B planını söyleyin.

---

## 12. Sunum akışı için öneriler
- **Açılış hikâyesi:** "Ayşe Hanım haftada üç gün, dört saat diyalize giriyor.
  Seanstan sonra servisle eve dönüyor. Arka koltukta başı dönüyor ama şoför
  fark etmiyor..." (kurgusal olduğunu belirtin).
- **Demo:** Bileklik kolunuzda. Ekranda canlı kalp hızı ve PI. Butona basınca
  telefonda (mevcut uygulamanız) koordinatöre bildirim düşsün. **Bu demo çok
  etkileyicidir** çünkü uçtan uca çalıştığını gösterir.
- **Grafikler:** Bland-Altman grafiği, yol tipine göre kullanılabilir veri
  oranı, ROC eğrisi.

---

## 13. Kaynaklar
- [Wearable PPG ile hemodiyalizde tansiyon izleme (MDPI Biomedicines 2024)](https://www.mdpi.com/2227-9059/12/6/1177)
- [NCT04680039 – Early Warning of Intradialytic Hypotension](https://clinicaltrials.gov/study/NCT04680039)
- [NCT02264522 – PPG ile ultrafiltrasyon pilotu](https://clinicaltrials.gov/study/NCT02264522)
- [ABD patenti – anormal kan hacmi ve basınç tespiti](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/12551114)
- [Michigan – IDH çalışması (2019)](https://microsystems.engin.umich.edu/wp-content/uploads/sites/141/2020/07/2019_Wang_IDH_AIM.pdf)
- [TND 2024 Kayıt Raporu özeti](https://avesis.ankara.edu.tr/yayin/63a6b9bc-0e80-45f5-b30d-098c1c0ab7b7/current-status-of-kidney-replacement-therapy-in-turkiye-a-summary-of-2024-turkish-society-of-nephrology-registry-report)
- [Diyaliz hastası sayısı haberi (Sağlık Bakanlığı Ekim 2024 verisi)](https://www.diken.com.tr/diyaliz-hastasi-nakil-listesine-neden-girmiyor/)
- [UC Davis – ulaşımın diyaliz hastalarına etkisi](https://health.ucdavis.edu/news/headlines/how-does-transportation-impact-dialysis-patient-outcomes/2024/09)
- [Hemodiyaliz ünitesi işleyiş prosedürü örneği (MCBÜ)](https://hkyb.mcbu.edu.tr/db_images/site_511/file/Dİ.PR.02%20HEMODİYALİZ%20ÜNİTESİ%20İŞLEYİŞ%20PROSEDÜRÜ%20Rev01.pdf)
- KDOQI Clinical Practice Guidelines for Cardiovascular Disease in Dialysis Patients (2005) — IDH tanımı için. Tam metni okuyun.
