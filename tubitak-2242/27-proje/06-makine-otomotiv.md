# Alan 6: Makine İmalatı ve Otomotiv

---

## 6.1 Basınçlı hava kaçağı dedektörü + TL/yıl kayıp raporu  🟡

### Ne yapıyor?
Fabrikadaki basınçlı hava kaçaklarının çıkardığı ultrasonik sesi (yaklaşık 40 kHz) duyulur sese çeviriyor. Bakımcı kaçağı yönlü bir konla buluyor. Cihaz her kaçağın **büyüklüğünü** tahmin ediyor ve bunu **yıllık TL kaybına** çeviriyor. Kaçağı fotoğraf ve QR etiketiyle kaydedip "en pahalı 10 kaçak" raporu çıkarıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Basınçlı hava fabrikalardaki en pahalı enerji türlerinden biri. Kaçaklar sessizce sürekli enerji harcatıyor. Ticari ultrasonik dedektörler pahalı ve çoğu kaçağın maliyetini doğrudan göstermiyor.
- **Kimin sorunu:** KOBİ'lerin bakım ve enerji yöneticileri, OSB'ler, enerji verimliliği danışmanları.

### Nasıl?
**Donanım (~100 $)**
- 40 kHz ultrasonik alıcı (piezo transdüser) veya ultrasonik bölgeye duyarlı MEMS mikrofon.
- **Heterodin (karıştırma):** Sinyal 38 kHz yerel osilatörle karıştırılır. Örneğin 40 − 38 = 2 kHz duyulur sese iner. Analog yapılabilir (SA612 karıştırıcı) ya da ESP32'de yüksek hızlı örnekleme + dijital karıştırma ile.
- Kulaklık, parabolik veya konik yönlendirici.
- ESP32 + ekran. Telefon uygulamasında fotoğraf ve QR.

**Algoritma: kaçağın büyüklüğü ve TL karşılığı**
1. Ses seviyesi sabit bir mesafeden ölçülür (dB). Mesafe, ToF sensörüyle ya da sabit uzunlukta bir çubukla standartlaştırılır.
2. **Laboratuvar kalibrasyonu:**
   - Bilinen çaplarda delikler açılır (0,5, 1, 1,5, 2 mm).
   - Bilinen basınçta (ör. 6 bar) hem ses seviyesi hem rotametreyle gerçek debi ölçülür.
   - Buradan ses → debi eğrisi çıkar.
   - Teorik kontrol: kısılmış (choked) akış denklemi. Debi ∝ delik alanı × mutlak basınç.
3. **TL/yıl** = debi (m³/dk) × çalışma saati × kompresörün özgül gücü (kWh/m³) × elektrik birim fiyatı.
   - Özgül güç her kompresörde farklı. **Kompresörün etiketinden veya ölçümden alınmalı.** Tipik değer kullanılırsa raporda yazılmalı.
4. Rapor: kaçaklar TL kaybına göre sıralanır ve onarım öncelik listesi çıkar.

**Doğrulama**
- Laboratuvarda tahmini debinin rotametreye göre hatası (%).
- Fabrikada ticari bir dedektörle (ödünç alınabilir) karşılaştırma: aynı kaçakları bulma oranı, tespit mesafesi.
- Bir pilot fabrikada onarım öncesi ve sonrası kompresör çalışma süresi veya enerji tüketimi. Bu, en güçlü kanıttır.

### Farkımız
- 2025'te bir arXiv makalesi Arduino Nano 33 ile ucuz bir kaçak dedektörü yapmış.
- Bizim farkımız:
  - Kaçağın **büyüklüğünü kalibre ederek tahmin etmek** ve **TL kaybı** hesaplamak.
  - **Önceliklendirilmiş rapor** vermek.

### Hipotez
- H1: Laboratuvarda debi tahmini ±%30 içinde.
- H2: Pilot fabrikada onarım sonrası kompresör yükünde ölçülebilir düşüş.

### Bütçe
**~100 $** dedektör + laboratuvar düzeneği (kompresör, rotametre, vana; üniversite atölyesinde olabilir).

### Riskler ve etik
- Basınçlı hava güvenliği: göz koruması kullan, hortumları sabitle.
- Gürültülü fabrika ortamı. Ultrasonik bölgede gürültü daha az, ama metal sürtünmeleri de ultrasonik ses çıkarır.
- Fabrika erişimi gerekiyor. OSB veya KOBİ ile iş birliği kur.

