# TÜBİTAK 2242 — 9 Alan × 3 = 27 Proje Kataloğu (ayrıntılı + özgünlük taramalı)

> **Bu dosya ne?** 9 alanın her birinden 3 proje. Her proje için şunlar var: sorun ve kimin sorunu, ne yapıyor, yöntem/algoritma/veri, donanım ve maliyet, doğrulama deneyi, özgünlük taraması (ne bulundu, fark ne), riskler, etik ve puan tahmini.
>
> **Nasıl oluştu?** İlk 27 fikirlik listede tarama sonunda 11 proje 🔴 (zaten yapılmış) çıkmıştı. Bu dosyada o 11 projenin yerine **yeni 11 fikir** konup taranmıştır. Kalan 16 projenin taraması önceki turdan gelir; bazılarına (1.2, 5.1, 5.3, 9.3) bu turda güncelleme araması yapılmıştır.
>
> **Tarama yöntemi ve sınırı:** Web araması (akademik makale, patent, ticari ürün, Türkçe kaynak). Proje başına 1–3 arama. Patent veritabanları ve geçmiş TEKNOFEST raporları **tam taranmadı**, makalelerin çoğunun sadece özeti görüldü. "Bulunamadı" ≠ "yok". Seçtiğiniz projeyi raporu yazmadan önce Google Scholar, Google Patents, TÜRKPATENT ve DergiPark'ta ayrıca tarayın.
>
> **İşaretler:** 🟢 ciddi boşluk var · 🟡 benzerleri var, fark açıkça tanımlanırsa yapılabilir · 🔴 doğrudan yapılmış (bu dosyada 🔴 yok, hepsi elendi)
>
> **Daha önce ayrıntılı dosyası yazılmış 4 proje:** 7.1 → `01-diyaliz-donus-izleme.md`, 5.3 → `02-kucukbas-gevis-tasmasi.md`, 9.3 → `03-otizm-sinif-ortam-olcer.md`, 6.3 → `04-kaynak-egitim-geri-bildirim.md`. Bu katalogda onların özeti var; ayrıntı için o dosyalara bakın.

---

## İçindekiler ve özet tablo

| # | Alan | Proje | Durum | Özgünlük | Yapılabilirlik | Etik kurul | Tahmini maliyet |
|---|---|---|---|---|---|---|---|
| 1.1 | Akıllı Şehir | Otobüste ayakta yolcu düşme riskine göre sürücü geri bildirimi | YENİ | 🟡 | Yüksek | Hafif (sürücü/yolcu) | 80–150 $ |
| 1.2 | Akıllı Şehir | Siren yönünü bulup işitme engelli yayaya gösteren kavşak birimi | eski | 🟡 | Orta | Hafif | 120–200 $ |
| 1.3 | Akıllı Şehir | Yağmur ızgarası tıkanma + yağış tahmini + temizlik rotası | eski | 🟡 | Orta | Yok | 150–300 $ |
| 2.1 | BİT | Şebeke frekansı (ENF) ile Türkiye referans veritabanı ve kayıt doğrulama | eski | 🟡 | Yüksek | Yok | 60–120 $ |
| 2.2 | BİT | Duyulamayan (ultrasonik) sesli komut saldırısı dedektörü | YENİ | 🟡 | Orta | Yok | 60–120 $ |
| 2.3 | BİT | Sabit hatta sentetik (yapay zekâ) ses uyarı cihazı | YENİ | 🟡 | **Düşük** (teknik risk) | Var | 80–150 $ |
| 3.1 | Eğitim | Türkçe sesli okuma akıcılığını ölçen çevrimdışı cihaz | YENİ | 🟡→🟢 | Orta | **Var (çocuk)** | 100–180 $ |
| 3.2 | Eğitim | Bağlama öğrencisi için makam entonasyon geri bildirimi | YENİ | 🟡 | Yüksek | Hafif | 60–120 $ |
| 3.3 | Eğitim | Görme engelli öğrenci için fonksiyon grafiği kızağı | eski | 🟡 | Yüksek | Hafif | 60–120 $ |
| 4.1 | Enerji-Çevre | Kömür sobası "üstten yakma" koçu (emisyon geri bildirimi) | YENİ | 🟡 | Yüksek | Hafif | 80–160 $ |
| 4.2 | Enerji-Çevre | Çamaşır makinesi atık suyunda mikrofiber sensörü | eski | 🟡 | Orta | Yok | 150–300 $ |
| 4.3 | Enerji-Çevre | Güneş enerjili su ısıtıcısında (termosifon) verim ve arıza izleme | YENİ | 🟡 | Yüksek | Yok | 50–100 $ |
| 5.1 | Gıda-Tarım | Fındık kurutmada aflatoksin riski izleme | eski | 🟡 | Orta | Yok | 100–200 $ |
| 5.2 | Gıda-Tarım | Yaş çay yaprağı kalite puanı | eski | 🟡 (zayıf) | Orta | Yok | 100–180 $ |
| 5.3 | Gıda-Tarım | Küçükbaş geviş sesi tasması (TinyML) | eski | 🟢 | Orta | **Hayvan deneyleri (HADYEK)** | 650–900 $ |
| 6.1 | Makine | Ultrasonik basınçlı hava kaçağı dedektörü + TL kaybı | eski | 🟡 | Yüksek | Yok | 60–120 $ |
| 6.2 | Makine | 3D yazıcıda motor akımından hata tespiti | eski | 🟡 | Yüksek | Yok | 60–120 $ |
| 6.3 | Makine | Kaynak eğitiminde ses + akım geri bildirimi | eski | 🟢 | Orta | Hafif | 250–450 $ |
| 7.1 | Sağlık | Diyaliz sonrası eve dönüşte araçta izleme | eski | 🟢 | Orta | **Var (hasta)** | 250–400 $ |
| 7.2 | Sağlık | Evde tüple beslenen hastada yatak başı açısı uyum sistemi | YENİ | 🟡 | Yüksek | Var | 50–100 $ |
| 7.3 | Sağlık | İnsülin kalemi sıcaklık maruziyeti ve etki kaybı tahmini | eski | 🟡 | Orta | Hafif | 40–90 $ |
| 8.1 | Savunma | Enkaz altı vuruş sesinin yerini bulan ucuz jeofon dizisi | YENİ | 🟡 | Orta | Yok | 150–300 $ |
| 8.2 | Savunma | Küçük İHA pisti/heliport için ucuz rüzgâr kesmesi ağı | YENİ | 🟡 | Orta | Yok | 200–400 $ |
| 8.3 | Savunma | Küçük pistlerde yabancı cisim (FOD) tespiti | eski | 🟡 (zayıf) | Orta | Yok | 200–400 $ |
| 9.1 | Sosyal | İşitme engelliler için yerinde P-dalgası algılayan deprem uyarıcısı | YENİ | 🟡 | Yüksek | Hafif | 50–100 $ |
| 9.2 | Sosyal | Mevsimlik tarım işçisi için çok dilli ısı stresi istasyonu | eski | 🟡 | Yüksek | Hafif | 80–150 $ |
| 9.3 | Sosyal | Otizmli öğrenciler için sınıf ortamı ölçer (flicker dahil) | eski | 🟢 | Yüksek | Hafif | 60–150 $ |

**Elenen 11 eski proje ve neden:** 1.1 tekerlekli sandalye haritası (MyPath vb.), 2.2 akım imzasıyla IoT zararlı yazılımı (DeepPower, patent), 2.3 Arduino SRAM-PUF (2025 makalesi), 3.1 akıllı breadboard (CircuitSense vb.), 3.2 blok flüt (yapılmış), 4.1 müsilaj şamandırası (ODTÜ 1001 projesi), 4.3 kireç tahmini (5+ patent), 7.2 disfaji mikrofonu (Purdue/Northwestern), 8.1 GPS karıştırma (Stanford), 8.2 müon ağı (gLOWCOST), 9.1 sabit hat dolandırıcılık (Phonely).

**Bu turda yeni aday olarak taranıp elenenler (tekrar önermeyin):**
- Yaya geçidinde radarla yürüme hızına göre yeşil süre uzatma: İngiltere'de "on-crossing detector" zaten kullanılıyor.
- Periton diyalizi atık sıvısında bulanıklık sensörü: CloudCath, klinik çalışmaları sürüyor.
- Topluluk buzdolabı izleme: Smart Micropantry (Washington Üniv.).
- İHA pervane çatlağı akustik testi: ADCP veri seti (2025) ve çok sayıda çalışma.
- Diyaliz hastası için akıllı su şişesi: MySleeve (Hollanda RCT).
- İşitme engelliler için sınıfta konuşan yönü gösteren ekran: SpeechCompass (2025).
- Ethernet kablosunda TDR ile dinleme tespiti: Cisco ve başka patentler.
- Kırsal yalnız yaşlı için LoRa ağı: Portekiz Zelar@CB vb.
- Meme kanseri sonrası lenfödem kol kılıfı: **Türkiye'de LYMPH-V** dahil birkaç çalışma.
- İHA kanadında buzlanma sensörü: patent ve APS 2024 çalışması.
- Juice jacking dedektörü: Paw Detector, PassMark.
- Otobüs durağında tekerlekli sandalye bildirimi: RFID tabanlı sistem, SmartStop.
- AirTag tespit eden Raspberry Pi: hazır PyPI paketi, Berkeley DeTagtive.
- AV fistül sesinden darlık tespiti: 2020–2026 arası çok sayıda çalışma.
- Süt yağı ölçümüyle adil ödeme: CARE Bangladeş, MIT J-WAFS.
- Oksijen konsantratörü kullanım uyumu: NOWOX (Air Liquide).

---

## En güçlü 8 proje (önerilen sıra)

| Sıra | Proje | Neden |
|---|---|---|
| 1 | 7.1 Diyaliz dönüş izleme 🟢 | Net literatür boşluğu, elinizde çalışan uygulama var, sosyal etki yüksek. Tek zorluk etik kurul. |
| 2 | 5.3 Küçükbaş geviş tasması 🟢 | Boşluğu bir sistematik derlemenin kendisi söylüyor. TinyML bilgisayar mühendisliğine çok uygun. |
| 3 | 9.3 Otizm sınıf ölçer 🟢 | 2026'da da otomatik flicker ölçen sistem bulunamadı. Teknik olarak kolay. |
| 4 | 6.3 Kaynak eğitimi 🟢 | Meslek liseleri üzerinden yaygın etki argümanı güçlü. |
| 5 | 3.1 Türkçe okuma akıcılığı 🟡→🟢 | Türkçe çocuk konuşmasında değerlendirilmiş ASR bulunamadı. MEB'in akıcı okuma vurgusu ile örtüşüyor. Çocuk verisi nedeniyle etik kurul gerekir. |
| 6 | 4.1 Soba yakma koçu 🟡 | Türkiye'ye özgü (kış hava kirliliği), ucuz, ölçülebilir etki (PM2.5 düşüşü). |
| 7 | 9.1 İşitme engelliler için deprem uyarıcısı 🟡 | Araştırmalar bu grubun uyarıya eşit erişimi olmadığını söylüyor. Türkiye bağlamı çok güçlü. |
| 8 | 1.1 Otobüste yolcu düşme riski 🟡 | Biyomekanik literatürü sağlam, belediyelerle iş birliği kolay, düşük maliyet. |

---
---

# 1. AKILLI ŞEHİRLER VE ULAŞIM

## 1.1 Otobüste ayakta yolcu düşme riskine göre sürücü geri bildirimi — YENİ 🟡

**Bir cümle:** Otobüse takılan ivmeölçerle sarsıntının ani değişimi (jerk) ölçülüyor. Ayakta yolcu varken sürüş yaşlı bir yolcuyu düşürecek düzeye çıkarsa sürücüye anında ışıklı uyarı veriliyor ve sefer sonunda bir "yumuşak sürüş puanı" çıkarılıyor.

**Sorun ve kimin sorunu**
- Otobüs içi düşmeler çarpışma dışı yaralanmaların başlıca nedeni. Yaşlı yolcular denge kaybında tek adım yerine çok adım atıyor, bu da düşme riskinin güçlü bir göstergesi.
- Laboratuvar çalışmaları denge için ivmenin büyüklüğünden çok **jerk**in (ivmenin değişim hızı) belirleyici olduğunu gösteriyor. Yüksek jerkte düşük ivmede bile tepki süresi yetmiyor.
- Önerilen konfor eşiği: tutunmadan dengede durmak için 1,0–1,5 m/s².
- **Kimin sorunu:** Yaşlı ve engelli yolcular, belediye otobüs işletmeleri (tazminat, şikâyet), sürücüler (neyi yanlış yaptığını bilmiyor).

