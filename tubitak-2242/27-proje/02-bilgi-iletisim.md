# Alan 2: Bilgi ve İletişim Teknolojileri

---

## 2.1 Şebeke frekansı (ENF) ile kayıt zamanı doğrulama: açık Türkiye referans veritabanı  🟡

### Ne yapıyor?
Türkiye'nin birkaç şehrinde elektrik şebekesinin frekansını sürekli kaydeden ucuz istasyonlar kuruyor. Bunlardan **açık ve sürekli** bir referans veritabanı oluşturuyor. Bir ses veya video kaydındaki şebeke uğultusunu bu veritabanıyla karşılaştırıp kaydın **ne zaman** çekildiğini ve **kesilip biçilip biçilmediğini** doğruluyor.

### Sorun ve kimin sorunu?
- **Sorun:** Kurgulanmış veya tarihi yanlış gösterilen ses ve video kayıtları ayırt edilemiyor.
- **Kimin sorunu:** Teyit platformları, gazeteciler, adli bilişim uzmanları, avukatlar.

### Nasıl?
**Temel fikir:** Şebeke frekansı 50 Hz etrafında sürekli küçük dalgalanmalar yapar, örneğin 49,98 ile 50,02 Hz arası. Bu dalgalanma aynı senkron şebekede her yerde neredeyse aynıdır. Kayıtlara uğultu olarak siner ve bir **zaman parmak izi** oluşturur.

**Donanım (bir istasyon, ~60 $)**
- **Güvenlik:** Şebekeye doğrudan bağlanmıyoruz. Hazır bir 9–12 V AC prize takılan adaptör yalıtımı sağlar. Öğrenci 220 V'a dokunmaz.
- Gerilim bölücü ve karşılaştırıcı ile sıfır geçiş tespiti. ESP32 zamanlayıcı kesmesiyle periyot ölçümü.
- GPS modülünün PPS çıkışı ile hassas zaman damgası.
- Wi-Fi ile sunucuya 1 saniyelik frekans değerleri gider.

**Algoritma**
1. **Referans:** Her saniye için frekans hesaplanır. Sıfır geçişlerinde doğrusal enterpolasyon yapılır.
2. **Kayıttan ENF çıkarma:**
   - Ses 1 kHz'e indirilir.
   - 50 / 100 / 150 Hz çevresinde bant geçiren filtre uygulanır.
   - Uzun pencereli STFT alınır (8–16 s pencere, 1 s adım).
   - Tepe frekansı karesel enterpolasyonla bulunur.
   - Harmonikler ağırlıklı olarak birleştirilir.
3. **Video:** CMOS kameraların satır satır taraması (rolling shutter), ışığın 100 Hz titreşimini görüntüye işler. Literatürde bundan ENF çıkarma yöntemleri var.
4. **Eşleştirme:** Kayan pencereyle normalize çapraz korelasyon yapılır. Güven, birinci ve ikinci tepe arasındaki orandan hesaplanır.
5. **Kurgu tespiti:** Kesme noktalarında ENF fazında süreksizlik oluşur. Faz takibiyle bu noktalar işaretlenir.

**Veri**
- En az 3 şehirde 3–6 ay referans kaydı.
- Bilinen zamanlarda kendi test kayıtlarımız: 1, 5, 10 ve 30 dakika uzunlukta. Prize takılı ve pille çalışan cihazlarla.

**Doğrulama**
- Kayıt uzunluğuna göre doğru zamanı bulma oranı ve zaman hatası.
- Yapay olarak kesilmiş kayıtlarda kesme noktası bulma: duyarlılık ve yanlış alarm oranı.
- Şehirler arası referans tutarlılığı.

