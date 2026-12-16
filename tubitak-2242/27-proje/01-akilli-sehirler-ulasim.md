# Alan 1: Akıllı Şehirler ve Ulaşım

---

## 1.1 ✱ Yaya merdiveni ve rampalarında buzlanma tahmini + tuzlama önceliği  🟡

### Ne yapıyor?
Belediyenin yaya merdivenlerine, rampalara ve hastane/okul önü kaldırımlarına küçük sensör düğümleri koyuyor. Her noktada önümüzdeki 3–6 saatte buzlanma olup olmayacağını tahmin ediyor. Tuzlama ekibine "önce şu 8 merdiven" diye öncelikli bir rota veriyor.

### Sorun ve kimin sorunu?
- **Sorun:** Belediyeler yol buzlanmasını izliyor (yol hava istasyonları). Yaya merdivenleri ve rampalar ise genelde ekibin gözlemine kalıyor. Merdivende buz, özellikle yaşlılarda düşme ve kalça kırığı riski demek.
- **Kimin sorunu:** Yayalar (özellikle yaşlılar, engelliler, çocuklar), belediye fen işleri, hastaneler ve okullar.
- **Ölçek:** Türkiye'de düşme ve buzlanma kaynaklı acil başvuru sayısını **bilmiyorum**. Rapor için Sağlık Bakanlığı veya belediye verisi bulunmalı.

### Nasıl?
**Donanım (bir düğüm, ~35–50 $)**
- ESP32 + LoRa (SX1276).
- Yüzey sıcaklığı: merdiven basamağına yapıştırılmış ince alüminyum plakaya gömülü DS18B20. Karşılaştırma için temassız MLX90614 IR termometre.
- Hava sıcaklığı ve nem: SHT31.
- Islaklık/buz sensörü: PCB üzerinde iç içe geçmiş tarak elektrot (kapasitif). İki frekansta ölçülüyor. Buzun dielektrik sabiti frekansla çok değişirken suyunki değişmiyor. Bu fark su, buz ve kuru yüzeyi ayırıyor.
- Pil ve küçük güneş paneli.
- Ağ geçidi: Raspberry Pi + LoRa.

**Algoritma**
1. Yüzeyde kırağı riski: Magnus formülüyle çiy noktası (T_d) hesaplanır. **Yüzey sıcaklığı < 0 °C ve yüzey sıcaklığı < T_d** ise risk vardır.
2. Islak yüzey + yüzey sıcaklığı 0 °C'ye yaklaşıyorsa donma riski vardır.
3. 3–6 saat sonrası tahmini için iki model karşılaştırılır:
   - (a) Basit enerji dengesi modeli (hava sıcaklığı, gece radyatif soğuması, bulutluluk).
   - (b) Gradient boosting. Girdileri: düğümün son 6 saati + Open-Meteo hava tahmini + noktanın özellikleri (gölge, kuzey cephe, eğim).
4. Öncelik puanı = P(buz) × yaya yoğunluğu × eğim katsayısı × hassas nokta katsayısı (hastane, okul, cami, durak).
5. Rota: Puanı yüksek noktaları, ekibin vardiya süresi kısıtıyla öncelikli gezgin satıcı / araç rotalama problemi olarak çöz (Google OR-Tools).

**Veri**
- Bir kış sezonu saha verisi: 8–10 düğüm, Aralık–Mart.
- Sezon kısa olduğu için **laboratuvar ek verisi:** derin dondurucu içinde küçük bir beton basamak modeliyle kontrollü donma deneyleri.

**Doğrulama**
- Her düğümde ESP32-CAM her 30 dakikada fotoğraf çeker. Fotoğraflar elle "buz var/yok" diye etiketlenir. Bu altın standarttır.
- Ölçütler:
  - Buzu kaç saat önceden yakaladık (ön uyarı süresi).
  - Duyarlılık ve kesinlik.
  - Yüzey sıcaklığı tahmininin ortalama mutlak hatası (MAE, °C).
  - Rota simülasyonunda, buz oluşan noktalara ortalama varış süresinin ekibin bugünkü sırasına göre ne kadar kısaldığı.

### Farkımız
- Birmingham Üniversitesi'nin Wintersense projesi ucuz IoT yol yüzeyi sensörü yaptı ve İngiltere'de kullanılıyor.
- Yol buzlanma tahmini makaleleri (2023, >%90 doğruluk) de var.
- **Bulamadığım:** Yaya merdiveni ve rampası ölçeğinde düğümler ve yaya önceliğine göre tuzlama rotası. Fark "yol" yerine "yaya altyapısı" ve "öncelik + rota".

### Hipotez
- H1: Düğüm, buzlanmayı en az 1 saat önce ≥%80 duyarlılıkla yakalar.
- H2: Öncelikli rota, buz oluşan noktalara ortalama varış süresini mevcut sıraya göre kısaltır.

### Bütçe
- 10 düğüm × ~45 $ + ağ geçidi ~80 $ ≈ **530 $**.
- Belediye ortaklığı olursa montaj desteği alınabilir.