**Ne yapıyor (yöntem)**
1. Araç tabanına sabitlenen IMU 100 Hz'de 3 eksen ivme ölçer. Yerçekimi bileşeni düşük geçiren filtreyle ayrılır.
2. Boylamsal ve yanal ivmeden jerk hesaplanır: `j[n] = (a[n] − a[n−1]) · fs`. Gürültüyü azaltmak için önce 5 Hz alçak geçiren filtre uygulanır.
3. **Bağlam bilgisi:**
   - Kapı durumu (kapı rölesinden veya kapı switch'inden): kapı kapandıktan sonraki ilk 10 s'de yolcular henüz oturmamış olabilir, eşik sıkılaştırılır.
   - Hız (GPS) ve durak yakınlığı.
4. **Olay tespiti:** Aşağıdaki iki koşuldan biri sağlanırsa "sert olay" sayılır. Olay türü kalkış, fren, viraj veya tümsek olarak etiketlenir.
   - |a| > 1,5 m/s² ve |j| > eşik
   - |j| > 2·eşik
5. **Sürücü geri bildirimi:** Torpidoda 3 renkli LED. Yeşil: iyi. Sarı: sınırda. Kırmızı: ayakta yolcu için riskli. Ses yok, çünkü dikkat dağıtmamalı.
6. **Sefer sonu raporu:** Raspberry Pi'de 100 km başına sert olay sayısı, olayların haritası (hangi kavşak, hangi durak) ve sürücü puanı. Bu harita ayrıca **altyapı sorunlarını** da gösterir: tümsek, kötü kavşak geometrisi.

**Veri**
- Kendi toplanacak veri: gönüllü bir belediye/özel halk otobüsünde 2–4 hafta kayıt.
- **Referans:** Kabin içine ikinci bir IMU ve kamera konur (yüzler bulanıklaştırılır veya kamera sadece yolcu ayaklarını görecek açıda yerleştirilir). Yolcuların tutunma, adım atma ve sendeleme anları etiketlenir.
- Laboratuvar fazı (etik onaylı): Sağlıklı gönüllüler hareketli araçta emniyet kemeri benzeri koruma ile ayakta durur, basınç plakası veya ayak bileği IMU'su ile denge tepkisi ölçülür.

**Doğrulama deneyi**
- **H1:** Jerk tabanlı skor sendeleme olaylarını yalnız ivme tabanlı skordan daha iyi ayırt eder (ROC-AUC karşılaştırması, DeLong testi).
- **H2:** Anlık LED geri bildirimi, 2 haftalık kullanım sonrası sürücü başına sert olay oranını azaltır. Desen: ABA (geri bildirim kapalı → açık → kapalı), sürücü içi karşılaştırma, Wilcoxon işaretli sıralar testi.

**Donanım ve maliyet (≈80–150 $)**
- ESP32 veya Raspberry Pi Zero 2 W
- IMU (ICM-42688 veya MPU-6050; bütçe varsa daha düşük gürültülü olanı)
- GPS (NEO-6M/M8N)
- 3 renkli LED paneli
- Kapı sinyali için optokuplör (araç elektriğine dokunmadan, izinle)
- 12/24 V → 5 V DC-DC çevirici, SD kart

**Özgünlük taraması**
- **Bulunanlar:**
  - Biyomekanik: Krašna ve ark. 2021 (Frontiers), UCL Karekla–Tyler çalışmaları, UTS 2024 otobüs titreşim çalışması ("jerk ivmeden daha iyi gösterge olabilir").
  - Barabino ve ark. 2019 (IEEE T-ITS): sürücü davranışını düzenlemek için gerçek zamanlı konfor ölçeği.
  - Tahran BRT: akıllı telefonla jerk ölçümü, kazalarla korelasyon.
  - Ticari filo telematiği (GreenRoad vb.): sert fren/hızlanma puanı veriyor.
- **Fark:**
  1. Eşik **ayakta yaşlı yolcunun denge biyomekaniğinden** türetiliyor, yakıt veya kaza değil.
  2. Kapı/kalkış bağlamı ile dinamik eşik.
  3. Sert olay haritasının **altyapı bakımına** kullanılması.
  4. Türkiye'de belediye otobüslerinde uygulama.
- **Zayıf nokta:** Ticari telematik "sert sürüş" zaten ölçüyor. Jüri "bu zaten var" diyebilir. Cevap: "Ticari sistemler yakıt ve kaza odaklı, eşiği yolcunun dengesinden türetmiyor. Biz eşiği biyomekanik literatüre dayandırıp sendeleme olaylarıyla doğruluyoruz."

**Riskler:** Belediyenin araca cihaz takmaya izin vermesi. Sürücü sendikasının "gözetim" itirazı (çözüm: puan kişisel değil eğitim amaçlı, sürücü onamı). Kamerada yolcu mahremiyeti (KVKK).

**Etik:** Sürücü onamı. Yolcu kamerası kullanılırsa bilgilendirme yazısı ve yüz bulanıklaştırma. Laboratuvar fazı için insan araştırmaları etik kurulu.

**Puan tahmini (10 üzerinden):** Özgünlük 6 · Yöntem 8 · Uygulanabilirlik 8 · Yaygın etki 7

---

## 1.2 Siren yönünü bulup işitme engelli yayaya gösteren kavşak birimi — 🟡

**Bir cümle:** Kavşaktaki yaya butonu direğine takılan mikrofon dizisi ambulans sirenini tanıyor, hangi koldan geldiğini hesaplıyor ve butondaki ok ışığı ile titreşimle işitme engelli yayaya "karşıya geçme, ambulans sağdan geliyor" diyor.

**Sorun ve kimin sorunu**
- İşitme engelli yaya sireni duymuyor. Görsel uyarı da sadece doğru yöne bakıyorsa işe yarıyor. Bir patent, ışığın düz gittiğini ve dik sokaktaki kişinin göremeyeceğini açıkça belirtiyor.
- **Kimin sorunu:** İşitme engelliler, kulaklıkla yürüyenler, yaşlılar, ambulans şoförleri (yola çıkan yaya).

**Yöntem**
1. **Siren tanıma:** 16 kHz örnekleme, 1 s'lik pencerelerde log-mel spektrogram, küçük bir CNN. Türk ambulans sirenlerinin "wail/yelp/hi-lo" desenleri ve kentsel gürültü (korna, motor, müzik) ile eğitilir. Veri olarak UrbanSound8K ve kendi kayıtlarınız kullanılır.
2. **Yön kestirimi (DOA):** 4 mikrofonlu dizi (ReSpeaker), GCC-PHAT ile mikrofon çiftleri arası zaman farkı, SRP-PHAT ile açı. Açı kavşağın kollarına eşlenir (ör. 0–90° = Atatürk Cd. kuzey).
3. **Yaklaşma/uzaklaşma:** Doppler kayması ve ses seviyesinin artış eğilimi.
4. **Çıktı:** Yaya butonundaki 4 yönlü LED ok, titreşim motoru ve (varsa) yaya sinyalini kırmızıda tutma önerisi. Sinyal kontrolüne doğrudan müdahale **yok**, sadece öneri; güvenlik gereği.

**Veri ve doğrulama**
- Gerçek ambulans kaydı az olacağı için hoparlörle siren sesi çalınan kontrollü sahne testleri (boş otopark) yapılır. Ardından gerçek kavşakta 2–4 hafta pasif kayıt.
- **Metrikler:**
  - Tanıma: duyarlılık ve 1 saatteki yanlış alarm sayısı
  - Yön: ortalama mutlak açı hatası (literatürde 7,5° medyan hata raporlanmış)
  - Uyarı süresi: siren tespiti ile aracın kavşağa varışı arasındaki fark
- **Kullanıcı testi:** İşitme engelli gönüllülerle (dernek iş birliği) SUS anketi ve ok anlaşılırlığı testi.

**Donanım (≈120–200 $):** Raspberry Pi 4, ReSpeaker 4-mic dizi, ESP32 (buton birimi), titreşim motoru, LED matris, IP65 kutu.

**Özgünlük taraması**
- **Bulunanlar:**
  - Türkiye'de siren tanıyıp titreşimle uyaran bir lise bilekliği projesi var (TEKNOFEST); yön bilgisi vermiyor.
  - Araç içi siren yönü bulma patentleri ve sürücü uyarısı.
  - Telefonla yön gösteren patent.
  - Siren duyunca yanıp sönen eski kavşak ışığı patenti.
  - 2018 arXiv siren lokalizasyonu.
- **Fark:** **Kavşak altyapısında** yön bulup yayaya **yönlü** (kol bazında) dokunsal/görsel uyarı. 2025–2026 güncelleme aramasında da sahada kullanılan böyle bir ürün bulunamadı.

**Riskler:** Kavşakta yansımalar (binalardan yankı) yön hatası yapar. Belediyeden izin almak gerekir. Yanlış alarm güveni düşürür.

**Puan tahmini:** Özgünlük 7 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 7

---

## 1.3 Yağmur ızgarası tıkanma tahmini + yağış + öncelikli temizlik rotası — 🟡

**Bir cümle:** Izgaraların içine takılan mesafe sensörleri birikme oranını ölçüyor. Meteoroloji yağış tahminiyle birleşince "yağmurdan önce temizlenmesi gereken ızgaralar" listesi ve en kısa temizlik rotası çıkıyor.

**Sorun ve kimin sorunu:** Ani sağanaklarda tıkalı ızgaralar alt geçit ve cadde taşkınlarına yol açıyor. Temizlik ekipleri ızgaraları sırayla geziyor, hangisinin acil olduğunu bilmiyor. **Kimin sorunu:** Belediye fen işleri, esnaf, sürücüler.

**Yöntem**
1. **Ölçüm:** Izgara altına VL53L1X ToF sensörü (birikme yüksekliği) ve kapasitif su seviyesi sensörü. Günde 4 ölçüm. LoRa ile gönderim.
2. **Birikme modeli:** Her ızgara için birikme hızı tahmini (doğrusal + mevsim/yaprak dökümü etkisi). Rüzgâr, ağaç yakınlığı ve pazar yeri gibi açıklayıcı değişkenler kullanılır.
3. **Risk skoru:**
   - Formül: `Risk = P(tıkanma) × beklenen yağış (MGM tahmini) × havza önemi`
   - Havza önemi: alt geçit, eğim, geçmiş taşkın kayıtları.
4. **Rota:** Kapasiteli araç rotalama (CVRP / öncelikli gezgin satıcı). Python OR-Tools ile, zaman pencereli: yağıştan önce bitmeli.

**Doğrulama**
- 10–20 ızgarada 2–3 ay ölçüm. Tahmin edilen ile ölçülen birikme farkı (MAE).
- **Simülasyon:** Mevcut sabit rotaya karşı risk öncelikli rota. Metrik: yağış anında tıkalı ızgara sayısı (belediye verisiyle).

**Donanım (≈150–300 $):** 10–20 düğüm × (Arduino Pro Mini/ESP32-C3 + VL53L1X + RFM95 LoRa + pil), Raspberry Pi + LoRa ağ geçidi.

**Özgünlük taraması**
- **Bulunanlar:** 2024'te LoRaWAN ve ultrasonik sensörle tıkanma sınıflandırması (sciforum); Almanya'da sahada çalışan ticari sistemler.
- **Fark:** **Yağış tahminine bağlı risk modeli** ve **öncelikli temizlik rotası optimizasyonu**. Sensör kısmı özgün değil, karar kısmı özgün.

**Riskler:** Izgara içi ortam çok kirli; sensör camı kirlenir (çözüm: eğimli koruyucu, kendi kendini kontrol eden referans ölçüm). LoRa sinyali metal ızgaradan zor çıkar. Belediye izni gerekir.

**Puan tahmini:** Özgünlük 6 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 7

---
---

# 2. BİLGİ VE İLETİŞİM TEKNOLOJİLERİ

## 2.1 Şebeke frekansı (ENF) ile Türkiye referans veritabanı ve kayıt doğrulama — 🟡

**Bir cümle:** Türkiye'nin birkaç şehrinde şebeke frekansı sürekli kaydedilip açık bir referans veritabanı oluşturuluyor. Ses/video kaydındaki 50 Hz uğultu bu veritabanıyla eşleştirilerek kaydın ne zaman çekildiği ve kesilip biçilip biçilmediği (kurgu) tespit ediliyor.

**Sorun ve kimin sorunu**
- Deepfake ve kurgulanmış kayıtlar mahkemede ve kamuoyunda tartışmalı. Bir kaydın zamanını doğrulamanın donanım tabanlı, bağımsız bir yolu ENF.
- **Kimin sorunu:** Adli bilişim uzmanları, gazeteciler (doğrulama), mahkemeler.

**Yöntem**
1. **Referans kaydı:** İzolasyonlu düşürücü trafo (230 V → 9 V AC), gerilim bölücü, ADC (1 kHz). Sıfır geçiş yöntemi veya STFT ile anlık frekans (çözünürlük ~1 mHz). GPS PPS ile zaman damgası.
2. **Çok nokta:** 3–4 şehirde aynı düzenek. Türkiye tek senkron şebeke (ENTSO-E'ye bağlı) olduğu için frekans her yerde aynı olmalı; noktalar arası farklar ölçüm hatasını gösterir.
3. **Kayıttan ENF çıkarma:** Kaydın 50 Hz veya 100 Hz harmoniği etrafında dar bant filtre, STFT ve tepe takibi (alt-bin interpolasyonu ile).
4. **Eşleştirme:** Kayıttaki ENF dizisi ile veritabanı arasında kayan pencere normalize çapraz korelasyon. En iyi eşleşme zamanı ve güven skoru.
5. **Kurgu tespiti:** ENF dizisinde ani faz/frekans süreksizliği varsa kesme veya ekleme var demektir.

**Veri ve doğrulama**
- Kendi kayıtlarınız: telefonla prize yakın ortamda farklı sürelerde kayıtlar.
- **Metrikler:**
  - Zaman bulma doğruluğu: süreye göre doğru eşleşme oranı (30 s, 1 dk, 5 dk kayıtlar)
  - Kurgu tespiti için ROC
- Referans karşılaştırma: ENTSO-E veya açık veri setlerindeki frekans (varsa) ile kendi ölçümünüzün farkı.

**Donanım (≈60–120 $):** Arduino/ESP32, izolasyon trafosu (güvenlik için mutlaka hazır, sertifikalı küçük trafo), GPS modülü (PPS), Raspberry Pi.

**Özgünlük taraması**
- **Bulunanlar (önceki iddiam düzeltildi):** Uludağ Üniversitesi'nde ENF adli analiz tezi var, Vatansever–Dirik makaleleri var. Avrupa şebeke frekansı veri setinde Türkiye ölçümleri de var.
- **Fark:** **Sürekli çalışan, açık erişimli, çok noktalı Türkiye referans veritabanı** ve bunun video/deepfake doğrulamasına uygulanması. Yöntem yeni değil; altyapı ve uygulama yeni.
- **Zayıf nokta:** Jüri "akademide zaten var" diyebilir. Cevap: "Yöntem var; Türkiye için herkesin kullanabileceği sürekli bir referans veritabanı yok, biz bunu kuruyoruz."

**Riskler:** Şebekeye bağlanma (elektrik güvenliği). Bu yüzden sadece hazır kapalı adaptör/trafo kullanın, açık devre yok. Kısa kayıtlarda (30 s altı) eşleşme güvenilmez. LED aydınlatmalı ortamlarda uğultu zayıf.

**Puan tahmini:** Özgünlük 6 · Yöntem 8 · Uygulanabilirlik 8 · Yaygın etki 6

---

## 2.2 Duyulamayan (ultrasonik) sesli komut saldırısı dedektörü — YENİ 🟡

**Bir cümle:** Akıllı hoparlör veya telefonun yanına konan küçük bir cihaz, insanın duyamadığı 20 kHz üstü taşıyıcılara bindirilmiş sesli komutları (DolphinAttack tipi) algılayıp uyarıyor ve gerekirse cihazın mikrofonunu maskeleme sesiyle körleştiriyor.

**Sorun ve kimin sorunu**
- Ultrasonik taşıyıcıya modüle edilen komut mikrofonun doğrusal olmayan davranışı yüzünden demodüle olur. Asistan "kapıyı aç", "şu numarayı ara" gibi komutları insan duymadan alır.
- 2025'te akustik metamalzeme ve Raspberry Pi ile **taşınabilir, gizli** saldırı (MetaAttack) gösterildi. Saldırı ucuzladı.
- **Kimin sorunu:** Akıllı ev kullanıcıları, ofisler (toplantı odasındaki asistanlar), araç içi sesli sistemler.

**Yöntem**
1. **Algılama donanımı:** 192 kHz örnekleme yapabilen bir ADC'ye bağlı, 80 kHz'e kadar yanıtı olan MEMS ultrasonik mikrofon (ör. Knowles SPU0410LR5H; Raspberry Pi'ye I2S veya USB ses kartıyla bağlanır).
2. **Öznitelikler:**
   - 20–50 kHz bant enerjisi ve spektral tepe.
   - **Zarf korelasyonu:** Ultrasonik bandın genliğinin zarfı ile 300–3400 Hz konuşma bandı arasındaki çapraz korelasyon. Saldırıda yüksek olur, çünkü taşıyıcı konuşmayla modüle edilmiştir.
   - Taşıyıcı frekansında AM yan bantları.
3. **Sınıflandırıcı:** Kural tabanlı eşik + küçük bir gradyan artırmalı ağaç veya 1D-CNN. Negatif sınıf: ultrasonik gürültü kaynakları (köpek kovucu, park sensörü, bazı LED sürücüler, anahtarlamalı güç kaynakları).
4. **Tepki:**
   - LED/telefon bildirimi.
   - İsteğe bağlı **aktif maskeleme:** Aynı bantta rastgele gürültü yayarak demodüle edilen komutu bozmak. Literatürdeki "komut iptali" fikrinin basit versiyonu.

**Veri ve doğrulama**
- Saldırı düzeneğini kendiniz kurarsınız (laboratuvarda, kendi cihazınıza, etik sorun yok): ultrasonik hoparlör + AM modülasyonu + ses komutları.
- **Değişkenler:** Mesafe (0,5–5 m), taşıyıcı (25/30/40 kHz), komut türü, ortam gürültüsü.
- **Metrikler:** Duyarlılık, 24 saatte yanlış alarm sayısı (normal ev ortamında), tespit gecikmesi (komut bitmeden uyarı verebiliyor mu?).
- **Maskeleme etkisi:** Asistanın komutu tanıma oranı (maskeleme var/yok).

**Donanım (≈60–120 $):** Raspberry Pi 4, ultrasonik MEMS mikrofon + 192 kHz ses kartı, ultrasonik piezo hoparlör (maskeleme), saldırı düzeneği için ikinci hoparlör ve amfi.

**Özgünlük taraması**
- **Bulunanlar:**
  - DolphinAttack (2017) yazılım savunması: küçük bir SVM, 10 eğitim ve 14 test örneği; sonraki makaleler bunun zayıf olduğunu söylüyor.
  - EarArray: cihazın kendi çoklu mikrofonlarıyla zayıflama farkı.
  - **ABD patenti US10957341:** Spektrogram + sinir ağı ile ultrasonik saldırı dedektörü. Bu en yakın iş, ama cihazın **içine** gömülü.
  - Raspberry Pi literatürde sadece **saldırı** tarafında geçiyor (MetaAttack 2025).
- **Fark:** Herhangi bir asistanın yanına konan **harici, üreticiden bağımsız bekçi cihaz** + gerçek ev ortamında yanlış alarm ölçümü + basit aktif maskeleme.
- **Zayıf nokta:** Saldırının gerçek dünyada yaygınlığına dair veri yok. Jüri "gerçek tehdit mi?" diyebilir. Cevap: "Saldırının maliyeti 2025'te düştü; savunma tarafında üreticiden bağımsız ucuz bir çözüm yok."

**Riskler:** Ultrasonik mikrofon ve 192 kHz ses kartı bulmak; Raspberry Pi ile I2S ayarı zor olabilir. Maskelemenin evcil hayvanları rahatsız etmesi (köpekler 45 kHz'e kadar duyar), bu yüzden düşük güç ve kısa süre.

**Etik:** Saldırı düzeneği sadece kendi cihazlarınızda kullanılır. Rapor saldırı kodunu ayrıntılı paylaşmamalı (sorumlu açıklama).

**Puan tahmini:** Özgünlük 7 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 6

---

## 2.3 Sabit hatta sentetik (yapay zekâ) ses uyarı cihazı — YENİ 🟡 (yüksek teknik risk)

**Bir cümle:** Yaşlıların sabit hat telefonuna takılan, internetsiz çalışan bir kutu. Arayanın sesinin yapay zekâ ile klonlanmış olma olasılığını ve konuşmada "para gönder, kimseye söyleme" tipi kalıpları birlikte değerlendirip ekranda ve aile telefonuna uyarı veriyor.

**Sorun ve kimin sorunu**
- Ses klonlamayla "torununuz kaza yaptı" dolandırıcılığı yaygınlaşıyor.
- Mevcut tespit araçları **akıllı telefonda** (Vicall, Hiya, Google), operatör ağında veya bulutta çalışıyor. **Sabit hat kullanan yaşlılar** bunlardan yararlanamıyor.
- **Kimin sorunu:** Yalnız yaşayan yaşlılar, aileleri, bankalar.

**Yöntem**
1. **Telefon hattı arayüzü:** Hazır, onaylı bir telefon kayıt adaptörü (izolasyonlu) veya hoparlör modundan mikrofon. Hatta elektriksel müdahale **yapılmaz**; Türk Telekom kurallarına uyum için hazır adaptör şart.
2. **Sentetik ses skoru:**
   - Önceden eğitilmiş hafif bir deepfake ses dedektörü (ör. AASIST-L veya RawNet2'nin küçük sürümü). ASVspoof veri setleriyle eğitilip **8 kHz telefon bandına indirgenmiş** veriyle ince ayar yapılır.
   - Türkçe klon ses örnekleri açık kaynak TTS/ses klonlama araçlarıyla, **sadece takım üyelerinin kendi sesleri ve onamıyla** üretilir.
3. **Senaryo kalıbı skoru:** Cihaz içinde çalışan Türkçe konuşma tanıma (Vosk veya küçük Whisper) ile anahtar ifade ve niyet tespiti: aciliyet, gizlilik talebi, para/IBAN, kurum taklidi.
4. **Füzyon:** İki skor birleştirilir (lojistik regresyon). Eşik aşılırsa ekranda büyük harfle "DİKKAT: Telefonu kapatın, yakınınızı kendiniz arayın" yazar ve aileye SMS gider (GSM modülü).
5. **Gizlilik:** Ses kaydı tutulmaz, sadece skorlar tutulur. Her şey cihazda işlenir.

**Doğrulama**
- **Senaryo testi:** Gönüllü "arayanlar" gerçek ve klon sesle önceden yazılmış senaryoları okur. Veri dağılımı: Klon sesler / gerçek sesler / normal aile konuşmaları.
- **Metrikler:**
  - EER (eşit hata oranı) — telefon bandında
  - Senaryo tespiti için duyarlılık ve gün başına yanlış alarm (gerçek ev aramaları, onamlı)
- **Genelleme testi:** Eğitimde görülmemiş klonlama aracıyla üretilmiş sesler. Bu, literatürdeki en büyük zayıflık.

**Donanım (≈80–150 $):** Raspberry Pi 4/5, telefon kayıt adaptörü, 3,5" ekran, SIM800/SIM7600 GSM modülü.

**Özgünlük taraması**
- **Bulunanlar:**
  - Önceki 9.1 projesi (anahtar kelime ile dolandırıcılık uyarısı) Phonely (İngiltere) yüzünden 🔴 çıkmıştı.
  - Sentetik ses tespiti: telefon uygulamaları (Vicall, Hiya), Google'ın arayan doğrulaması, operatör çözümleri.
  - Bu aramada **çevrimdışı çalışan sabit hat cihazı** bulunamadı.
- **Fark:** Sabit hat + çevrimdışı + **sentetik ses skoru ile Türkçe senaryo skorunun birleştirilmesi**.
- **Dürüst uyarı:** Deepfake ses dedektörleri yeni klonlama araçlarına genellemede çok zayıf. 8 kHz telefon bandı bilgiyi daha da azaltıyor. Sentetik ses skoru tek başına güvenilmez çıkabilir; o durumda proje "senaryo kalıbı" tarafına kayar ve 🔴 olan eski 9.1'e yaklaşır. **Bu yüzden riskli bir proje.**

**Etik:** Ses verisi biyometrik → KVKK özel nitelikli veri. Klon ses üretimi sadece onam veren takım üyelerinin sesiyle yapılır. Ev testleri için etik kurul ve aile onamı gerekir.

**Puan tahmini:** Özgünlük 7 · Yöntem 6 · Uygulanabilirlik 4 · Yaygın etki 8

---
---

# 3. EĞİTİM

## 3.1 Türkçe sesli okuma akıcılığını ölçen çevrimdışı cihaz — YENİ 🟡→🟢

**Bir cümle:** İlkokul öğretmeni için masa üstü bir cihaz. Çocuk ekrandaki metni sesli okuyor, cihaz internetsiz olarak dakikada doğru okunan kelime sayısını (DDOKS), atlanan/yanlış okunan kelimeleri ve duraksamaları çıkarıp öğretmene rapor veriyor.

**Sorun ve kimin sorunu**
- Okuma akıcılığı ölçümü (ör. 1 dakikalık okuma testi) öğretmenin kronometreyle tek tek dinlemesini gerektiriyor. 30 kişilik sınıfta bu saatler sürüyor ve değerlendiriciler arası tutarlılık düşük.
- Okuma güçlüğü erken fark edilmezse çocuk tüm derslerde geri kalıyor.
- **Kimin sorunu:** Sınıf öğretmenleri, rehberlik servisi, veliler, okuma güçlüğü (disleksi riski) olan çocuklar.

**Yöntem**
1. **Metin bilinçli konuşma tanıma:** Okunacak metin önceden bilindiği için serbest ASR yerine **zorlamalı hizalama (forced alignment)** kullanılır. Kelime düzeyinde zaman damgası ve güven skoru çıkar.
   - Araçlar: Vosk Türkçe modeli + metne özel dil modeli (sadece o metnin kelimeleri ve olası okuma hataları), veya küçük Whisper + CTC hizalama.
2. **Hata türleri:** Atlama, ekleme, yanlış okuma (fonetik benzerlik ile ayırt edilir), tekrar, kendi kendini düzeltme, 3 s üstü duraksama.
3. **Ölçütler:**
   - DDOKS (doğru kelime/dakika)
   - Doğruluk yüzdesi
   - Prozodi göstergeleri: cümle sonu duraksaması, perde değişimi
4. **Türkçeye özgü sorun:** Sondan eklemeli dil. "kitaplarımızdan" gibi uzun kelimelerde ek atlama hatası yaygın. Hata türleri **ek düzeyinde** sınıflandırılır (Zemberek/TRmorph ile morfolojik ayrıştırma).
5. **Gizlilik:** Ses cihazda işlenir ve silinir, sadece sayısal sonuç saklanır.

**Veri ve doğrulama**
- **Altın standart:** İki eğitimli değerlendiricinin (sınıf öğretmeni) bağımsız puanlaması. Değerlendiriciler arası uyum ICC ile ölçülür.
- **Cihaz–insan uyumu:**
  - DDOKS için ICC(2,1) ve Bland-Altman; hedef ICC > 0,90.
  - Kelime düzeyi hata tespiti için duyarlılık ve kesinlik.
- **Örneklem:** 1–4. sınıflardan 60–120 çocuk, MEB'in kullandığı düzeyde metinler.
- **Zaman tasarrufu:** Öğretmenin sınıf başına harcadığı süre (elle/cihazla).

**Donanım (≈100–180 $):** Raspberry Pi 5 (8 GB; ASR için), yaka mikrofonu veya USB mikrofon, 7" dokunmatik ekran, kutu.

**Özgünlük taraması**
- **Bulunanlar:**
  - İngilizce ve Hollandaca için ASR ile otomatik okuma akıcılığı ölçümü (AIME-Con 2026, Hollanda okuma doğruluğu çalışması, Gana çocuk konuşması çalışması).
  - **Cihazda (on-device) ORF değerlendirme patenti** (US12633231).
  - Türkçe için kâğıt tabanlı RCF-SAT ölçeği (7–10 yaş, 457 öğrenci).
  - Türkçe konuşma derlemi ve ASR (Polat & Oyucu 2020).
  - **Türkçe çocuk okuma konuşması üzerinde değerlendirilmiş bir ASR ve çevrimdışı Türkçe ORF ürünü bulunamadı.**
- **Fark:** Türkçe + çocuk sesi + ek düzeyinde hata analizi + çevrimdışı (KVKK uyumlu).
- **Zayıf nokta:** Çocuk sesinde ASR hata oranı yüksek. Zorlamalı hizalama bu sorunu azaltır ama tamamen çözmez.

**Riskler:** Okullarda veri toplama için **MEB araştırma izni** (il milli eğitim müdürlüğü) ve etik kurul. Ses kaydı çocuk verisi, veli onamı şart. Bu süreç 1–3 ay sürebilir, erken başlayın.

**Puan tahmini:** Özgünlük 8 · Yöntem 8 · Uygulanabilirlik 6 · Yaygın etki 9

---

## 3.2 Bağlama öğrencisi için makam entonasyon geri bildirim sistemi — YENİ 🟡

**Bir cümle:** Bağlama çalan öğrencinin çaldığı her notanın, çalıştığı makamın gerektirdiği koma sesine ne kadar yakın olduğunu ölçüp anlık gösteren ve zamanla gelişimini raporlayan bir alıştırma sistemi.

**Sorun ve kimin sorunu**
- Türk müziğinde koma sesleri (ör. Hüseyni'de segâh, Uşşak'ta eksik segâh) Batı akort aletleriyle doğru ölçülemiyor. Öğrenci öğretmensiz çalışırken yanlış perde basıyor, fark etmiyor.
- Bağlamanın perdeleri bağlanabilir/kaydırılabilir. Perde yeri hatası da yaygın.
- **Kimin sorunu:** Konservatuvar hazırlık öğrencileri, Halk Eğitim Merkezi kursiyerleri, Güzel Sanatlar Lisesi öğrencileri, müzik öğretmenleri.

**Yöntem**
1. **Perde (pitch) tespiti:** pYIN veya CREPE-tiny ile sürekli f0 tespiti. Bağlamanın tellerinin çift/üçlü olması ve tınısı nedeniyle oktav hatasını önlemek için harmonik toplam spektrum.
2. **Makam şablonu:** AEU (Arel-Ezgi-Uzdilek) 24 perde sistemi ve **halk müziği icrasında ölçülmüş gerçek perde konumları** (literatürde Bozkurt ve ark. makam perde dağılımı çalışmaları). Öğretmen kendi icrasını da referans olarak kaydedebilir.
3. **Nota segmentasyonu:** Başlangıç (onset) tespiti ve her notanın kararlı bölümünün medyan f0'ı. Sapma **koma (1/53 oktav ≈ 22,6 cent)** cinsinden gösterilir.
4. **Geri bildirim:** Ekranda "segâh: +1,5 koma tiz" gibi okunur ifade ve perde haritası. Oturum sonunda hangi perdede sistematik hata yapıldığı (ör. "perde bağı 3 mm ileri kaymış olabilir").
5. **Donanımsal yenilik:** Sapta (klavye) perde bağlarının konumunu manyetik/hall sensör veya cetvel kamera ile okuma. Hata perde yerinden mi parmak basıncından mı kaynaklanıyor ayrıştırılır. Opsiyoneldir.

**Veri ve doğrulama**
- **Teknik doğrulama:** Sinyal üretecinden bilinen frekanslar ve usta icracı kayıtları; f0 hatası (cent).
- **Öğrenme deneyi:** 20–40 öğrenci, iki grup (sistemle/sistemsiz alıştırma), 4–6 hafta. Ön test/son test: hedef perdeden ortalama mutlak sapma (cent). Kör değerlendirme için ayrıca uzman puanı. ANCOVA.
- **SUS** kullanılabilirlik anketi.

**Donanım (≈60–120 $):** Raspberry Pi 4 veya sadece bilgisayar yazılımı + kontak mikrofon (piezo, gövdeye yapışır, ortam sesini almaz), USB ses kartı, ekran. Opsiyonel: hall sensör dizisi.

**Özgünlük taraması**
- **Bulunanlar:**
  - Makam akort uygulamaları: Sala Tune, Meşk Tune (bağlama özelliği var), Akort+ (53 koma AEU), Maqam Eastern Tuner.
  - Batı müziği için entonasyon eğitim cihazı patentleri.
  - Bunlar **akort aleti**. Öğrencinin icrasını makam bağlamında zaman içinde değerlendiren ve notlandıran bir **eğitim sistemi** bulunamadı.
- **Fark:**
  1. Akort değil **icra sırasında entonasyon değerlendirmesi**.
  2. Makam bağlamı.
  3. Gelişim takibi.
  4. Kontrollü öğrenme deneyiyle etkinlik kanıtı.
- **Zayıf nokta:** "Akort uygulaması zaten var" itirazı. Cevap: "Onlar tek nota akort ediyor; biz icrayı makama göre değerlendirip öğrenme etkisini deneyle ölçüyoruz."

**Riskler:** Halk müziğinde "doğru perde" tartışmalı (yöresel farklar). Çözüm: öğretmenin referans icrası şablon olarak kullanılabilir.

**Puan tahmini:** Özgünlük 7 · Yöntem 7 · Uygulanabilirlik 8 · Yaygın etki 6

---

## 3.3 Görme engelli öğrenci için fonksiyon grafiği kızağı — 🟡

**Bir cümle:** Öğrenci fiziksel bir kızağı x ekseni boyunca kaydırıyor. y değeri ses perdesi ve titreşim şiddetiyle veriliyor. Kök, tepe, dönüm noktası ve asimptotta ayrı dokunsal işaretler geliyor.

**Sorun ve kimin sorunu**
- Görme engelli öğrenciler fonksiyon grafiklerini (lise matematiği, fizik) kabartma kâğıtla öğreniyor. Bu her grafik için ayrı basım gerektiriyor ve dinamik değil.
- **Kimin sorunu:** Görme engelli lise ve üniversite öğrencileri, görme engelliler okulu öğretmenleri, kaynaştırma öğrencisi olan sınıflar.

**Yöntem**
1. **Donanım:** Lineer potansiyometre veya optik enkoderli kızak (x konumu). Kızak üzerinde parmak altında titreşim motoru. Ayrıca bir servo ile **y yüksekliğini fiziksel olarak gösteren** küçük bir pim (asıl fark).
2. **Sonifikasyon:** y değeri 200–1000 Hz'e logaritmik eşlenir. Negatif y'de tını değişir (kare dalga). x eksenini kesme anında "tık" sesi.
3. **Önemli noktalar:** Sayısal türev ile kök, ekstremum ve büküm noktası. Asimptota yaklaşırken artan titreşim.
4. **Fonksiyon girişi:** Öğretmen bilgisayardan/telefondan formül girer, ya da öğrenci sesle söyler ("y eşittir x kare eksi dört").

**Doğrulama**
- 10–20 görme engelli öğrenci (görme engelliler okulu iş birliği), görev tabanlı test: "Bu fonksiyonun kaç kökü var?", "Artan mı azalan mı?", "Maksimum nerede?"
- Karşılaştırma: Kabartma grafik / yazılım sonifikasyonu / kızak. İç-denek desen, doğruluk ve süre. Friedman testi.
- **NASA-TLX** bilişsel yük anketi.

**Donanım (≈60–120 $):** Arduino Nano, 30 cm lineer pot veya enkoder + ray, 2 titreşim motoru, mikro servo, hoparlör, 3D baskı kızak.

**Özgünlük taraması**
- **Bulunanlar:** AudioFunctions (İtalya, Milano Üniv.) yazılım tabanlı sonifikasyon; tablet üzerinde dokunarak keşif. Çeşitli yazılım grafik sonifikasyon araçları (ör. Desmos ses modu).
- **Fark:** **Fiziksel kızak + y'yi fiziksel olarak gösteren pim + dokunsal önemli nokta işaretleri** ile yazılım çözümlerine karşı kontrollü karşılaştırma.

**Riskler:** Görme engelli katılımcıya ulaşmak (dernek, okul iş birliği şart). Örneklem küçük kalabilir.

**Puan tahmini:** Özgünlük 6 · Yöntem 7 · Uygulanabilirlik 8 · Yaygın etki 6

---
---

# 4. ENERJİ VE ÇEVRE

## 4.1 Kömür sobası "üstten yakma" koçu — YENİ 🟡

**Bir cümle:** Sobanın baca borusuna takılan ucuz sıcaklık ve PM2.5 sensörü yakma aşamasını izliyor. Ev halkına doğru yakma tekniğini (üstten tutuşturma) ve hava klapesi ayarını öğretip her yakmanın kaç gram is ürettiğini gösteriyor.

**Sorun ve kimin sorunu**
- Kış aylarında Türkiye'nin birçok ilinde (Iğdır, Ankara'nın bazı ilçeleri, Erzurum, Kayseri...) hava kirliliğinin büyük kısmı evsel kömür yakmasından geliyor.
- Yakma tekniği büyük fark yaratıyor:
  - Mongolistan çalışmasında PM kütlesinin **%98'inden fazlası** yanmanın kömürün tutuştuğu **%20'lik** başlangıç ve yeniden yükleme döneminde çıkıyor.
  - Güney Afrika çalışmasında **üstten yakma (top-lit updraft)** PM10/PM2.5'i **%76–80** azaltıyor, CO'yu belirgin değiştirmiyor.
  - Hatta "Silver mini" adlı **küçük Türk tipi soba** için ABD Lawrence Berkeley Laboratuvarı'nın kullanım biçimine göre emisyon ölçen bir çalışması var.
- **Kimin sorunu:** Kömürle ısınan haneler (ev içi maruziyet), mahalle (dış hava), belediyeler (kirlilik eylem planları), çevre il müdürlükleri.

**Yöntem**
1. **Algılama:**
   - Baca borusu yüzey sıcaklığı: K tipi termokupl + MAX31855.
   - Oda içinde ve baca çıkışı yakınında PM2.5: Plantower PMS5003 veya Sensirion SPS30, nem düzeltmeli.
   - CO sensörü (güvenlik alarmı, elektrokimyasal).
   - Kapak açılma: manyetik switch → yükleme olayı tespiti.
2. **Faz tespiti:** Sıcaklık eğrisinin türeviyle tutuşma, alevli yanma, köz ve yeniden yükleme fazları otomatik ayrılır (gizli Markov modeli veya kural tabanlı durum makinesi).
3. **Koçluk:**
   - Yakmadan önce adım adım ekran/sesli rehber: "kömürü alta, çırayı üste koyun".
   - Tutuşma sırasında "hava klapesini tam açık tutun, 10 dk sonra yarıya alın".
   - Her yakma sonrası skor: tutuşma süresi ve tahmini PM.
4. **Emisyon tahmini:** Baca sıcaklığı + oda PM + yakma fazından **yakma başına göreli emisyon indeksi**. Mutlak emisyon değil, göreli karşılaştırma.

**Veri ve doğrulama**
- **Laboratuvar fazı:** Bir sobada (üniversite atölyesi veya bahçe) alttan ve üstten yakma tekrarlı denemeleri. Baca çıkışında referans olarak daha iyi bir PM cihazı (üniversitenin çevre mühendisliğinden ödünç gravimetrik veya kalibre optik cihaz).
- **Saha fazı:** 10–20 hane. **ABA deseni:**
  - 1. hafta: cihaz sessiz, sadece ölçüyor
  - 2–3. haftalar: koçluk açık
  - 4. hafta: koçluk kapalı, kalıcılık ölçülüyor
- **Metrikler:**
  - Yakma başına baca PM indeksi
  - Ev içi PM2.5 maruziyeti (µg/m³·saat)
  - Kömür tüketimi (kg/gün, tartı ile), çünkü verim artarsa tüketim düşer, bu da hane için para tasarrufu demek
- **İstatistik:** Karışık etkili model (hane rastgele etki).

**Donanım (≈80–160 $):** ESP32, MAX31855 + K termokupl, PMS5003/SPS30, MQ-7 veya elektrokimyasal CO sensörü, OLED veya küçük TFT, buzzer, kapı switch'i.

**Özgünlük taraması**
- **Bulunanlar:**
  - Üstten yakmanın emisyon etkisi (Güney Afrika, Mongolistan; bilinen bilgi).
  - **ABD patenti US12098846:** Katı yakıtlı sobada sensörlerle kullanıcıya yönlendirme. Kömür, tutuşma ve yeniden yükleme açıkça kapsamda. **En yakın iş.**
  - Odun sobası için otomatik hava kontrol prototipi.
  - LBNL Türk tipi soba emisyon çalışması.
  - **Kömüre ve üstten yakmaya özel bir koçluk cihazının hanelerde saha denemesi bulunamadı.**
- **Fark:** Türkiye'deki soba tiplerine ve kömür türüne (ithal/yerli linyit) uyarlanmış koçluk + **saha denemesiyle davranış değişikliği ve kalıcılık ölçümü**.
- **Zayıf nokta:** Patent konsepti genel olarak kapsıyor. Fark uygulama ve kanıtta.

**Riskler:** Sobada yüksek sıcaklık. Termokupl montajı güvenli olmalı. CO tehlikesi: cihaz bir **CO alarmının yerine geçmez**, bunu açıkça yazın ve evlere ayrıca sertifikalı CO alarmı verin. Hane katılımı (belediye/muhtar iş birliği).

**Etik:** İnsan katılımı ve ev içi ölçüm için bilgilendirilmiş onam ve sosyal/beşeri etik kurul (girişimsel değil).

**Puan tahmini:** Özgünlük 7 · Yöntem 8 · Uygulanabilirlik 8 · Yaygın etki 9

---

## 4.2 Çamaşır makinesi atık suyunda mikrofiber sensörü — 🟡

**Bir cümle:** Çamaşır makinesinin tahliye hortumuna takılan akış hücresinde Nile Red boyası ve mavi LED ile mikrofiberler floresan olarak görüntüleniyor ve her yıkamada kaç lif salındığı sayılıyor.

**Sorun ve kimin sorunu**
- Sentetik kumaşlar her yıkamada yüz binlerce mikrofiber salıyor. Bunlar arıtmadan kaçıp denize ulaşıyor.
- Hangi kumaşın, hangi programın daha fazla lif saldığını ev ölçeğinde ölçmenin ucuz yolu yok.
- **Kimin sorunu:** Çevre (deniz yaşamı), çamaşır makinesi ve filtre üreticileri, tüketiciler, belediye arıtma tesisleri.

**Yöntem**
1. **Örnekleme:** Tahliye suyundan peristaltik pompayla zamanla orantılı alt örnek (ör. her 10 s'de 5 ml).
2. **Boyama:** Nile Red (yağda/plastikte floresan veren boya), sabit konsantrasyonda otomatik dozlama, 5–10 dk inkübasyon.
3. **Görüntüleme:** 470 nm mavi LED uyarım + turuncu uzun geçiren filtre + Raspberry Pi HQ kamera + makro lens, akış hücresinden geçen suyu çeker.
4. **Görüntü işleme:** Arka plan çıkarma, eşikleme, bağlı bileşen analizi. Uzunluk/genişlik oranı > 3 olanlar "lif". Doğal lifler (pamuk) Nile Red ile zayıf boyanır; parlaklık eşiği ile ayırt etme denenir.
5. **Çıktı:** Yıkama başına lif sayısı, uzunluk dağılımı, program/kumaş karşılaştırması.

**Doğrulama**
- **Referans:** Aynı yıkama suyunun bir kısmı laboratuvarda filtreden geçirilip mikroskop altında elle sayılır (altın standart).
- **Metrikler:** Cihaz–elle sayım uyumu (Bland-Altman, log ölçekte). Yanlış pozitif: deterjan kalıntısı ve yağ damlası da boyanır.
- **Deney:** 3 kumaş (polyester polar, akrilik, pamuk) × 3 program (30°/hızlı, 40°/normal, 60°) × 3 tekrar.

**Donanım (≈150–300 $):** Raspberry Pi 4 + HQ kamera + makro lens, 470 nm LED + filtre, akış hücresi (3D baskı + lam), peristaltik pompa, Nile Red (laboratuvardan).

**Özgünlük taraması**
- **Bulunanlar:** Torino Politeknik çamaşır suyunda floresan yöntemi; ucuz Nile Red görüntüleme cihazları (laboratuvar örnekleri için).
- **Fark:** Makine **çıkışına takılan, sürekli/otomatik** ölçüm. Laboratuvar yöntemi ev ölçeğine taşınıyor.

**Riskler:** Deterjan ve yağ yanlış pozitif yapar. Nile Red çözücüsü (aseton/metanol) güvenli kullanım gerektirir. Kimya bölümü desteği şart.

**Puan tahmini:** Özgünlük 6 · Yöntem 7 · Uygulanabilirlik 5 · Yaygın etki 7

---

## 4.3 Güneş enerjili su ısıtıcısında (termosifon) verim ve arıza izleme — YENİ 🟡

**Bir cümle:** Çatıdaki güneş enerjili su ısıtıcısına takılan birkaç sıcaklık sensörü ve ışınım sensörü, sistemin hava durumuna göre "ne kadar ısıtması gerektiğini" hesaplıyor. Gerçek ısıtma bundan düşükse kireçlenme, hava kilidi, kırık vakum tüp veya kirli cam gibi arızaları tahmin edip ev sahibine bildiriyor.

**Sorun ve kimin sorunu**
- Türkiye güneşli su ısıtıcısı kullanımında dünyada ilk sıralarda. Özellikle Akdeniz, Ege ve Güneydoğu'da çatıların çoğunda var.
- Bu sistemler arızalandığında ev sahibi fark etmiyor, çünkü elektrikli rezistans devreye girip açığı kapatıyor. Yani arıza **sessizce elektrik faturasına dönüşüyor**.
- Tipik arızalar: kireçlenme, kollektörde hava kilidi, vakum tüp kırılması, cam kirlenmesi, gölgelenme, depo yalıtım bozulması, rezistans termostat arızası.
- **Kimin sorunu:** Ev sahipleri (fatura), kurulum/bakım firmaları, enerji verimliliği politikası.

**Yöntem**
1. **Sensörler:**
   - DS18B20 su geçirmez prob: kollektör çıkışı, kollektör girişi (soğuk su), depo üst ve depo alt, dış hava.
   - Işınım: kalibre edilmiş küçük bir fotovoltaik hücrenin kısa devre akımı (ucuz piranometre yöntemi).
   - Opsiyonel: sıcak su kullanımını anlamak için çıkış hattına ucuz akış sensörü (YF-S201).
2. **Fiziksel model:** Hottel-Whillier-Bliss kollektör denklemi: `Q = A·[FR(τα)·G − FR·UL·(Tin − Ta)]`
   - Termosifon akışı ölçülmediği için **depoyu kalorimetre olarak** kullanma (NREL yaklaşımı): Günlük depo enerji kazancı `= m·c·ΔT_depo + kullanılan sıcak su enerjisi`.
3. **Beklenen–gerçek karşılaştırma:** İlk 2–4 hafta "sağlıklı" dönemde model parametreleri (FR(τα), FR·UL) en küçük kareler ile kalibre edilir. Sonra her gün `verim oranı = gerçek / beklenen` hesaplanır.
4. **Arıza imzaları:**
   - Gece kollektör çıkışının depo üstünden soğuk olması ve depo üstünün hızlı soğuması → ters termosifon / çek valf arızası.
   - Gün ortası kollektör çıkışı aşırı sıcak, depo ısınmıyor → hava kilidi / akış yok.
   - Verim oranının haftalarca yavaş düşmesi → kirlenme veya kireçlenme.
   - Ani düşüş → tüp kırılması.
   - Kural tabanlı sınıflandırıcı + karar ağacı.
5. **Çıktı:** Haftalık rapor: "Bu hafta güneşten X kWh aldınız, beklenen Y kWh. Olası neden: kollektör camı kirli. Tahmini ek elektrik maliyeti Z TL."

**Veri ve doğrulama**
- 3–5 farklı evde 2–3 ay kayıt.
- **Kontrollü arıza enjeksiyonu** (ev sahibi izniyle, geri alınabilir):
  - Cama yarı saydam örtü (kirlenme simülasyonu)
  - Bir tüpü örtme (tüp kaybı simülasyonu)
  - Gölgelik
- **Metrikler:** Arıza tespit duyarlılığı, tespit gecikmesi (gün), yanlış alarm (ay başına). Model enerji tahmininin hatası (CV-RMSE).
- **Ekonomik analiz:** Arıza başına yıllık ek elektrik maliyeti ve cihazın geri ödeme süresi.

**Donanım (≈50–100 $):** ESP32, 5–6 adet DS18B20 prob, küçük PV hücresi + şönt direnç (ışınım), YF-S201 akış sensörü, IP65 kutu, güneş paneli veya şebeke adaptörü.

**Özgünlük taraması**
- **Bulunanlar:**
  - Malta Üniversitesi yüksek lisans tezi: termosifonda denenmiş ucuz termal enerji sayacı.
  - NREL: depo sıcaklığından performans tahmini.
  - Yapay sinir ağıyla arıza tespiti (UNM doktora tezi, simülasyon verisiyle).
  - 2025 arXiv olasılıksal anomali tespiti (PaSTS veri seti).
  - IEA SHC Task 69: termosifon arıza türleri raporu.
  - Eski patentler.
- **Fark:**
  1. **Ucuz retrofit** (mevcut sisteme sonradan takılan) donanım.
  2. Fiziksel model + arıza imzası kurallarıyla **neden tahmini**.
  3. **Kontrollü arıza enjeksiyonuyla sahada doğrulama**.
  4. Türkiye'deki yaygın sistem tipine (açık devre termosifon, vakum tüplü/düz) odaklanma.
  5. TL cinsinden raporlama.
- **Zayıf nokta:** Bileşenlerin hepsi literatürde ayrı ayrı var. Fark entegrasyon ve saha kanıtı.

**Riskler:** Çatıya çıkma güvenliği (iş güvenliği, ev sahibi ve profesyonel kurulumcu ile). Sensörün boruya ısıl teması (macun + yalıtım). Kış aylarında güneş az, deney dönemini bahar/yaza denk getirin.

**Puan tahmini:** Özgünlük 6 · Yöntem 8 · Uygulanabilirlik 9 · Yaygın etki 8

---
---

# 5. GIDA VE TARIM

## 5.1 Fındık kurutmada aflatoksin riski izleme — 🟡

**Bir cümle:** Harman yerinde (fındık serilen beton zemin) fındığın üstündeki hava, toprak/zemin nemi ve yağış izleniyor. Riskli koşullarda çiftçiye "fındığı topla/çevir" uyarısı veriliyor, kurutma sonunda 365 nm UV ışık altında parlayan şüpheli taneler kamerayla sayılıyor.

**Sorun ve kimin sorunu**
- Fındık Türkiye'nin en önemli ihraç tarım ürünlerinden biri. Aflatoksin limit aşımı yüzünden AB'den iade (RASFF bildirimleri) ciddi kayıp.
- Aflatoksin oluşumunda **kurutma aşaması belirleyici**. Bir 2026 Azerbaycan fındık çalışması gölgede, yığın halinde ve tekrar ıslanarak kurutmanın en önemli risk faktörü olduğunu buldu.
- **Kimin sorunu:** Fındık üreticileri (çoğunlukla küçük aile işletmeleri, Karadeniz), tüccar ve ihracatçılar, TMO, tüketici sağlığı.

**Yöntem**
1. **Kurutma izleme:**
   - Harmana konan düğümde hava sıcaklığı/nem (SHT31) ve fındık tabakası içine gömülü bir nem/sıcaklık probu.
   - Yağmur sensörü.
   - MGM tahmini (internet varsa).
2. **Risk modeli:** Aspergillus büyümesi için literatürdeki sıcaklık–su aktivitesi sınırları + "kurumadan geçen süre" (saat × aw > 0,8 gibi birikimli maruziyet). Çiftçiye SMS: "Yarın yağmur bekleniyor, fındığı akşam toplayın" ve "Fındık 3 gündür kurumadı, çevirin".
3. **UV tarama (kurutma sonrası):**
   - Karanlık kutuda 365 nm UV LED + kamera.
   - Kırık/kabuksuz örnek tanelerde parlak yeşil-sarı floresan (BGYF) noktalarını sayan görüntü işleme.
   - **Uyarı:** BGYF aflatoksinin kendisi değil; kojik asit belirtisi olabilir. Mükemmel gösterge değil, **tarama** amaçlı.

**Veri ve doğrulama**
- 5–10 üreticinin harmanında bir sezon (Ağustos–Eylül) kayıt.
- **Altın standart:** Her parti için laboratuvar aflatoksin analizi (HPLC veya ELISA). Ziraat fakültesi/gıda kontrol laboratuvarı iş birliği; maliyet analiz başına önemli olabilir, örnek sayısını bütçeye göre planlayın.
- **Metrikler:**
  - Risk skoru ile ölçülen aflatoksin arasında sıra korelasyonu (Spearman)
  - UV tarama için limit aşımı (ör. 5 µg/kg) tespitinde duyarlılık/özgüllük

**Donanım (≈100–200 $):** ESP32 + SHT31 + yağmur sensörü + GSM (SIM800) + güneş paneli; UV kutusu: Raspberry Pi + kamera + 365 nm LED + kapalı kutu.

**Özgünlük taraması**
- **Bulunanlar:**
  - Kuru incir için sanayi tipi UV ayıklama (Çukurova, Özlüoymak 2014; %98 başarı).
  - Mısır için ucuz UV cihazı.
  - Antep fıstığında BGYF ile tarama.
  - Fındık kabuğundan karbon kuantum noktası ile laboratuvar sensörü (2024).
  - 2026 güncelleme aramasında da **fındık çiftçisi için sahada doğrulanmış, ucuz UV kiti ve kurutma izleme sistemi bulunamadı**.
- **Fark:** **Fındık + kurutma aşamasında çiftçi ölçeğinde önleyici izleme + basit UV tarama** birleşimi.

**Riskler:**
- Laboratuvar analizi pahalı.
- Sezon kısa (tek sezonda veri toplanmalı, kaçarsa bir yıl bekleme).
- UV LED göz güvenliği (kapalı kutu şart).

**Puan tahmini:** Özgünlük 7 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 8

---

## 5.2 Yaş çay yaprağı kalite puanı — 🟡 (zayıf)

**Bir cümle:** Çay alım noktasında bir avuç yaş yaprak ışık kutusuna konuyor. Görüntü işleme filiz oranını (iki yaprak bir tomurcuk) ve ezilme/kartlaşma oranını ölçüp nesnel bir kalite puanı veriyor.

**Sorun ve kimin sorunu:** Alım noktalarında "kalitesiz yaprak" kesintileri üretici ile alıcı arasında anlaşmazlık yaratıyor. Değerlendirme göz kararı. **Kimin sorunu:** Rize, Trabzon, Artvin'deki çay üreticileri, ÇAYKUR ve özel fabrikalar.

**Yöntem**
1. Standart ışık kutusu (D65 LED, sabit mesafe) + Raspberry Pi kamera.
2. **Nesne tespiti/segmentasyon:** YOLOv8n-seg ile her sürgünü bulma. Sınıflar: 1 tomurcuk + 2 yaprak (ideal), 3+ yaprak (kart), ezik/yırtık, sap, yabancı madde.
3. **Puan:** Kütleye göre ağırlıklı oran. Kütle görüntü alanından tahmin edilir; örneklerde terazi ile kalibre edilir.
4. Edge TPU (Coral) veya sadece Pi 5 CPU ile çıkarım.

**Veri ve doğrulama**
- 2–3 alım noktasında sezon içinde 1000+ görüntü. Etiketleme: deneyimli eksper + elle ayıklayıp tartma (altın standart).
- **Metrikler:** mAP (tespit). Cihaz puanı ile elle ayıklama oranı arasında ICC. Eksperler arası uyum ile karşılaştırma (cihaz eksperler kadar tutarlı mı?).

**Donanım (≈100–180 $):** Raspberry Pi 5, kamera modülü 3, LED ışık kutusu, opsiyonel Coral USB.

**Özgünlük taraması**
- **Bulunanlar:** Çin'de YOLO ile yaş çay yaprağı sınıflandırma ve filiz tespiti üzerine **çok sayıda** makale (Scientific Reports 2024 vb.).
- **Fark:** Sadece "Türkiye/ÇAYKUR alım noktası uygulaması" ve eksper uyumu karşılaştırması. **Jüri bunu "var olanın uygulaması" olarak görebilir.**
- **Öneri:** Bu proje seçilecekse özgünlük için ek bir boyut gerekir: ör. yaprağın **solma süresi/su kaybını** (hasattan geçen süre) NIR ile tahmin etme.

**Puan tahmini:** Özgünlük 4 · Yöntem 7 · Uygulanabilirlik 7 · Yaygın etki 6

---

## 5.3 Küçükbaş geviş sesi tasması (TinyML) — 🟢

> Ayrıntılı dosya: `02-kucukbas-gevis-tasmasi.md` (PDM kayıt kodu, öznitelik çıkarımı, LoRa paketi, uyarı algoritması, K1–K12 senaryoları, 13 soru).

**Bir cümle:** Koyun/keçi tasmasındaki mikrofon ve ivmeölçer geviş getirme süresini cihaz üstünde (TinyML) hesaplıyor. Günlük özetler LoRa ile çobanın telefonuna gidiyor, geviş süresi düşen hayvan hastalık belirtisi göstermeden işaretleniyor.

**Sorun ve kimin sorunu**
- Türkiye'de ~46,7 milyon koyun ve ~11,2 milyon keçi var (TÜİK, 31.12.2025).
- Hastalık ve doğum öncesi dönemde geviş süresi düşer. Bu, klinik belirtilerden önce gelen bir işaret. Büyükbaş için ticari tasmalar var, küçükbaş için yok.
- **Kimin sorunu:** Küçükbaş yetiştiricileri, veteriner hekimler, merada çalışan çobanlar.

**Yöntem (özet)**
1. Nano 33 BLE Sense Rev2 dahili PDM mikrofon (veya boyuna temas eden piezo), 16 kHz → 8 kHz alt örnekleme.
2. Çiğneme tespiti: zarf otokorelasyonu, 0,4–1,2 s gecikmede tepe = dakikada 50–150 çiğneme (koyunda samanla 83–99/dk).
3. IMU ile baş pozisyonu (otlama: baş aşağı; geviş: baş yukarı ve sabit).
4. TinyML sınıflandırıcı (Edge Impulse): geviş / otlama / dinlenme / diğer. 1 dakikalık etiketler.
5. LoRa EU868 (%1 görev döngüsü) ile 8 baytlık saatlik özet.
6. **Uyarı:** Hayvanın 7 günlük kayan ortalamasına göre z < −2 ve %25'ten fazla düşüş. Sürü medyanıyla normalize edilir (hava, yem değişikliği etkisi elenir).

**Doğrulama:** Video gözlemiyle etiket (iki gözlemci, Cohen's kappa). Cihaz–video uyumu: dakika bazında doğruluk ve günlük geviş süresinde Bland-Altman.

**Özgünlük taraması:**
- 2023 sistematik derleme: "Koyun için özel tasarlanmış ticari sensör yok."
- 2026 güncelleme aramasında da akustik + TinyML koyun tasması bulunamadı. En yakın işler:
  - Ses yerine ivmeölçer kullanan koyun tasmaları (2018).
  - Büyükbaş için akustik cihaz (Northwestern 2026).
  - Akustik içermeyen genel ruminant tasması (CABRA 2026).
- 🟢 korunuyor.

**Etik:** Hayvan deneyleri yerel etik kurulu (HADYEK). Girişimsel olmayan gözlem olsa da çoğu üniversitede başvuru gerekir.

**Puan tahmini:** Özgünlük 9 · Yöntem 8 · Uygulanabilirlik 6 · Yaygın etki 8

---
---

# 6. MAKİNE İMALATI VE OTOMOTİV

## 6.1 Ultrasonik basınçlı hava kaçağı dedektörü + TL kaybı — 🟡

**Bir cümle:** Elde taşınan ucuz bir dedektör kaçaktan çıkan 40 kHz sesi duyulabilir sese çevirip yerini buluyor, kaçağın büyüklüğünü ses şiddetinden tahmin edip yıllık enerji kaybını TL olarak gösteriyor ve kaçak haritası çıkarıyor.

**Sorun ve kimin sorunu**
- Basınçlı hava fabrikalarda pahalı bir enerji. Sistemlerde kaçak oranı tipik olarak %20–30.
- Ticari ultrasonik dedektörler binlerce dolar. KOBİ'ler almıyor.
- **Kimin sorunu:** KOBİ fabrikaları (OSB'ler), enerji yöneticileri, bakım ekipleri.

**Yöntem**
1. 40 kHz ultrasonik alıcı (MA40S4R) + parabolik veya konik yönlendirici, düşük gürültülü önyükselteç.
2. **Heterodin:** 38 kHz yerel osilatörle çarpma → 2 kHz duyulabilir ses (kulaklık). Ayrıca dijital olarak RMS seviyesi.
3. **Kaçak büyüklüğü tahmini:**
   - Laboratuvar kalibrasyonu: bilinen çaplarda (0,5/1/2/3 mm) deliklerden, bilinen basınçta (4/6/8 bar) ses seviyesi ile mesafe-düzeltmeli ölçüm.
   - Kütle akışı ise **tıkanmış akış denkleminden** hesaplanır: `ṁ = Cd·A·P0·√(k/(R·T0))·(2/(k+1))^((k+1)/(2(k−1)))`.
   - Ses seviyesi (dB) → delik çapı → debi için regresyon modeli.
4. **Enerji ve TL:**
   - Kaçak debisi × kompresörün özgül gücü (kW/(m³/dk), ölçülerek veya etiketten) × çalışma saati × elektrik birim fiyatı.
5. **Harita:** Kaçak konumu telefonla fotoğraflanıp etiketlenir ve tesis planına işlenir. "En pahalı 10 kaçak" listesi çıkar.

**Doğrulama**
- Laboratuvarda bilinen kaçaklarla debi tahmini hatası (%).
- Sahada (bir KOBİ ile) ticari dedektörle (ödünç) aynı hat taraması: bulunan kaçak sayısı uyumu.
- Kompresör enerjisini kaçak tamiri öncesi/sonrası ölçme (pens ampermetre). Gerçek tasarruf ile tahmin edilen tasarrufun karşılaştırılması **en güçlü kanıt**.

**Donanım (≈60–120 $):** Arduino/ESP32 veya Teensy, MA40S4R, op-amp önyükselteç, analog çarpıcı (NE602) veya dijital heterodin, kulaklık, OLED, 3D baskı huni.

**Özgünlük taraması**
- **Bulunanlar:** 2025 arXiv: Arduino Nano 33 ile ucuz kaçak dedektörü. Ticari cihazların bazıları kaçak maliyeti hesaplama özelliğine sahip (pahalı segment).
- **Fark:** Ucuz cihazda **kalibre debi tahmini + TL + kaçak haritası + tamir öncesi/sonrası gerçek enerji tasarrufu kanıtı**.

**Puan tahmini:** Özgünlük 5 · Yöntem 8 · Uygulanabilirlik 9 · Yaygın etki 7

---

## 6.2 3D yazıcıda motor akımından hata tespiti — 🟡

**Bir cümle:** Kamera kullanmadan, step motor sürücülerinin akım imzasından katman kayması, nozül tıkanması ve filament bitmesini baskı sırasında tespit edip baskıyı durduran bir eklenti.

**Sorun ve kimin sorunu:** Uzun baskılar (10+ saat) hatayla devam edince filament ve zaman boşa gidiyor. Kamera tabanlı çözümler ışığa ve açıya duyarlı, bulut gerektiriyor. **Kimin sorunu:** Maker'lar, okul laboratuvarları, küçük üretim atölyeleri (baskı çiftlikleri).

**Yöntem**
1. Her motor fazına (X, Y, Z, E) hall akım sensörü (ACS712/INA240) veya TMC2209 sürücünün **StallGuard (SG_RESULT)** değerinin UART'tan okunması. İkincisi ek sensörsüz, daha şık.
2. G-code ile senkronizasyon: OctoPrint/Klipper'dan o an yürütülen komut. Beklenen hareket bilinirse beklenen yük modellenir.
3. **Hata imzaları:**
   - E motorunda tıkanma → yük artışı, sonra adım kaybı.
   - Filament bitişi → E yükü ani düşüş.
   - Katman kayması → X/Y'de StallGuard ani tepe.
4. **Model:** Hareket segmenti başına öznitelikler (ortalama yük, tepe, varyans) → Isolation Forest (anomali) + bilinen hatalar için Random Forest.

**Doğrulama:** Kontrollü hata enjeksiyonu:
- Filamenti kesme
- Nozülü kısmen tıkama (soğuk çekme ile)
- Kayış gevşetme
- Baskıya fiziksel engel

Metrikler: tespit gecikmesi (s), duyarlılık, 10 saatlik normal baskıda yanlış alarm.

**Donanım (≈60–120 $):** TMC2209 sürücülü bir yazıcı (çoğu modern yazıcıda var), Raspberry Pi + Klipper, opsiyonel INA240 akım sensörleri.

**Özgünlük taraması**
- **Bulunanlar:** Besleme motoru akımından tıkanma tespiti patenti. 3D yazıcı izleme derlemesi (arXiv 2026). Klipper'da StallGuard ile "sensorless homing" yaygın.
- **Fark:** **Çok eksenli akım/StallGuard + G-code bağlamıyla** birden fazla hata türünün birlikte tespiti.

**Puan tahmini:** Özgünlük 5 · Yöntem 7 · Uygulanabilirlik 9 · Yaygın etki 5

---

## 6.3 Kaynak eğitiminde ark sesi + akım ile dikiş kalitesi geri bildirimi — 🟢

> Ayrıntılı dosya: `04-kaynak-egitim-geri-bildirim.md` (ESP32 zamanlayıcı kodu, akım ve ses öznitelikleri, etiketleme stratejisi, kör randomize öğrenme deneyi, W1–W11 senaryoları, 12 soru).

**Bir cümle:** Çırak veya meslek lisesi öğrencisi örtülü elektrot (SMAW) kaynağı yaparken, pens akım sensörü ve mikrofon ark boyunun ve hızının doğru olup olmadığını anlık olarak (kaynak maskesindeki LED veya kulaklıkla) bildiriyor.

**Sorun ve kimin sorunu:** Kaynak eğitimi usta–çırak ilişkisine dayalı. Öğretmen aynı anda tek öğrenciyi izleyebiliyor. Maske içindeki öğrenci ark boyunu göremiyor. **Kimin sorunu:** Mesleki ve Teknik Anadolu Liseleri, MEB, sanayi, kaynakçı açığı.

**Yöntem (özet)**
1. Split-core Hall akım sensörü: kaynak kablosuna **galvanik temas yok**, izolasyon ESP-NOW kablosuz ile.
2. Gerilim (opsiyonel, izolasyonlu) ve mikrofon. Ark gerilimi IEC 60974-1 ilişkisi U₂ = 20 + 0,04·I₂ ile uyumlu mu?
3. **Öznitelikler:** Akım ortalaması/varyansı, kısa devre sayısı/sn, ses enerjisi bantları, çatırtı ritmi.
4. Kural tabanlı ve küçük sınıflandırıcı ile ark uzun/kısa/kararsız.
5. Dikiş kalitesi etiketi: **ISO 5817** kusur seviyelerine göre usta değerlendirmesi ve kesit/gözle muayene.

**Doğrulama:** Randomize, kör değerlendirmeli öğrenme deneyi (geri bildirimli / geri bildirimsiz grup), ISO 5817 puanı ve SUS.

**Özgünlük taraması:** Sanayi robotlarında ses ile kalite sınıflandırma var (MDPI 2026). Kaynakçı izleme patentleri sadece akım/gerilim kullanıyor. **Ses + akımı birlikte kullanan, ucuz, çırak eğitimine yönelik sistem bulunamadı.** 🟢

**Puan tahmini:** Özgünlük 8 · Yöntem 8 · Uygulanabilirlik 7 · Yaygın etki 8

---
---

# 7. SAĞLIK

## 7.1 Diyaliz sonrası eve dönüşte araçta hasta izleme — 🟢

> Ayrıntılı dosya: `01-diyaliz-donus-izleme.md` (devir bölümü, kod iskeletleri, protokoller, istatistik, bütçe, D1–D12 senaryoları, S1–S15 soru bankası, jüri provası 1. tur).

**Bir cümle:** Hemodiyaliz sonrası servisle eve dönen hastaları bileklik (PPG + IMU) ve araçtaki Raspberry Pi ile yol boyunca izleyip tansiyon düşmesine eşlik eden belirtiler görülürse hasta, şoför ve koordinatörü kademeli uyaran sistem.

**Sorun ve kimin sorunu:** Seans sonrası tansiyon düşmesi riski var, ama merkezden eve kadar kimse hastayı izlemiyor. Serviste 4–6 hasta var, şoför araç kullanıyor. **Kimin sorunu:** Hastalar, şoför/koordinatör, hasta yakınları, diyaliz merkezi/belediye.

**Yöntem (özet)**
- 0,5–5 Hz bant geçiren filtre ve tepe tespiti.
- 30 s pencerelerde kalp hızı, HRV (RMSSD) ve perfüzyon indeksi.
- Bilek IMU'su referanslı NLMS adaptif filtre. Araç IMU'su gürültü kaynağını ayırır, sinyal kalite indeksi düşük pencerelerde karar verilmez.
- Kişisel taban çizgisi. Kural tabanlı skor ile lojistik regresyon karşılaştırılır.
- 3 seviyeli uyarı.
- **Tansiyon ölçmüyoruz.**

**Doğrulama:**
- Altın standart: KDOQI tanımı (sistolikte ≥20 mmHg veya ortalama arter basıncında ≥10 mmHg düşüş + semptom).
- ROC ve kişi bazlı çapraz doğrulama (LOSO).
- Aşamalar: 0 (takım üyeleri, araçta) → A (sağlıklı gönüllüler) → B (hastalar, sadece kayıt, etik kurul onaylı).

**Özgünlük taraması:** Diyaliz **sırasında** giyilebilir PPG çalışmaları var (MDPI 2024, NCT04680039). **Seans sonrası araçta çok hastalı izleme bulunamadı.** 🟢

**Durum:** Fikir ve tasarım aşaması. Kod iskeletleri var ama donanımda test edilmedi. Donanım ve veri yok. Ulaşım uygulaması çalışıyor.

**Puan tahmini:** Özgünlük 9 · Yöntem 8 · Uygulanabilirlik 6 · Yaygın etki 9

---

## 7.2 Evde tüple beslenen hastada yatak başı açısı uyum sistemi — YENİ 🟡

**Bir cümle:** Evde PEG/nazogastrik tüple beslenen yatağa bağımlı hastanın yatağına ve beslenme pompasına takılan basit bir sistem. Beslenme sırasında ve sonrasındaki 30–60 dakikada hastanın üst gövdesinin 30–45° yukarıda kalıp kalmadığını ölçüyor, açı düşerse bakım verene uyarı veriyor ve aspirasyon riskini azaltmayı amaçlıyor.

**Sorun ve kimin sorunu**
- Tüple beslenen hastalarda **aspirasyon pnömonisi** başlıca ölüm nedenlerinden.
- Beslenme sırasında ve sonrasında başın en az 30° (tercihen 30–45°) yükseltilmesi öneriliyor. Bir çalışmada 45° yarı oturur pozisyon, sırtüstüne göre pnömoniyi %75 azaltmış (patentte alıntılanan 2005 çalışması).
- Yoğun bakımda bile uyum %5–58 arası. Hastalar zamanla aşağı kayıyor; yatak başı 30°'de olsa bile gövde açısı düşüyor.
- **Evde** durum daha kötü: Bakım veren aile üyesi eğitimsiz ve yorgun, gece beslemelerinde açı kontrol edilmiyor.
- **Kimin sorunu:** Yatağa bağımlı hastalar (inme, ALS, ileri demans, ağır serebral palsi), aile bakım verenler, evde sağlık hizmetleri ekipleri, hastaneler (tekrar yatış).

**Yöntem**
1. **İki IMU:**
   - Yatak başı bölümüne bir IMU: yatağın açısı.
   - **Hastanın göğüs kemiğine** (sternum) yumuşak bir yama/kayış ile ikinci IMU: gerçek gövde açısı.
   - Asıl yenilik ikincisi, çünkü yatak açısı ile hastanın gövde açısı arasındaki fark kayma (sliding down) olarak ölçülür.
2. **Beslenme durumu:**
   - Beslenme pompasının çalışıp çalışmadığı: pompanın adaptör kablosuna takılan akım sensörü (pompaya müdahale yok) veya titreşim sensörü.
   - Bolus (enjektörle) beslemede bakım verenin bastığı "besleme başladı" butonu.
3. **Kural:** Besleme sırasında ve bitiminden sonra 30 dk (klinik ekibin belirleyeceği süre) gövde açısı < 30° ise ve bu durum > 2 dk sürüyorsa:
   - 1. seviye: yataktaki LED ve bip
   - 2. seviye: bakım verenin telefonuna bildirim
   - **Sistem pompayı durdurmaz.** Medikal cihaza müdahale yasal ve güvenlik riski taşır.
4. **Günlük rapor:** Besleme süresinin yüzde kaçında açı hedefte, kayma olay sayısı, gece/gündüz farkı. Evde sağlık hemşiresine haftalık özet.

**Veri ve doğrulama**
- **Teknik doğrulama:** Gövde IMU'sunun açısı ile gonyometre/eğimölçer referansı. Hedef hata < 3°. Farklı yatak tiplerinde (havalı yatak, standart hasta yatağı).
- **Fizibilite çalışması (etik kurul onaylı):** Evde sağlık hizmetleri biriminin takip ettiği 10–20 hasta. 2 hafta sessiz ölçüm (temel uyum), sonra 2 hafta uyarı açık.
- **Birincil metrik:** Besleme dönemlerinde açının hedefte geçtiği sürenin yüzdesi. Hasta içi karşılaştırma (Wilcoxon).
- **İkincil:**
  - Bakım veren yükü (Zarit Bakım Yükü Ölçeği kısa form)
  - Yanlış alarm oranı
  - Kullanılabilirlik (SUS)
- **Klinik sonuç (pnömoni)** küçük örneklemle **ölçülemez**. Bunu açıkça "gelecek çalışma" olarak yazın.

**Donanım (≈50–100 $):** 2 × ESP32-C3 + MPU-6050/ICM-42688 (biri pille, sternum için küçük ve yumuşak kılıflı), pompa için akım veya titreşim sensörü, buzzer/LED, Wi-Fi bildirim (veya BLE + bakım verenin telefonu).

**Özgünlük taraması**
- **Bulunanlar:**
  - Yatak başı açısı alarm patentleri (iki eksen eğimölçer, US8519852).
  - Hastane yataklarında yerleşik açı göstergeleri.
  - Hasta yatarken açı eşiğin altına düşerse beslemeyi durduran pompa patentleri (2008, 2011 başvuruları).
- Bunlar **hastane yatağı veya pompa içinde** çözümler. **Evde, gerçek gövde açısını (yatak değil hasta) ölçen, bakım verene yönelik retrofit bir sistemin saha çalışması bulunamadı.**
- **Fark:**
  1. Yatak açısı yerine **hastanın gövde açısı ve kayma**.
  2. **Ev ortamı ve aile bakım veren**.
  3. Medikal cihaza dokunmayan retrofit.
- **Zayıf nokta:** Sternuma takılan sensör uzun süreli yatan hastada cilt sorunu yapabilir. Çözüm: yumuşak kılıf, yapışkansız kayış, günlük cilt kontrolü ve protokolde açıkça yazmak.

**Etik:** İnsan katılımlı, kırılgan hasta grubu (çoğu onam veremez → yasal temsilci onamı). Klinik araştırmalar etik kurulu gerekebilir. **Danışmanla erken konuşun.** Sistem tıbbi cihaz iddiası taşımamalı: "bakım verene hatırlatıcı" olarak konumlanmalı.

**Puan tahmini:** Özgünlük 7 · Yöntem 7 · Uygulanabilirlik 7 · Yaygın etki 8

---

## 7.3 İnsülin kalemi sıcaklık maruziyeti ve etki kaybı tahmini — 🟡

**Bir cümle:** İnsülin kaleminin kapağına takılan küçük bir sensör kalemin maruz kaldığı sıcaklığı sürekli kaydediyor. Yazın arabada kalma gibi maruziyetlerden sonra ilacın tahmini etki kaybını hesaplayıp kullanıcıya "bu kalemi değiştirmeniz önerilir" diyor.

**Sorun ve kimin sorunu**
- İnsülin ısıya duyarlı. Açılmış kalem genellikle 30°C'ye kadar 4 hafta dayanıklı (ürüne göre değişir). Yazın araçta 60°C'yi geçen sıcaklıklar bozulmaya yol açabilir. Hasta bunu göremez, sadece kan şekeri açıklanamayan biçimde yükselir.
- **Kimin sorunu:** İnsülin kullanan diyabetliler (Tip 1 ve ileri Tip 2), çocuk diyabetlilerin aileleri, sıcak iklimde yaşayanlar, hacılar/seyahat edenler.

**Yöntem**
1. **Kayıt:** Kapakta TMP117 (±0,1°C) veya NTC + ATtiny/nRF52. Dakikada 1 ölçüm, BLE ile telefona.
2. **Bozunma modeli:** Arrhenius tabanlı birikimli bozunma: `k(T) = A·exp(−Ea/(R·T))`, kalan etkinlik `= exp(−∫k(T)dt)`. Parametreler literatürdeki hızlandırılmış yaşlandırma çalışmalarından alınır (insülin analoglarının farklı sıcaklıklarda etkinlik kaybı ölçümleri).
3. **Ortalama Kinetik Sıcaklık (MKT):** İlaç saklamada kullanılan standart ölçü (USP <1079>), değişken sıcaklığın eşdeğer sabit sıcaklığı. Eşik aşılırsa uyarı.
4. **Kullanıcı arayüzü:** "Kalem 3 saat 45°C üstünde kaldı. Tahmini etkinlik ~%9x. Şekeriniz beklenmedik yüksekse kalemi değiştirin." **Tıbbi karar değil, uyarı.**

**Doğrulama**
- **En güçlü versiyon:** Eczacılık fakültesiyle iş birliği. Süresi dolmuş/atılacak insülin örnekleri farklı sıcaklık profillerine maruz bırakılıp **HPLC ile kalan insülin** ölçülür. Model tahmini ile karşılaştırılır.
- Bu yapılamazsa: Sadece sensör doğruluğu (kalibre termometreye karşı) ve literatür verisiyle modelin geriye dönük doğrulaması. **Bu daha zayıf olur.**
- Kapağın kalem içindeki gerçek sıvı sıcaklığını ne kadar gecikmeyle izlediği: termal zaman sabiti ölçümü.

**Donanım (≈40–90 $):** nRF52832 modülü veya Seeed XIAO nRF52840, TMP117, CR2032, 3D baskı kapak.

**Özgünlük taraması**
- **Bulunanlar:** Sıcaklık sensörlü kalem kapağı birçok patentte var (US12208251 vb.). Ticari ürünler sıcaklığı gösteriyor veya eşik alarmı veriyor.
- **Fark:** Sıcaklık geçmişinden **etki kaybı tahmini yapan ve HPLC ile doğrulanmış model**. Bu kısım boş. HPLC iş birliği olmazsa özgünlük zayıflar.

**Puan tahmini:** Özgünlük 6 (HPLC ile 8) · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 7

---
---

# 8. SAVUNMA, UZAY VE HAVACILIK

> **Not:** Bu alan Arduino/Raspberry Pi ölçeğinde en doygun alan. İlk listedeki 2 proje (GPS karıştırma, müon ağı) zaten yapılmış çıktı. Aşağıdaki iki yeni proje "sivil savunma / afet" ve "havacılık güvenliği" tarafına kaydırıldı. Başvuruda alan seçiminde danışmanla görüşün; 8.1 "Akıllı Şehirler" altında da sunulabilir.

## 8.1 Enkaz altı vuruş sesinin yerini bulan ucuz jeofon dizisi — YENİ 🟡

**Bir cümle:** Enkazın üstüne yerleştirilen 4–6 ucuz jeofon, enkaz altındaki kişinin duvara vurmasıyla oluşan titreşimi algılıyor, varış zamanı farklarından kaynağın yerini kestiriyor ve kurtarma ekibine tabletten "en güçlü sinyal bu noktanın 2 m kuzeyinde" diye gösteriyor.

**Sorun ve kimin sorunu**
- 6 Şubat 2023 depremlerinde binlerce bina aynı anda çöktü. Profesyonel akustik/sismik dinleme cihazları (Delsar vb.) pahalı ve sayıları kısıtlıydı. Gönüllü ekiplerin ve mahalle düzeyinde müdahalenin elinde yoktu.
- İlk 72 saat hayati.
- **Kimin sorunu:** AFAD, gönüllü arama-kurtarma ekipleri (AKUT vb.), belediye itfaiyeleri, enkaz altındakiler.

**Yöntem**
1. **Algılama:**
   - Jeofon (SM-24, 10 Hz, ~20–40 $) veya ucuz alternatif olarak piezo disk + şarj yükselteci.
   - 24-bit ADC (ADS1256) ile 1 kHz örnekleme.
   - Her sensörün kendi ESP32'si ve ortak zaman bazı: GPS PPS veya kablolu senkron sinyali. Zaman senkronu, yer bulmanın en kritik kısmı.
2. **Vuruş tespiti:**
   - Patentteki gözlem: vuruş sinyalleri ~22–44 Hz bandında yoğun, ortam gürültüsü ~30 Hz civarında ringing yapabiliyor.
   - Dar bant filtre + STA/LTA (kısa/uzun süreli ortalama oranı, sismolojide standart) tetikleyici.
   - **Ritim tespiti:** "3 vuruş – bekle – 3 vuruş" kurtarma protokolü (sessizlik anında ekip enkaza vurur, cevap beklenir). Periyodik desen yanlış alarmı azaltır.
3. **Yer bulma:**
   - Çapraz korelasyonla sensör çiftleri arasında varış zamanı farkı (TDOA).
   - Enkazda dalga hızı bilinmiyor ve heterojen. Bu yüzden hız da bilinmeyen olarak alınır, en küçük kareler ile (x, y, v) birlikte çözülür.
   - Alternatif: genlik oranı tabanlı kaba yer bulma. Daha sağlam ama daha az kesin.
4. **Arayüz:** Tablet ekranında sensör yerleşimi ve olasılık ısı haritası. Kulaklıkla dinleme (USGS çalışması görsel gösterim + hızlandırılmış dinlemenin etkili olduğunu söylüyor).

**Veri ve doğrulama**
- **Kontrollü deney:** İnşaat yıkım alanı veya itfaiye eğitim enkazı. AFAD/itfaiye eğitim alanları iş birliği için çok uygun.
  - Bilinen konumlarda çekiçle/elle vuruş.
  - Değişkenler: vuruş şiddeti (çekiç/yumruk/ayakkabı), derinlik, enkaz malzemesi (beton/tuğla), ortam gürültüsü (jeneratör, iş makinesi çalışırken/dururken).
- **Metrikler:**
  - Tespit duyarlılığı ve dakika başına yanlış tetikleme
  - **Yer bulma hatası (m)**
  - Ekibin vuruş kaynağını bulma süresi (cihazlı/cihazsız)

**Donanım (≈150–300 $):** 4–6 × (SM-24 jeofon + ADS1256 veya HX711 benzeri ADC + ESP32), GPS modülleri (PPS), Raspberry Pi/tablet, kablolar, sert kutu. Jeofon yerine piezo ile maliyet yarıya iner, ama hassasiyet düşer; ikisi karşılaştırılabilir.

**Özgünlük taraması**
- **Bulunanlar:**
  - **USGS 2009:** Müzik kayıt ekipmanıyla ucuz sismik dinleme prototipi (maden/mağara/çöken bina). Ticari sismik sistemin ~%20 maliyeti.
  - Vuruş frekans bandı ve filtre patenti.
  - 3 eksenli jeofon probu patenti.
  - 3 m üstü açıklıklı akustik dizi patenti (konuşma sesi).
  - Ticari arama kurtarma dinleme cihazları.
- **Fark:**
  1. Mikrodenetleyici tabanlı, kablosuz, **GPS zaman senkronlu**, çok ucuz düğümler.
  2. **Hızın da bilinmeyen olduğu TDOA yer bulma**.
  3. 6 Şubat sonrası Türkiye bağlamında gönüllü ekiplere yönelik açık kaynak tasarım.
  4. Gerçekçi enkaz eğitim alanında sayısal yer bulma doğrulaması.
- **Zayıf nokta:** Kavram 2009'dan beri biliniyor, ticari ürünler var. Fark maliyet, açık kaynak ve yer bulma algoritması.

**Riskler:** Enkazda dalga yayılımı çok karmaşık; yer bulma hatası büyük çıkabilir. Bu durumda dürüstçe "en yakın sensör + genlik haritası" seviyesinde kalınır. Eğitim alanına erişim için AFAD/itfaiye iş birliği gerekir.

**Puan tahmini:** Özgünlük 6 · Yöntem 8 · Uygulanabilirlik 6 · Yaygın etki 9

---

## 8.2 Küçük İHA pisti ve heliport için ucuz rüzgâr kesmesi (wind shear) uyarı ağı — YENİ 🟡

**Bir cümle:** Küçük bir pist/heliport veya hastane çatısı heliportunun çevresine dağıtılan 6–10 ucuz ultrasonik/kepçeli anemometre düğümü, ani rüzgâr yön/hız farklarını (rüzgâr kesmesi ve türbülans) gerçek zamanlı algılayıp İHA operatörüne veya pilota uyarı veriyor.

**Sorun ve kimin sorunu**
- Kalkış ve inişte ani rüzgâr değişimi küçük hava araçları için en tehlikeli durumlardan.
- Büyük havalimanlarında LLWAS (anemometre ağı) ve Doppler radar var, ama pahalı.
- Küçük pistler, tarım İHA'larının kalktığı alanlar, hastane çatısındaki ambulans helikopter pistleri (bina kaynaklı türbülans) çoğunlukla tek bir rüzgâr tulumuna bakıyor.
- Bir 2024 havacılık makalesi, binalar yakınında düşük irtifa operasyonları için gerçek zamanlı türbülans verisinin eksikliğine ve küçük İHA'lar için ucuz anemometre ihtiyacına dikkat çekiyor.
- **Kimin sorunu:** İHA operatörleri (tarım, kargo, kamu), ambulans helikopter pilotları, küçük havaalanı/havacılık kulüpleri.

**Yöntem**
1. **Düğüm:**
   - Ucuz ultrasonik 2D anemometre (ticari ~150–300 $ veya kendi yapımı: 4 ultrasonik transdüser ile uçuş süresi farkı) ya da kepçeli anemometre + rüzgâr gülü (~30 $, daha yavaş).
   - Ölçüm 4 Hz. Bataryalı + güneş paneli.
   - LoRa veya Wi-Fi mesh ile merkezî Raspberry Pi'ye.
2. **Algoritma:**
   - LLWAS mantığının basitleştirilmiş hali. Her düğümün rüzgâr vektörü ile merkez rüzgârı arasındaki vektör farkı.
   - **Diverjans ve ıraksama** (düğümler arası üçgenlerde rüzgâr alanının uzaysal türevi). Mikropatlama (microburst) diverjans, ön (front) cephe ile ilişkilendirilir.
   - Türbülans yoğunluğu: TI = σ_u / ū.
   - Ani esme faktörü (gust factor).
3. **Uyarı:** Eşik aşımında "pist 27 yaklaşmasında 15 kt rüzgâr kesmesi" tipinde metin + İHA yer kontrol istasyonuna (MAVLink mesajı) "kalkışı ertele".
4. **Opsiyonel:** Uçan İHA'nın kendi tutum/itme verisinden rüzgâr kestirimi. Rüzgâr ağına ek "uçan sensör" (METSIS kavramı).

**Veri ve doğrulama**
- **Kendi anemometrenizin doğrulaması:** Üniversitenin meteoroloji istasyonu veya kalibre ticari anemometre yanında 2 hafta; hız/yön hatası (RMSE).
- **Saha:** Bir havacılık kulübünün pisti, tarım İHA kalkış alanı veya üniversite kampüsünde bina yakını açık alan. 1–3 ay kayıt. Olaylar METAR, yerel meteoroloji ve pilot raporlarıyla karşılaştırılır.
- **Simülasyon:** Kaydedilen rüzgâr alanını bir İHA uçuş simülatörüne (ArduPilot SITL, rüzgâr modeli ile) vererek "uyarı verilmeseydi iniş sapması ne olurdu" analizi.

**Donanım (≈200–400 $):** 6–10 düğüm × (ESP32 + kepçeli anemometre/rüzgâr gülü veya kendi yapımı ultrasonik + LoRa + güneş paneli), Raspberry Pi ağ geçidi.

**Özgünlük taraması**
- **Bulunanlar:**
  - **RAIS projesi (California State Univ. Northridge):** Küçük ve doğaçlama pistler için ucuz sensör ağı; 5 düğümle kampüste ve yerel havaalanında test edilmiş, yazarlar da 5 düğümün yetersiz olduğunu söylüyor.
  - FAA LLWAS (pahalı, büyük havalimanları).
  - METSIS (AB/SESAR): İHA'ları rüzgâr sensörü olarak kullanma.
  - Ucuz rüzgâr kesmesi göstergesi patenti.
  - 2024 Aviation dergisi makalesi.
- **Fark:**
  1. **Heliport/İHA pisti ölçeğinde diverjans tabanlı algoritma** + İHA yer istasyonuna (MAVLink) doğrudan entegrasyon.
  2. Kendi yapımı ultrasonik anemometrenin doğrulanması.
  3. Türkiye'de tarım İHA operasyonları bağlamı.
- **Zayıf nokta:** RAIS konsepti doğrudan benziyor. Fark algoritma, İHA entegrasyonu ve daha yoğun ağ.

**Riskler:**
- Gerçek rüzgâr kesmesi olayı nadir; saha süresinde hiç yakalanmayabilir. Çözüm: bina kaynaklı türbülans gibi daha sık olaylarla doğrulama.
- Havacılık sahasına erişim izni (SHGM, kulüp).

**Puan tahmini:** Özgünlük 6 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 6

---

## 8.3 Küçük pistlerde yabancı cisim (FOD) tespiti — 🟡 (zayıf)

**Bir cümle:** Küçük İHA pistleri ve heliportlarda pist yüzeyindeki cıvata, taş ve poşet gibi yabancı cisimleri sabit kamera + mmWave radar ile tespit eden düşük maliyetli sistem.

**Sorun ve kimin sorunu:** Yabancı cisimler motor ve pervaneye zarar veriyor. Büyük havalimanlarındaki FOD sistemleri (radar + optik) milyonlarca dolar. **Kimin sorunu:** Küçük havaalanları, heliportlar, İHA üsleri.

**Yöntem**
1. Sabit konumlu kamera (pist boyunca) + arka plan modeli (boş pist referansı) + değişim tespiti. YOLO ile cisim sınıflandırma (cıvata, taş, plastik, hayvan).
2. mmWave radar (TI IWR6843) ile kamera görmezken (gece, sis) küçük metal cisim tespiti.
3. Füzyon: iki sensör de görürse yüksek güven.

**Doğrulama:** Bilinen boyut ve malzemedeki test cisimleri farklı ışık ve hava koşullarında. Metrik: cisim boyutuna göre tespit oranı, yanlış alarm (yaprak, gölge).

**Donanım (≈200–400 $):** Raspberry Pi 5, kamera, IWR6843 değerlendirme kartı (pahalı kalem), direk/montaj.

**Özgünlük taraması**
- **Bulunanlar:** Dron kamerasıyla FOD (IEEE 2021), dron üstü radar, sabit mmWave radar çalışmaları, AB FODBASA projesi.
- **Fark:** Sadece "ucuz ve küçük pist için" farkı kalıyor. **Zayıf.** Seçilirse ek özgünlük gerekir: ör. İHA'nın her inişinde kendi kamerasıyla yaptığı tarama ile sabit sensör füzyonu.

**Puan tahmini:** Özgünlük 4 · Yöntem 7 · Uygulanabilirlik 6 · Yaygın etki 5

---
---

# 9. SOSYAL YENİLİKÇİLİK VE GİRİŞİMCİLİK

## 9.1 İşitme engelliler için yerinde P-dalgası algılayan deprem uyarıcısı — YENİ 🟡

**Bir cümle:** Evin zeminine sabitlenen bir ivmeölçer depremin ilk gelen, zararsız P-dalgasını algılıyor. Yıkıcı S-dalgası gelmeden birkaç saniye önce işitme engelli bireyi yastık altı titreşimi, güçlü flaş ışık ve akıllı saat bildirimiyle uyarıyor. İnternet ve şebeke gerektirmiyor.

**Sorun ve kimin sorunu**
- 1995 Kobe depreminde sağır bireylerde ölüm oranı işiten bireylerin **4 katından fazla** (Kobe Sağırlar Derneği).
- 2024 tarihli bir ABD (USGS destekli) çalışma: Sağır ve işitme güçlüğü olan bireylerin deprem bilgisine ve uyarı sistemlerine eşit erişimi yok. **Bu grup için erken uyarının etkinliğini ölçen yayımlanmış araştırma yok.**
- Araştırmacıların önerisi: daha fazla görsel ve dokunsal ipucu, telefonun dışında kaynaklar.
- Türkiye'de telefonlara gelen deprem uyarıları sesle ve kısa titreşimle; gece uyuyan işitme engelli birey için yetersiz. Ayrıca büyük depremde şebeke/internet gecikebilir.
- **Kimin sorunu:** İşitme engelli bireyler ve aileleri, işitme engelliler dernekleri/federasyonu, AFAD (erişilebilir afet hazırlığı).

**Yöntem**
1. **Yerinde (on-site) P-dalgası tespiti:**
   - Düşük gürültülü MEMS ivmeölçer (ADXL355 veya LIS2DW12), 100–200 Hz. Zemine/taşıyıcı duvara sabitlenir.
   - STA/LTA tetikleyici (sismolojide standart) + **τc ve Pd parametreleri:** P-dalgasının ilk 3 s'sinde baskın periyot ve tepe yer değiştirme. Literatürde büyüklük ve yıkıcılık tahmini için kullanılıyor.
   - Ev içi kaynaklı yanlış tetiklemeleri elemek için: kapı çarpması, yürüme, çamaşır makinesi titreşimi. Frekans içeriği, süre ve dikey/yatay oranı ile ayırt edilir. **Bu kısım projenin kalbi.**
2. **İsteğe bağlı ağ:** Aynı mahallede birden fazla cihaz varsa LoRa ile "ben de algıladım" doğrulaması. İki cihaz algılamadan yüksek seviye uyarı verilmez, yanlış alarm düşer.
3. **Uyarı kanalları:**
   - Yastık altı güçlü titreşim motoru (bed shaker)
   - Yüksek parlaklıkta stroboskop LED
   - BLE ile akıllı saate/bilekliğe titreşim
   - Seviye bilgisi: "Hafif sarsıntı" (sadece bildirim) / "Güçlü sarsıntı bekleniyor: ÇÖK-KAPAN-TUTUN" (tüm kanallar)
4. **Pil yedekli:** Elektrik kesilse de çalışır.

**Veri ve doğrulama**
- **Teknik:**
  - **Sarsma masası** (üniversite inşaat mühendisliği laboratuvarı) ile gerçek deprem kayıtlarının (AFAD veritabanından, 6 Şubat kayıtları dahil) yeniden oynatılması. Metrik: tespit süresi (P varışından tetiklemeye), S varışından önce kazanılan süre.
  - Kandilli/AFAD ivme kayıtlarına algoritmanın çevrimdışı uygulanması (tespit oranı, büyüklük sınıflaması doğruluğu).
  - **Ev içi yanlış alarm testi:** 5–10 evde 1–2 ay sessiz modda çalıştırma. Metrik: ay başına yanlış tetikleme.
- **Kullanıcı testi (etik kurul onaylı):** İşitme engelli gönüllülerle gece simülasyonu (uyurken uyandırma başarısı ve uyanma süresi; titreşim/ışık kombinasyonları). İşitme Engelliler Federasyonu iş birliği. Anlaşılırlık ve SUS.

**Donanım (≈50–100 $):** ESP32 + ADXL355 (veya LIS2DW12), güçlü titreşim motoru + MOSFET sürücü, yüksek güçlü LED, LiPo + şarj devresi, opsiyonel LoRa.

**Özgünlük taraması**
- **Bulunanlar:**
  - Ucuz IoT yerinde+bölgesel erken uyarı cihazı patent başvurusu (2023).
  - Raspberry Shake (vatandaş bilimi sismografı, yüzlerce dolar; erken uyarı araştırması yapılıyor ama ev alarmı değil).
  - Japonya'da ticari ev tipi P-dalgası alarmları.
  - İşitme engelli ve deprem erken uyarısı üzerine USGS destekli sosyal bilim çalışmaları ("bu grup için etkinliği ölçen çalışma yok").
- **Fark:** **İşitme engelli bireyler için tasarlanmış, gece uyandırma etkinliği kullanıcı testiyle ölçülmüş, internetsiz, ev içi yanlış alarm filtresi olan** yerinde uyarı cihazı. Sosyal yenilik boyutu güçlü.
- **Zayıf nokta:** Yerinde P-dalgası uyarısında uyarı süresi kısadır, özellikle merkeze yakın yerde 0–5 s. Jüriye dürüstçe söyleyin: "Merkezin çok yakınında uyarı süresi sıfıra yaklaşır; amaç uzak depremlerde birkaç saniye ve uyuyan kişiyi uyandırmak."

**Etik:** İşitme engelli gönüllülerle kullanıcı testi için etik kurul ve **Türk İşaret Dili ile bilgilendirme** (tercüman).

**Puan tahmini:** Özgünlük 7 · Yöntem 8 · Uygulanabilirlik 8 · Yaygın etki 9

---

## 9.2 Mevsimlik tarım işçisi için çok dilli ısı stresi uyarı istasyonu — 🟡

**Bir cümle:** Tarlaya konan güneş enerjili istasyon WBGT (ıslak termometre küre sıcaklığı) ölçüyor ve risk yükseldiğinde Türkçe, Kürtçe ve Arapça sesli uyarı ile "15 dakika gölgede dinlenin, su için" diyor. Ayrıca çavuş/işverene günlük maruziyet raporu veriyor.

**Sorun ve kimin sorunu**
- Mevsimlik tarım işçileri (Adana, Şanlıurfa, Konya...) aşırı sıcakta çok saat çalışıyor. Isı çarpması ölümleri raporlanıyor.
- Sadece sıcaklık değil nem, güneş ışınımı ve rüzgâr da riski belirliyor. Bunu WBGT ölçüyor (ISO 7243).
- İşçilerin bir kısmı Türkçe okumuyor; yazılı uyarı işe yaramıyor.
- **Kimin sorunu:** Mevsimlik işçiler (çocuklar dahil), tarım aracıları (çavuşlar), işverenler (iş güvenliği), Çalışma Bakanlığı.

**Yöntem**
1. **WBGT ölçümü:**
   - Siyah küre (150 mm bakır küre, mat siyah boya) içinde DS18B20.
   - Doğal ıslak termometre: fitilli probe. Ya da daha pratik olarak hava sıcaklığı/nem/rüzgâr/ışınımdan **Liljegren modeli** ile hesaplama.
   - Formül: WBGT = 0,7·Tnw + 0,2·Tg + 0,1·Ta
2. **Risk seviyeleri:** ISO 7243 / ACGIH iş-dinlenme döngüsü tablolarına göre ağır iş kategorisi eşikleri.
3. **Uyarılar:**
   - Önceden kaydedilmiş, işçi topluluğundan gönüllülerin seslendirdiği kısa mesajlar (3 dil)
   - 3 renkli büyük ışık
   - **Saatlik su hatırlatması**
4. **Kayıt:** Günlük maruziyet profili; çavuşa SMS özeti.

**Veri ve doğrulama**
- Referans WBGT cihazına (üniversite iş sağlığı bölümünden ödünç) karşı 2 hafta; hata (°C) ve Bland-Altman.
- **Saha:** 2–3 tarlada bir sezon. Uyarılara uyum: gözlemle mola alma oranı.
- Kullanılabilirlik ve anlaşılırlık anketi (sözlü, 3 dilde).

**Donanım (≈80–150 $):** ESP32, siyah küre + DS18B20, SHT31, anemometre, ışınım için PV hücresi, hoparlör + DFPlayer, LED kule, güneş paneli + akü.

**Özgünlük taraması**
- **Bulunanlar:** Ucuz Arduino WBGT ölçerler (Ekvador, İspanya). Akıllı saat tabanlı ısı stresi uygulamaları.
- **Fark:** **Mevsimlik tarım işçisi bağlamı + çok dilli sesli uyarı + topluluk seslendirmesi + iş-dinlenme döngüsü önerisi**. Sosyal etki puanı yüksek.

**Riskler:** Tarlalara erişim (aracılar ve işverenle güven ilişkisi), dil/kültür (STK'larla iş birliği: Hayata Destek, Kalkınma Atölyesi gibi alanda çalışan kuruluşlar).

**Puan tahmini:** Özgünlük 6 · Yöntem 7 · Uygulanabilirlik 8 · Yaygın etki 9

---

## 9.3 Otizmli öğrenciler için sınıf ortamı ölçer (flicker dahil) — 🟢

> Ayrıntılı dosya: `03-otizm-sinif-ortam-olcer.md` (TIA devresi, ESP32-S3 + FFT kodu, IEEE 1789 fonksiyonu, AHP, öneri motoru, iş modeli, O1–O10 senaryoları, 11 soru).

**Bir cümle:** Sınıfa konan bir cihaz gürültüyü, ışık seviyesini ve **gözle görülmeyen ışık titreşimini (flicker)** otomatik ölçüp otizmli öğrenciler için duyusal yük skoru ve somut iyileştirme önerileri üretiyor.

**Sorun ve kimin sorunu:**
- İnsanların ~%10–20'si görünmez flicker'a duyarlı. Otizmli bireyler bu grubun içinde.
- LED dönüşümünde flicker kontrolü ihmal edildi, bazı LED'ler eski floresanlardan daha fazla titriyor.
- Okulların duyusal denetimi elle dolduruluyor ve flicker sadece listede bir madde.
- **Kimin sorunu:** Otizmli öğrenciler, özel eğitim öğretmenleri, okul yönetimi, rehberlik araştırma merkezleri (RAM).

**Yöntem (özet)**
1. **Flicker ölçümü:**
   - Fotodiyot + transempedans yükselteç (TIA), ESP32-S3 ile ~20 kHz örnekleme.
   - FFT, modülasyon yüzdesi ve flicker indeksi.
   - **IEEE 1789-2015** düşük risk/etkisiz bölge sınıflaması. Karanlık ofset çıkarılır.
2. **Ses ölçümü:** dB(A), WHO sınıf hedefi 35 dB(A).
3. **Aydınlık ölçümü:** lux, EN 12464-1 sınıf için 300 lx.
4. **Duyusal yük skoru:** AHP ile ağırlıklandırma (tutarlılık oranı CR < 0,1).
5. **Öneri motoru:** "3. sıra lambaları IEEE 1789'a göre yüksek riskli; flicker'sız sürücü ile değiştirin."

**Doğrulama:** Referans flicker ölçer ve ses seviye ölçere karşı. Öğretmen gözlemi/duyusal profil ile ilişki.

**Özgünlük taraması:**
- Işık ve gürültü ölçen IoT sistemleri var. Otizmli çocukta ışık hassasiyetini bilgisayarlı görüyle değerlendiren çerçeve var (2024).
- 2026'da Suudi Arabistan'daki otizm okullarında sürekli iç ortam izleme çalışması var.
- **2025–2026 güncelleme aramasında da flicker'ı otomatik ölçen, otizme yönelik sınıf sistemi bulunamadı.** 🟢

**Puan tahmini:** Özgünlük 8 · Yöntem 8 · Uygulanabilirlik 9 · Yaygın etki 8

---
---

## Ek A — Tüm projeler için ortak "jüri kalkanı"

Jüri her projede aşağıdaki 5 soruyu sorabilir. Cevap kalıbı: **kabul et → cevap ver → kanıt/rakam → sınırı söyle**, 20–30 saniye.

1. **"Bu zaten var, sizin farkınız ne?"**
   - Projenin "Özgünlük taraması" bölümündeki en yakın işi adıyla söyleyin, sonra farkı 1 cümleyle verin.
   - Asla "hiç yok" demeyin; "bulabildiğimiz kadarıyla şu kombinasyon yok" deyin.
2. **"Ucuz cihazınız doğru ölçüyor mu?"**
   - Her projede bir **referans cihaz** ile karşılaştırma var (Bland-Altman, ICC, RMSE). Rakamı söyleyin.
3. **"Bunu kim kullanacak, kim para ödeyecek?"**
   - "Kimin sorunu" bölümündeki paydaşı ve maliyeti (TL) söyleyin.
4. **"Etik/güvenlik?"**
   - Etik kurul durumu, KVKK, "tıbbi cihaz değil / müdahale etmiyor" sınırı.
5. **"Başarısız olursa?"**
   - Plan B: Her projede bir yedek çıktı var. Örnekler:
     - 2.3'te sentetik ses skoru başarısız olursa senaryo tespiti.
     - 8.1'de yer bulma başarısız olursa genlik haritası.
     - 7.3'te HPLC olmazsa literatür doğrulaması.

## Ek B — Proje seçimi için karar soruları

Bu katalogdan seçim yaparken şu 6 soruya dürüst cevap verin:

1. **Sahaya erişim:** Hasta (7.1, 7.2), okul (3.1, 9.3), tarla (5.1, 9.2), hayvan (5.3), fabrika (6.1), AFAD/itfaiye alanı (8.1), pist (8.2)... Hangisine **gerçekten** ulaşabiliyorsunuz?
2. **Etik kurul süresi:** Başvuruya kadar 2–4 ay var mı? Yoksa etik gerektirmeyen projeler (1.3, 2.1, 2.2, 4.3, 6.1, 6.2) daha güvenli.
3. **Takımdaki beceri:** Sinyal işleme (7.1, 8.1, 2.1, 2.2, 9.1), görüntü işleme (4.2, 5.1, 5.2, 8.3), konuşma işleme (2.3, 3.1), gömülü/TinyML (5.3), mekanik (3.3).
4. **Danışmanın alanı:** Danışmanın uzmanlığına yakın proje, yöntem puanını doğrudan artırır.
5. **Bütçe:** 50 $'dan (4.3, 7.2, 9.1) 900 $'a (5.3) kadar değişiyor.
6. **Sezon:** 5.1 (Ağustos–Eylül), 4.1 (kış), 4.3 (bahar/yaz), 9.2 (yaz). Takvimi yarışma tarihleriyle karşılaştırın.

## Ek C — Kaynaklar (bu tur taramaları)

**1.1 Otobüs**
- [Krašna ve ark. 2021, Frontiers](https://www.frontiersin.org/articles/10.3389/fbioe.2021.680883)
- [UCL Karekla–Tyler](https://discovery.ucl.ac.uk/10059218/1/Karekla_Reducing%20non-collision%20injuries%20aboard%20buses.%20Passenger%20balance%20whilst%20walking%20on%20the%20lower%20deck_AAM.pdf)
- [UTS 2024 otobüs titreşimi](https://www.uts.edu.au/news/2024/12/new-research-measures-city-bus-vibrations)
- [Barabino 2019](https://www.scribd.com/document/513736676/barabino2019)

**1.2 Siren**
- [Siren lokalizasyonu arXiv](https://arxiv.org/pdf/1810.04989v2.pdf)
- [Patent 11990039](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/11990039)

**2.2 Ultrasonik komut**
- [DolphinAttack](https://arxiv.org/pdf/1708.09537)
- [Patent US10957341](https://patentimages.storage.googleapis.com/ed/e6/25/1fd2bf711df401/US10957341.pdf)
- [MetaAttack 2025](https://arxiv.org/html/2501.15031v2)
- [NDSS 2021](https://www.ndss-symposium.org/wp-content/uploads/ndss2021_5A-4_24551_paper.pdf)

**2.3 Sentetik ses**
- [Google sahte arama tespiti](https://blog.google/security/android-fake-call-detection/)
- [Biometric Update](https://www.biometricupdate.com/202501/no-longer-taking-phone-calls-an-ai-assistant-or-liveness-detection-could-help)

**3.1 Okuma**
- [AIME-Con 2026](https://aclanthology.org/2026.aimecon-main.53/)
- [On-device ORF patenti](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/12633231)
- [Türkçe RCF-SAT](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC12913536/)
- [Hollanda okuma doğruluğu](https://arxiv.org/pdf/2306.03444)

**3.2 Bağlama**
- [Akort+ Makam](https://apps.apple.com/app/id6804248750)
- [Maqam Eastern Tuner](https://apps.apple.com/app/id6768297508)
- [Entonasyon patenti](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/7365263)
- [DergiPark](https://dergipark.org.tr/en/download/article-file/3427351)

**4.1 Soba**
- [Patent US12098846](https://patents.google.com/patent/US12098846)
- [LBNL Türk tipi soba](https://www.osti.gov/servlets/purl/1171356)
- [Güney Afrika üstten yakma](https://journals.assaf.org.za/index.php/jesa/article/view/2089/1958)

**4.3 Güneş kolektörü**
- [Malta tezi](https://um.edu.mt/library/oar/bitstream/123456789/107493/3/Joseph%20Vella%2021MSSE005.pdf)
- [IEA SHC Task 69](https://tasks.iea-shc.org/Data/Sites/1/publications/IEA-SHC-Task69-B.2-A%20survey-of-thermosyphon-failure-modes-and-effects-Final.pdf)
- [arXiv 2511.10296](https://arxiv.org/abs/2511.10296)
- [UNM tezi](https://repository.unm.edu/bitstream/handle/1928/20830/HongboHe_Dissertation.pdf?sequence=1)

**5.1 Fındık**
- [2026 fındık kurutma](https://publicatt.unicatt.it/retrieve/4008ce1b-042f-4ec0-b356-ae050bc61b46/PH%20hazelnut%202026.pdf)
- [İncir UV](https://dergipark.org.tr/download/article-file/21073)
- [Toxicology Reports 2024](https://doaj.org/article/be24335c7f07429e8b4b6613fd3d2c13)

**5.3 Koyun**
- [Sistematik derleme](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC10740880/)
- [Northwestern 2026](https://rogersgroup.northwestern.edu/files/2026/bovinedevice.pdf)
- [CABRA 2026](https://www.preprints.org/manuscript/202604.1467)

**7.2 Yatak açısı**
- [Patent US8519852](https://patents.google.com/patent/US8519852B2/fr)
- [VAP derlemesi PMC6546299](https://pmc.ncbi.nlm.nih.gov/articles/PMC6546299)
- [Pompa patenti 20080146994](https://uspto.report/patent/app/20080146994)

**8.1 Jeofon**
- [USGS 2009](https://pubs.usgs.gov/of/2009/1095/of2009-1095.pdf)
- [Patent 5134591](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/5134591)
- [Patent 11172289](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/11172289)

**8.2 Rüzgâr kesmesi**
- [RAIS](https://csun.edu/~rmehler/RAIS.html)
- [NLR METSIS](https://reports.nlr.nl/server/api/core/bitstreams/632aa4da-aaca-498f-8335-3ed1a4a9f0ba/content)
- [Aviation 2024](https://iris.unica.it/bitstream/11584/432808/1/2024_RI_Balazova_etal_Aviation.pdf)

**9.1 Deprem**
- [USGS sağır topluluklar](https://www.usgs.gov/publications/alert-action-earthquake-early-warning-and-deaf-communities)
- [Eos](https://eos.org/articles/improving-earthquake-early-warning-access-for-the-deaf-community)
- [Springer 2024](https://link.springer.com/article/10.1007/s11069-024-06719-6)
- [IoT EEW patenti](https://patents.justia.com/patent/20230106054)
- [Raspberry Shake EEW](https://raspberryshake.org/news/category/earthquake-early-warning-eew/)

**9.3 Otizm**
- [MDPI 2024](https://www.mdpi.com/1424-8220/24/22/7184)
- [Indoor Air 2026](https://orca.cardiff.ac.uk/id/eprint/184370/)
- [TES flicker](https://tes.com/magazine/analysis/secondary/classroom-light-flickering-why-and-how-to-tackle-it)

**Elenen adaylar**
- [CloudCath NCT05285436](https://clinicaltrials.gov/study/NCT05285436)
- [Smart Micropantry](https://par.nsf.gov/servlets/purl/10466205)
- [ADCP pervane](https://arxiv.org/pdf/2503.00790)
- [MySleeve](https://research.tue.nl/en/publications/the-effect-of-mysleeve-on-fluid-restriction-adherence-in-hemodial/)
- [SpeechCompass](https://arxiv.org/html/2502.08848v2)
- [Ethernet TDR patenti](https://image-ppubs.uspto.gov/dirsearch-public/print/downloadPdf/9800595)
- [LYMPH-V](https://clinicaltrials.gov/study/NCT06507033)
- [İHA buzlanma patenti](https://patents.google.com/patent/US10822097)
- [Paw Detector](https://www.hackster.io/electronic-cats/getting-started-with-paw-detector-a6c8c2)
- [Otobüs durağı RFID](https://pmc.ncbi.nlm.nih.gov/articles/PMC3472850)
- [DeTagtive](https://www.eecs.berkeley.edu/~prabal/pubs/papers/despres23detagtive.pdf)
- [AV fistül npj 2023](https://www.nature.com/articles/s41746-023-00894-9)
- [CARE süt yağı](https://care.org/wp-content/uploads/2020/05/dft_innovation_brief.pdf)
- [NOWOX](https://clinicaltrials.gov/study/NCT00800072)
- [Zelar@CB](https://mdpi.com/2079-9292/10/14/1729)

**Önceki turun kaynakları** (eski 16 proje için) bu klasördeki diğer dosyalarda ve sohbet geçmişinde. Kritik olanlar her projenin "Özgünlük taraması" bölümünde adıyla anılmıştır.