### Farkımız
- **Düzeltme hatırlatması:** İlk listede "Türkiye'de yok" demiştim, yanlıştı. Uludağ Üniversitesi'nde bir tez ve Vatansever–Dirik makaleleri var. Avrupa'daki bir veri setinde Türkiye ölçümleri de var.
- **Bulamadığım:** Sürekli çalışan, **açık**, çok noktalı bir Türkiye referans veritabanı ve herkesin kullanabileceği bir doğrulama aracı.
- Farkımız yöntemde değil, **altyapıda ve erişilebilirlikte**. Bunu jüriye açıkça söyle.

### Hipotez
- H1: Prize takılı cihazla yapılan 10 dakikalık kayıtlarda zaman ≥%90 doğrulukla bulunur.
- H2: Şehirler arası referans korelasyonu >0,95'tir.

### Bütçe
- 3–4 istasyon × ~60 $ + sunucu (RPi) ~80 $ ≈ **300 $**.

### Riskler ve etik
- Pille çalışan cihazların kayıtlarında ENF zayıf olabilir veya hiç olmayabilir. Bu yöntemin bilinen bir sınırı, raporda açıkça yaz.
- Adli kullanım iddiasında bulunma, "araştırma ve ön doğrulama aracı" de.
- İnsan verisi yok. Etik kurul gerekmez.

### İlk 2 hafta
Tek istasyon kur. Aynı odada laptopla 10 dakikalık ses kaydı al. Kayıttaki ENF'yi referansla üst üste çiz.

### Olası jüri sorusu
**"Bu yöntem 2000'lerden beri biliniyor, özgünlük nerede?"**
"Haklısınız, yöntem bilinen bir adli yöntem. Biz yöntemi değil, Türkiye için eksik olan açık ve sürekli referans altyapısını kuruyoruz. Ayrıca bunu kurgu tespitiyle birlikte kullanılabilir bir araca dönüştürüyoruz. Başarıyı zaman bulma doğruluğu ve kesme tespiti oranıyla ölçüyoruz."

---

## 2.2 ✱ Türk evlerine özgü cihazlar için tek noktadan enerji ayrıştırma (NILM) ve açık veri seti  🟡 (sığ tarama)

> Bu fikir için ayrı bir tarama yapmadım. NILM (Non-Intrusive Load Monitoring) dünyada çok çalışılmış bir alan. Aşağıdaki "farkımız" kısmı bir **varsayım**, önce tara.

### Ne yapıyor?
Evin ana elektrik hattına tek bir akım sensörü takıyor. Hangi cihazın ne zaman ve ne kadar çalıştığını ayrıştırıyor. Odak noktası, yabancı veri setlerinde olmayan **Türk evlerine özgü cihazlar:** çay makinesi veya semaver, kombinin sirkülasyon pompası, elektrikli soba, ütü, çamaşır ve bulaşık makinesinin Türkiye'de yaygın programları. Ayrıca bu cihazlar için **açık bir Türkiye veri seti** yayınlıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Evler fatura dışında enerjinin nereye gittiğini bilmiyor. Hazır NILM modelleri yabancı evlerde (ABD, İngiltere) eğitildiği için Türk evlerindeki cihazları iyi tanımayabilir.
- **Kimin sorunu:** Hane halkı, enerji verimliliği danışmanları, dağıtım şirketleri.

### Nasıl?
**Donanım**
- Ana hatta kıskaçlı (split-core) SCT-013 akım trafosu. Kablo kesilmez, elektrikçi takar.
- Gerilim referansı için AC adaptör (yalıtımlı).
- ESP32 ile 2–4 kHz örnekleme.
- Etiket toplamak için 6–8 cihaza akıllı priz (alt ölçüm).

**Algoritma**
1. Olay tespiti: aktif güçte ani değişimler.
2. Olay başına özellikler:
   - ΔP ve ΔQ.
   - Harmonik genlikler.
   - Açılma anı akım dalga şekli.
   - Süre.