### Riskler ve etik
- Kışın hiç buz olmazsa veri çıkmaz. Laboratuvar deneyi bu yüzden şart. Soğuk bir şehir seçmek (Erzurum, Kars, Sivas, Ankara) avantaj.
- Vandalizm ve hırsızlık: kapalı kutu ve belediye izni gerekli.
- İnsan verisi yok. Kamera görüntüsünde insan çıkarsa bulanıklaştır.

### İlk 2 hafta
Tek düğüm kur. Dondurucuda basamak modelini ıslat ve dondur. Kapasitif sensörün kuru, ıslak ve buz durumlarını ayırıp ayıramadığını göster.

### Olası jüri sorusu
**"Belediyenin zaten yol buzlanma istasyonları var, neden bu?"**
"Evet, yol istasyonları var. Wintersense gibi ucuz versiyonları da var. Ama hepsi araç yolu için kurulu. Yaya merdiveninin yüzey sıcaklığı yoldan farklı. Gölge, malzeme ve trafik ısısı yok. Biz yaya noktalarına ve yayaya göre önceliklendirmeye odaklanıyoruz. Bunu ön uyarı süresi ve ekip varış süresiyle ölçüyoruz."

---

## 1.2 Kavşakta siren yönünü bulup işitme engelli yayaya gösterme  🟡

### Ne yapıyor?
Kavşaktaki yaya butonu kutusuna bir mikrofon dizisi konuyor. Ambulans veya itfaiye sireni duyulduğunda sistem sesin **hangi koldan** geldiğini ve aracın **yaklaşıp uzaklaştığını** buluyor. Bunu yaya butonunda titreşim kodu ve LED okla gösteriyor. İsteyen kullanıcının telefonuna BLE ile de gönderiyor.

### Sorun ve kimin sorunu?
- **Sorun:** İşitme engelli bir yaya sireni duyamaz. Yeşil yanarken bile acil araç kırmızıda geçebilir.
- **Kimin sorunu:** İşitme engelli yayalar, ayrıca kulaklıkla yürüyenler. Dolaylı olarak acil araç sürücüleri.

### Nasıl?
**Donanım**
- Raspberry Pi 4 ve ReSpeaker 4 veya 6 mikrofonlu dizi.
- Arduino Nano + titreşim motoru + 4 yönlü LED ok paneli.
- Hava koşullarına dayanıklı kutu.

**Algoritma**
1. **Siren tespiti:** Log-mel spektrogram üzerinde küçük bir CNN (TFLite). Kural tabanlı bir yöntemle karşılaştırılır: sirenin "wail" ve "yelp" modlarında temel frekans düzenli olarak süpürülür, bu yüzden perde takibi + periyodiklik kontrolü yapılır.
2. **Yön bulma (DOA):** Önce GCC-PHAT ile mikrofon çiftleri arası gecikme, sonra SRP-PHAT ile açı. MUSIC alternatif olarak denenir.
3. **Açıdan kola eşleme:** Kavşağın kol açıları bir kez haritadan girilir. Ölçülen açı en yakın kola atanır.
4. **Yaklaşıyor mu?** Ses seviyesinin artışı + Doppler kayması (yaklaşırken frekans yükselir).
5. **Çok yollu yansıma:** Binalardan yansıyan ses yanlış yön verir. Birkaç saniyelik açı histogramının tepe noktası alınır ve "emin değilim" durumu tanımlanır.

**Veri**
- Kendi kayıtların: yaygın siren tipleri hoparlörden bilinen açılarda ve mesafelerde çalınır.
- İzin alınarak bir 112 istasyonu çıkışında gerçek kayıt.
- Açık veri setlerinde (UrbanSound8K "siren" sınıfı) ön eğitim.

**Doğrulama**
- Tespit için: F1 skoru ve saatte yanlış alarm sayısı.
- Yön için: ortalama açı hatası (°) ve doğru kolu bulma oranı.
- Gecikme: sirenin başlaması ile uyarı arasındaki süre.
- Kullanıcı testi: işitme engelli gönüllüler. Uyarıyı anlama süresi ve SUS (sistem kullanılabilirlik ölçeği).

### Farkımız
- TEKNOFEST'te sireni algılayıp titreşimle uyaran bir lise bilekliği var, ama **yön vermiyor**.
- Yön bulma çalışmaları araç (sürücü) tarafında.
- Kavşaktan yön bulup yayaya gösteren bir çalışma bulamadım.

### Hipotez
- H1: Doğru kol ≥%85 bulunur (açık alanda).
- H2: Uyarı, sirenin başlamasından sonra ≤2 s içinde verilir.

### Bütçe
- RPi 4 ~80 $, ReSpeaker ~60 $, kutu ve diğer parçalar ~60 $. Toplam **~200 $**.

### Riskler ve etik
- En büyük teknik risk şehirdeki yansımalar. Önce açık alanda, sonra gerçek kavşakta ölçüm yap.
- İşitme engelli gönüllülerle test yapılacaksa **etik kurul** gerekir. İşitme engelliler derneğiyle iş birliği kurulabilir.
- Kavşağa montaj için belediye izni gerekir. Prototip aşamasında tripodla geçici ölçüm yapılabilir.