### İlk 2 hafta
Ucuz bir kompresöre, hortuma iğneyle delik aç. 40 kHz alıcı ile sinyali osiloskopta ya da ESP32'de gör, heterodinle duyulur hale getir.

### Olası jüri sorusu
**"Sesten debi tahmini çok kaba değil mi?"**
"Kaba, kabul ediyoruz. Ses; mesafeye, açıya ve deliğin şekline bağlı. Bu yüzden hatayı laboratuvarda ölçüyoruz. Ama karar için kesin debi değil sıralama yeterli: hangi kaçak daha pahalı? Sıralamanın doğruluğunu da ayrıca test ediyoruz."

---

## 6.2 3D yazıcıda kamera kullanmadan, motor akımından hata tespiti  🟡

### Ne yapıyor?
3D yazıcının step motor sürücülerinin akımını ölçüyor. Akım deseninden şu hataları **kamera olmadan** ve baskı sırasında tespit ediyor:
- Nozul tıkanması
- Filament bitmesi veya kayması
- Katman kayması (X/Y ekseninde adım kaçırma)
- Baskının tablaya yapışmaması

### Sorun ve kimin sorunu?
- **Sorun:** Uzun baskılar saatlerce sürüyor. Hata erken fark edilmezse malzeme ve zaman boşa gidiyor. Kamera tabanlı sistemler ışığa ve açıya duyarlı, kapalı kasada zor çalışıyor.
- **Kimin sorunu:** Maker atölyeleri, üniversite laboratuvarları, küçük üretim yapan işletmeler (baskı çiftlikleri).

### Nasıl?
**Donanım (~100–150 $, yazıcı hariç)**
- Ekstruder ve X/Y motorlarının faz hatlarına şönt direnç + akım yükseltici (INA240), ya da ACS723 Hall sensör.
- 10–20 kHz örnekleme için ESP32-S3 veya STM32.
- Raspberry Pi'de OctoPrint/Klipper bağlantısı: G-code satırı ve hareket bilgisi senkronize edilir.

**Algoritma**
1. **G-code bağlamı:** Her an motorun ne yapması **gerektiği** (hız, ivme, ekstrüzyon miktarı) biliniyor. Akımın beklenene göre artığı kullanılır. Projenin güçlü yanı bu.
2. Özellikler: akım genliği, harmonikler, akım–komut ilişkisinin değişimi.
3. Model seçenekleri:
   - (a) Normal baskılardan öğrenilmiş artık modeli + eşik.
   - (b) Etiketli hatalarla 1D CNN.
4. **Taban çizgisi karşılaştırması:** TMC2209 gibi sürücülerin dahili **StallGuard** yük ölçümü. Jüri bunu soracaktır. Biz StallGuard'dan daha iyi olduğumuzu göstermeliyiz, ya da olmadığımızı dürüstçe söylemeliyiz.

**Veri: kasıtlı hata oluşturma**
- Tıkanma: nozul sıcaklığını düşürmek, kısmi tıkalı nozul.
- Filament bitmesi: filamenti kesmek.
- Katman kayması: başlığın yoluna yumuşak bir engel koymak, akımı düşürmek.
- Her hata türünden 20–40 baskı. Normal baskılar da toplanır.

**Doğrulama**
- Hata türü başına F1 skoru.
- **Tespit gecikmesi:** hatanın başlamasından uyarıya kadar geçen süre ve israf edilen gram.
- Baskı saati başına yanlış alarm.
- StallGuard ve kamera tabanlı bir açık kaynak çözümle (ör. Obico) karşılaştırma.

### Farkımız
- Besleme motoru akımından tıkanma tespiti patentlenmiş. StallGuard ile çarpışma algılama zaten var.
- Bizim farkımız:
  - **Çok eksenli akım + G-code bağlamı** ile katman kayması dahil birden fazla hata türü.
  - Kamera ve StallGuard ile nicel karşılaştırma.

### Hipotez
- H1: Katman kayması, oluştuktan sonra ≤3 katman içinde ≥%90 duyarlılıkla yakalanır.
- H2: G-code bağlamlı model, bağlamsız modelden anlamlı daha iyi sonuç verir.