3. Sınıflandırma ve ayrıştırma. Üç yöntem karşılaştırılır:
   - (a) Kural ve kümeleme.
   - (b) Seq2point CNN (literatürde yaygın).
   - (c) ESP32 üzerinde çalışan küçük bir model (TinyML). Bilgisayar mühendisliği katkısı burada.
4. Transfer öğrenme: yabancı veri setinde (UK-DALE, REDD) eğitilmiş modelin Türk evlerinde başarısı, kendi verimizle ince ayarın etkisi.

**Veri**
- 5–10 evde 4–8 hafta toplanır.
- Akıllı prizler etiket verir.
- Veri anonimleştirilip açık lisansla yayınlanır.

**Doğrulama**
- Cihaz başına enerji hatası (%).
- Olay sınıflandırmada F1 skoru.
- Yabancı modele karşı iyileşme miktarı.
- Mikrodenetleyicide bellek ve gecikme.

### Farkımız (varsayım, doğrula)
- NILM yöntemleri yeni değil.
- Fark iki yerden gelebilir:
  - Türk evlerine özgü bir açık veri seti.
  - Yabancı modelin buraya transferinin ölçülmesi.
- Önce DergiPark'ta "NILM Türkiye veri seti" taraması yap. Bulursan bu fikir 🔴 olur.

### Hipotez
- H1: Yabancı veriyle eğitilmiş model Türk cihazlarında belirgin düşük başarı gösterir.
- H2: Yerel veriyle ince ayar, F1 skorunu anlamlı artırır.

### Bütçe
- Ev başına ~40 $ ölçüm + ~60 $ akıllı priz → 6 ev ≈ **600 $**. Akıllı priz sayısı azaltılabilir.

### Riskler ve etik
- **KVKK:** Enerji verisi evdeki yaşam düzenini ele verir (ne zaman uyandığı, evde olup olmadığı). Açık rıza alınmalı, veri yayınlanmadan önce zaman kaydırma ve anonimleştirme yapılmalı.
- Etik kurul gerekebilir (insan katılımcı, ev verisi). Danışmanına sor.
- Elektrik güvenliği: sensörü yetkili elektrikçi takmalı.

### İlk 2 hafta
Kendi evinde SCT-013 + ESP32 ile ölçüm yap. Çay makinesi, ütü ve kombi pompasının açılma imzalarını çiz.

### Olası jüri sorusu
**"NILM için onlarca açık veri seti var, sizinki neden gerekli?"**
"Var, ama çoğu ABD ve Avrupa evlerinden. Biz yabancı modellerin Türk evlerindeki cihazlarda ne kadar düştüğünü ölçüyoruz. Bu boşluğu kapatan açık bir veri seti yayınlıyoruz. Önce bu düşüşü sayıyla gösteriyoruz, sonra yerel verinin ne kadar düzelttiğini."

---

## 2.3 ✱ Ucuz hava kalitesi sensörünün kalibrasyon kaymasını mikrodenetleyici üzerinde kendi tespit etmesi  🟡

### Ne yapıyor?
Sahadaki ucuz hava kalitesi sensörleri (PM2.5, CO₂, gaz sensörleri) zamanla kayar ve yanlış ölçmeye başlar. Bu proje, cihazın **kendi içinde**, buluta veri göndermeden, "artık ölçümlerime güvenme, kalibrasyon gerekiyor" diyebilmesini sağlıyor. Her ölçümün yanına bir güven puanı ekliyor.

### Sorun ve kimin sorunu?
- **Sorun:** Okullara, belediyelere ve köylere ucuz sensörler dağıtılıyor. Kayma fark edilmezse aylarca yanlış veri toplanıyor ve kararlar bu veriyle veriliyor.
- **Kimin sorunu:** Belediyeler, okullar, vatandaş bilimi ağları, araştırmacılar.

### Nasıl?
**Donanım (bir düğüm, ~70 $)**
- ESP32-S3.
- SCD41 (CO₂ + sıcaklık + nem).
- İki adet PM sensörü: SPS30 ve PMS5003. İki farklı sensör birbirini kontrol eder.
- MOx gaz sensörü (BME688).