### İlk 2 hafta
ReSpeaker'la ofiste hoparlörden siren çal. GCC-PHAT ile açıyı bul. 8 farklı açıda hata tablosu çıkar.

### Olası jüri sorusu
**"Ambulanslar zaten ışık da kullanıyor. İşitme engelli ışığı görür, ne gerek var?"**
"Görüş hattı yoksa ışık görünmez. Örneğin araç bina köşesinin arkasından geliyorsa. Ses köşeyi döner, ışık dönmez. Biz tam bu durumda yön veriyoruz. Ölçütümüz, aracın görüş hattına girmesinden kaç saniye önce uyarı verebildiğimiz."

---

## 1.3 Yağmur ızgarası tıkanma tahmini + yağış öncesi temizlik rotası  🟡

### Ne yapıyor?
Yağmur suyu ızgaralarına üstten bakan küçük sensörler, ızgaranın ne kadar dolduğunu (yaprak, çöp, çamur) ölçüyor. Meteorolojinin yağış tahminiyle birleştirip "yarın yağmur var, sel riski en yüksek bu 12 ızgarayı bugün temizle" diye rota çıkarıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Ani yağışta tıkalı ızgaralar sokakları su basmasına yol açıyor. Temizlik genelde sabit bir takvimle ya da şikâyet gelince yapılıyor.
- **Kimin sorunu:** Belediye (İSKİ, ASKİ gibi su idareleri), esnaf, alt katta oturanlar.

### Nasıl?
**Donanım (bir düğüm, ~40 $)**
- ESP32 + LoRa.
- VL53L1X ToF mesafe sensörü: ızgaraya yukarıdan bakar, birikinti yüksekliğini ölçer.
- İsteğe bağlı ESP32-CAM: birikintinin türünü sınıflandırır (yaprak, plastik, çamur).
- Pil. Ağ geçidi: RPi.

**Algoritma**
1. Doluluk oranı = (boş ızgara mesafesi − ölçülen mesafe) / derinlik. Çok noktalı ToF modunda yüzeyin ne kadarının örtülü olduğu da çıkar.
2. Birikme hızı her ızgara için öğrenilir: ağaç altı, pazar yeri gibi.
3. Risk = beklenen doluluk(t_yağış) × yağış miktarı tahmini (Open-Meteo veya MGM) × havzanın eğim ve alan katsayısı × hassasiyet (alt geçit, alçak nokta).
4. Rota: risk puanlı öncelikli araç rotalama (OR-Tools). Kısıt: yağıştan önceki ekip saatleri.

**Veri**
- 5–10 ızgarada 2–3 ay ölçüm.
- Haftalık fotoğraflı elle doluluk etiketi.
- Mümkünse belediyenin geçmiş "su baskını şikâyeti" kayıtları.

**Doğrulama**
- Doluluk ölçümü: elle ölçülen doluluğa göre MAE.
- Birikme tahmini: gelecek hafta doluluğunu tahmin etme hatası.
- Risk sıralaması: gerçek su birikmesi olan noktalarla Spearman korelasyonu.
- Rota: aynı ekip saatinde riskli noktaların kaçta kaçına ulaşıldığı (simülasyon).

### Farkımız
- LoRaWAN + ultrasonik sensörle tıkanma sınıflandırması yapılmış (2024). Almanya'da sahada kullanılıyor.
- **Bulamadığım:** Yağış tahminiyle birleşik risk modeli ve yağış öncesi temizlik rotası optimizasyonu. Farkımız "ölçmek" değil, "karar vermek".

### Hipotez
- H1: Doluluk ±%15 hatayla ölçülür.
- H2: Optimize rota, sabit takvime göre aynı ekip saatinde riskli ızgaraların daha büyük kısmına ulaşır.

### Bütçe
- 8 düğüm × ~40 $ + ağ geçidi ≈ **400 $**.

### Riskler ve etik
- Sensörün çamurla kirlenmesi: koruyucu cam ve kendini kontrol (sabit referans noktası ölçümü).
- Belediye izni olmadan ızgaraya montaj yapılamaz. Belediyeyle protokol yapmak uygulanabilirlik puanını artırır.
- İnsan verisi yok.

### İlk 2 hafta
Bir kova ve ızgara düzeneğinde VL53L1X ile farklı yaprak ve çöp miktarlarında doluluk ölç, kalibrasyon eğrisi çıkar.

### Olası jüri sorusu
**"Bu rota optimizasyonu klasik bir problem, özgünlük nerede?"**
"Optimizasyon yöntemi klasik, evet. Özgünlük girdisinde: ızgara başına öğrenilen birikme hızı ve yağış tahmininden çıkan zamana bağlı risk. Mevcut sensör çalışmaları ızgarayı 'dolu/boş' diye işaretleyip bırakıyor. Biz yağmurdan önce hangi ızgaraya gidileceğine karar veriyoruz."