### Bütçe
**~150 $** + filament (kasıtlı hatalı baskılar için ~50–100 $).

### Riskler ve etik
- Yazıcının elektroniğine müdahale garantiyi bozabilir. Üniversite veya kendi yazıcını kullan.
- Ölçüm devresi motor sürücüsünü bozabilir. Galvanik izolasyon kullan, deneyimli birine kontrol ettir.
- İnsan verisi yok.

### İlk 2 hafta
Ekstruder motorunun bir fazına akım sensörü tak. Normal ekstrüzyon ile nozul tıkalıyken akım dalga şeklini karşılaştır.

### Olası jüri sorusu
**"TMC sürücülerin StallGuard'ı bunu zaten yapıyor?"**
"StallGuard yük ölçüyor ve çarpışma algılıyor, doğru. Ama G-code bağlamını bilmiyor ve hata türünü ayırmıyor. Biz StallGuard'ı taban çizgisi olarak ölçüp karşılaştırıyoruz. Daha iyi değilsek bunu da raporlayacağız."

---

## 6.3 Kaynak eğitiminde ark sesi + akımdan dikiş kalitesi geri bildirimi  🟢

> **Tam hali:** `../04-kaynak-egitim-geri-bildirim.md` (ESP32 kodu, özellik çıkarma, randomize kör öğrenme deneyi, senaryolar W1–W11, 12 jüri sorusu). Burada özet var.

### Ne yapıyor?
Elektrik ark kaynağı (SMAW) öğrenen çırak veya meslek lisesi öğrencisi kaynak yaparken iki şey ölçülüyor: ark sesi (mikrofon) ve kaynak akımı (kıskaçlı Hall sensörü). Cihaz ark boyunun ve ilerleme hızının tutarlılığını tahmin ediyor. Öğrenciye **anlık** geri bildirim veriyor, örneğin "ark çok uzun" için titreşim veya ses.

### Sorun ve kimin sorunu?
- Kaynak öğrenmek, usta öğretici ve çok malzeme gerektiriyor. Öğretmen aynı anda tek bir öğrenciyi izleyebiliyor. Geri bildirim genelde kaynak bittikten sonra, dikişe bakarak veriliyor.
- **Kimin sorunu:** Meslek liseleri, MESEM'ler, İŞKUR kursları, sanayideki çıraklar.

### Nasıl? (özet)
- **Donanım:**
  - ESP32 + kıskaçlı Hall akım sensörü. Kaynak devresine temas yok.
  - Mikrofon.
  - Elektrik izolasyonu için ESP-NOW ile kablosuz aktarım.
  - Raspberry Pi'de analiz.
- **Özellikler:**
  - Akım ortalaması, varyansı, kısa devre sıklığı.
  - Ses enerjisi ve spektral özellikler.
  - Referans: IEC 60974-1'e göre geleneksel yük gerilimi U₂ = 20 + 0,04·I₂.
- **Etiket:** ISO 5817 kalite düzeylerine göre uzman değerlendirmesi + kesit inceleme.
- **Doğrulama:** Randomize ve kör öğrenme deneyi. Bir grup geri bildirimle, diğer grup geri bildirimsiz çalışır. Dikişleri, kimin yaptığını bilmeyen bir usta puanlar. SUS anketi de uygulanır.

### Farkımız
- Endüstriyel robotlarda sesle kalite sınıflandırması var. Kaynakçıya geri bildirim veren eski patentler ise sadece akım ve gerilime bakıyor.
- Ses + akımı birlikte kullanan, ucuz, **eğitim** amaçlı ve öğrenme etkisini deneyle gösteren bir sistem bulamadım.

### Bütçe ve riskler
- Detaylar ana dosyada.
- **Güvenlik:** Ark ışığı, duman, yüksek akım. Mutlaka atölye öğretmeninin gözetiminde çalış.
- Öğrenci katılımı olduğu için etik kurul ve okul izni gerekir.

### Olası jüri sorusu
**"Ark sesi atölyedeki diğer seslerle karışmaz mı?"**
"Karışabilir. Bu yüzden ses tek başına karar vermiyor. Akım sinyali sesle zaman olarak eşleştiriliyor, ark yanmıyorsa ses dikkate alınmıyor. Gürültülü atölyede başarı düşüşünü ayrıca ölçüyoruz."