**Algoritma (mikrodenetleyici üzerinde)**
1. **İlişki modeli:** Sensörler arası normal ilişkiler öğrenilir. Örnekler: iki PM sensörünün oranı, nemin PM'e etkisi, CO₂'nin gece minimumu.
2. **Artık (residual):** Gerçek ölçüm ile modelin tahmini arasındaki fark.
3. **Kayma tespiti:** Artıklar üzerinde CUSUM veya Page-Hinkley testi. Karşılaştırma için mikrodenetleyiciye sığan küçük bir otomatik kodlayıcı (autoencoder) ile yeniden oluşturma hatası.
4. **Bilinen sıfır anları:** Boş bir sınıfta gece CO₂ dış ortam seviyesine yaklaşır (yaklaşık 420 ppm). Bu, doğal bir referans noktasıdır.
5. **Çıktı:** Her ölçüm için güven puanı ve "kalibrasyon gerekli" bayrağı.

**Veri**
- Düğümler, Çevre Bakanlığı'nın resmi hava kalitesi istasyonunun yanına konur. Resmi veriler (havaizleme.gov.tr) referans olur.
- Gerçek kayma birkaç ayda oluşmayabilir. Bu yüzden **kontrollü kayma** da yaratılır:
  - Sensör girişine kısmi filtre.
  - Sıcak ortamda yaşlandırma.
  - Yazılımla eklenen sentetik kayma.

**Doğrulama**
- Tespit gecikmesi: kayma başladıktan kaç gün sonra yakalandı.
- Ayda yanlış alarm sayısı.
- Mikrodenetleyicide bellek (KB), işlem süresi (ms) ve enerji (mJ).
- Sunucu tarafında çalışan aynı algoritmaya göre başarı farkı.

### Farkımız
- Literatürde kayma tespiti genelde **sunucuda** yapılıyor (örneğin 2024 tarihli NO₂ çalışması).
- Mikrodenetleyici üzerinde kalibrasyon modelleri (SCARE, 2025) var, ama hedefleri kalibrasyon. Kendi kendine kayma tanısı değil.
- **Bulamadığım:** Sahadaki düğümün kendi kaymasını, enerji bütçesi içinde kendi tespit etmesi. Bir aramada "boşluk gerçek görünüyor" sonucu çıktı, ama tarama sığ.

### Hipotez
- H1: Sentetik %20 kayma, ≤7 gün içinde ayda ≤1 yanlış alarmla yakalanır.
- H2: Mikrodenetleyicideki algoritma, sunucudakine yakın başarı verir ve <50 KB bellek kullanır.

### Bütçe
- 5 düğüm × ~70 $ ≈ **350 $**.

### Riskler ve etik
- Resmi istasyonun yanına kurulum için il müdürlüğünden izin gerekir. Alternatif: üniversitenin kendi referans cihazı.
- İnsan verisi yok. Etik kurul gerekmez.
- "Sosyal etki" kısmı zayıf görünebilir. Okul ağları üzerinden anlat: yanlış veri, yanlış havalandırma kararı demek.

### İlk 2 hafta
İki PM sensörünü yan yana çalıştır. Birinin girişini kısmen kapat. Oran artığında CUSUM'un bu değişimi ne kadar sürede yakaladığını göster.

### Olası jüri sorusu
**"Neden bulutta yapmıyorsunuz, daha kolay olmaz mı?"**
"Kolay olur, ama köydeki veya okuldaki düğümün her zaman interneti yok. Veri gönderimi pilin en büyük tüketicisi. Cihaz kendi güvenini bilirse sadece güvenilir veriyi gönderir. Biz bunun bellek ve enerji maliyetini ölçüyoruz ve sunucu sürümüyle başarıyı kıyaslıyoruz."
