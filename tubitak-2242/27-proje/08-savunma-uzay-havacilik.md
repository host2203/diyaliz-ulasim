# Alan 8: Savunma, Uzay ve Havacılık

> **Uyarı:** Bu alandaki projelerde savunma sanayisiyle ilgili kısıtlar olabilir. Hiçbiri silah, hedefleme veya saldırı sistemi değil. Üçü de tespit ve güvenlik tarafında. Yine de danışmanınla izin ve kısıt durumunu konuş.

---

## 8.1 ✱ Küçük İHA kanadında ucuz kapasitif buzlanma sensörü  🟡

### Ne yapıyor?
Küçük insansız hava araçlarının (İHA) kanat ön kenarına gömülen ince, ucuz bir sensör. Buz oluşmaya başladığını ve ne kadar biriktiğini ölçüyor. Ayrıca havadaki sıvı su miktarını (LWC) tahmin ediyor. Pilota veya uçuş kontrolcüsüne "buzlanma başladı, in veya ısıtıcıyı çalıştır" diyor.

### Sorun ve kimin sorunu?
- **Sorun:** Küçük İHA'lar bulut içinde veya çiseleyen yağmurda hızla buzlanır. Buz kanadın şeklini bozar, taşıma kuvveti düşer, ağırlık artar ve araç düşer. Büyük uçaklardaki buzlanma dedektörleri İHA için çok büyük, ağır ve pahalı.
- **Kimin sorunu:** Tarımsal ve haritacılık İHA operatörleri, kargo İHA projeleri, savunma sanayisi, meteoroloji İHA'ları.

### Nasıl?
**Donanım (~60 $)**
- **Sensör:** İnce bir PCB üzerinde iç içe geçmiş tarak elektrotlar (interdigitated). Kanat ön kenarına yüzeyle aynı hizada yapıştırılır. Aerodinamiği bozmaz.
- Kapasite ölçümü: FDC2214 (24 bit, çok hassas, I2C) veya AD7746.
- Yüzey sıcaklığı: ince film NTC veya PT100.
- Küçük bir ısıtıcı (buz çözme ve ölçüm için), MOSFET sürücü.
- ESP32 veya STM32, uçuş kontrolcüsüne MAVLink ile bağlanır.

**Algoritma: işin özü**
1. **İki frekanslı ölçüm.** Suyun dielektrik sabiti ~80 ve frekansla pek değişmez. Buzun dielektrik sabiti düşük frekansta ~90 civarındayken yüksek frekansta ~3'e düşer. Bu fark **su, buz, kuru yüzey ve kar**'ı ayırt etmeyi sağlar. Politecnico di Torino çalışması bunu yol yüzeyleri için göstermiş.
2. **Kalınlık:** Kapasite, biriken buz kalınlığıyla değişir. Ama elektrot alanının ötesinde doyuma gider. Kalibrasyon eğrisi laboratuvarda çıkarılır.
3. **LWC tahmini:** Isıtıcı sabit güçte çalıştırılır. Buz oluşum hızı birim zamandaki kapasite değişiminden bulunur. Buradan havadaki sıvı su miktarı tahmin edilir.
4. **Isıtmalı/ısıtmasız döngü:** Sensör periyodik olarak ısınıp temizlenir, sonra yeniden birikimi ölçer. Bu, sürekli bir "birikim hızı" ölçümü verir.
5. Uyarı eşikleri: birikim hızı × uçuş süresi tahmini.

**Veri ve doğrulama**
- **Buzlanma tüneli olmadan nasıl test edilir?** Asıl sorun bu.
  - **(a) Dondurucu + püskürtme düzeneği:** Derin dondurucunun içine bir fan ve ultrasonik nemlendirici veya ince püskürtücü konur. Aşırı soğumuş damlacıklar kanat parçasına çarpar. Tam bir buzlanma tüneli değil, ama tekrarlanabilir buz birikimi üretir. Bu, projenin en yaratıcı kısmı olabilir.
  - **(b) Referans ölçüm:** Buz kalınlığı kumpasla ölçülür, fotoğrafla belgelenir, eriyen buz tartılır.
  - **(c) Kontrollü sıcaklık rampaları:** Kuru, ıslak, buzlu, karlı durumların ayrımı.
- **Uçuş testi:** Soğuk havada (sıfırın altında, nemli) gerçek uçuş. Güvenli bir alanda ve izinle.

**Doğrulama ölçütleri**
- Durum sınıflandırma doğruluğu (kuru / ıslak / buz / kar).
- Buz kalınlığı tahmininin kumpasa göre hatası (mm).
- Tespit gecikmesi: buz oluşmaya başladıktan kaç saniye sonra.
- Ağırlık (g), güç tüketimi (mW) ve kalınlık (mm). İHA için bunlar kritik.

### Farkımız
- Booz Allen patenti (US10822097) kapasitif sensör + ısıtıcı + süperhidrofobik kaplamayı İHA için birleştiriyor. **En yakın çalışma bu.**
- Oklahoma State'te küçük İHA kanadına gömülü ucuz buzlanma ve LWC sensörü posteri var (2024). Onların yöntemi 40 °C'de tutulan bir ısıtıcı elemanı izlemek.
- NASA'nın CIWIS'i kapasitif empedans kullanıyor, uçak yüzeyleri için.
- **Kalan boşluk:** Çift frekanslı kapasitif ayrımın küçük İHA'da, ucuz parçalarla ve evde kurulabilir bir test düzeneğinde doğrulanması. Fark dar. Jüriye "patent var ama ürün yok ve doğrulama açık" diye anlat.
- **Dürüstlük:** Bu, listedeki en zayıf özgünlüklerden biri. Ticari bir ürün çıkarsa 🔴 olur.

### Hipotez
- H1: Çift frekanslı ölçüm, kuru/ıslak/buzlu durumları ≥%90 doğrulukla ayırır.
- H2: Buz kalınlığı 0–3 mm aralığında ±0,5 mm hatayla tahmin edilir.

### Bütçe
- Sensör ve elektronik ~150 $.
- Test düzeneği (dondurucu ikinci el, fan, püskürtücü) ~150 $.
- Toplam **~300 $**. İHA varsa iyi, yoksa sadece kanat parçasıyla da çalışılır.

### Riskler ve etik
- **Uçuş güvenliği:** Buzlanmada kasten uçmak tehlikeli. Küçük ve ucuz bir araç kullan, boş alanda uç, SHGM kurallarına uy, izin al.
- Buzlanma tüneli yoksa sonuçlar gerçek buzlanma koşullarını tam temsil etmez. Bunu sınır olarak yaz.
- Kışa bağımlı. Dondurucu düzeneği bu riski azaltır.
- İnsan verisi yok.

### İlk 2 hafta
Tarak elektrotlu bir PCB tasarla ve yaptır (ya da bakır bantla elle yap). FDC2214 ile kuru, ıslak ve buzlu durumlarda iki frekansta kapasite oku. Üçünün ayrıştığını göster.

### Olası jüri sorusu
**"Buzlanma tüneliniz yok, nasıl doğruluyorsunuz?"**
"Yok, bunu baştan söylüyoruz ve bir sınır olarak yazıyoruz. Dondurucu içinde püskürtmeli bir düzenekle tekrarlanabilir buz birikimi üretiyoruz. Referansımız kumpasla ölçülen kalınlık ve eriyen buzun kütlesi. Bu, gerçek bulut koşullarını temsil etmiyor ama sensörün ayrım yeteneğini ölçmeye yetiyor. Gerçek koşul testi için soğuk havada uçuş yapıyoruz."

---

## 8.2 ✱ Uçağa tutulan lazerin kaynağını ucuz kameralarla bulma  🟡

### Ne yapıyor?
Havalimanı yaklaşma koridoruna iki veya üç ucuz kamera istasyonu konuyor. Biri uçağa lazer tuttuğunda, lazerin havada bıraktığı iz (saçılan ışık) kameralarda görünüyor. İki istasyonun görüntüsünden üçgenleme yapılarak lazerin **nereden atıldığı** bulunuyor ve koordinat olarak raporlanıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Yere yakın alçalma sırasında kokpite tutulan lazer, pilotun geçici olarak görmesini engelleyebilir. Bu, bütün dünyada bildirilen gerçek bir olay türü. Olay rapor ediliyor ama kaynağı neredeyse hiç bulunamıyor.
- **Kimin sorunu:** Pilotlar, havalimanı güvenliği, DHMİ, SHGM, emniyet birimleri.
- **Türkiye'de kaç olay oluyor, bunu bilmiyorum.** SHGM veya DHMİ verisinden kontrol et.

### Nasıl?
**Donanım (~400–600 $, iki istasyon)**
- Her istasyonda:
  - Raspberry Pi 5 + **HQ kamera** veya Pi Global Shutter kamera. Ucuz olanı budur.
  - Geniş açı lens.
  - **Dar bant geçiren filtre:** 532 nm (yeşil) için. Yeşil lazer işaretçiler en yaygın tür.
  - GPS ile zaman senkronizasyonu (PPS) ve konum.
  - IMU veya sabit montaj ile yönelim kalibrasyonu.
- İki istasyon arasında birkaç yüz metre ile birkaç kilometre baz uzunluğu.

**Algoritma**
1. **İz tespiti:** Uzun pozlamalı kareler çekilir. Lazer, kareye bir **çizgi (streak)** olarak düşer. Hough dönüşümü veya çizgi tespiti ile bulunur. Arka plan farkı alınır.
2. **Gürültü ayırma:** Uçak ışıkları, araba farları, yıldızlar ve meteorlar. Ayırıcı özellikler: dalga boyu (filtre sayesinde), çizginin düzlüğü, süresi, renk saflığı.
3. **Yön (bearing):** Çizginin kameradaki konumundan, kamera kalibrasyonu (iç parametreler) ile uzaydaki bir **düzlem** elde edilir. Lazer ışını bu düzlemin içindedir.
4. **Üçgenleme:** İki istasyonun düzlemi kesişir. Kesişim, ışının doğrusunu verir. Işının yer ile kesiştiği nokta kaynaktır.
5. **Belirsizlik:** Kalibrasyon hatası, zaman senkronizasyon hatası ve baz uzunluğundan konum belirsizliği hesaplanır (hata elipsi).

**Veri ve doğrulama**
- **Kontrollü deney:** Bilinen GPS koordinatlarından, **güvenli ve düşük güçlü** bir lazer (sınıf 2, <1 mW, yeşil) **gökyüzüne değil**, boş bir alanda yukarı doğru değil, yatay veya kontrollü bir yöne tutulur. Kamera istasyonları bunu bulmaya çalışır.
- **Önemli:** Gerçek bir uçağa asla lazer tutulmaz. Bu suçtur ve ölümcül sonuçları olabilir. Test tamamen havacılık trafiğinden uzak, kapalı bir alanda, izinle yapılır.
- Ölçüt: tahmin edilen konum ile gerçek GPS konumu arasındaki hata (metre), mesafeye göre.
- Tespit duyarlılığı: lazer gücü ve mesafeye göre.
- Yanlış alarm: gece boyunca kaç yanlış iz.

### Farkımız
- MIT Lincoln Laboratory'nin **LASSOS** sistemi tam olarak bunu yapıyor. Boston Logan'da test edilmiş, kaynağı ~30 saniyede bulabiliyor, 8,9 deniz mili menzili var.
- **Ama:** LASSOS soğutmalı, astronomi sınıfı CCD kameralar kullanıyor. Bir sunumda ağ maliyeti **onlarca milyon dolar** olarak geçiyor.
- **Kalan boşluk:** Aynı prensibin **ucuz, hazır parçalarla** (Pi kamera + filtre) ne kadar işe yaradığını ölçmek. Fark "yeni fikir" değil, **"ne kadar ucuza iner"**.
- Jüriye bunu açıkça söyle: "Fikir MIT'nin, bizim sorumuz bunun ucuz hali mümkün mü."
- Bu dürüstlük aslında iyi bir yöntem hikâyesi: kaç metre hata, hangi mesafede, hangi kamerayla?

### Hipotez
- H1: 1 km mesafedeki bir lazer kaynağı, ucuz kameralarla 50 m'den iyi hatayla bulunur.
- H2: Dar bant filtre, gece yanlış alarm sayısını filtresiz duruma göre belirgin azaltır.

### Bütçe
- 2 istasyon × ~250 $ (Pi 5, HQ kamera, lens, 532 nm filtre, GPS) ≈ **500 $**.
- Filtre maliyetine dikkat: dar bant girişim filtresi 50–150 $ olabilir.

### Riskler ve etik
- **En büyük risk hukuki ve etik.** Lazerle test yaparken:
  - Asla uçak, araç veya insana doğrultma.
  - Düşük sınıf (sınıf 2) lazer kullan.
  - Emniyet ve varsa havalimanı yetkilisine önceden bildir.
  - Danışmanın ve üniversitenin yazılı onayını al.
- Kamera gökyüzüne bakıyor ama yere de bakabilir. **Mahremiyet:** insanlar görüntüye girerse KVKK devreye girer. Kamerayı yukarı doğru konumla, kayıt sadece iz tespit edildiğinde tutulsun, yüz görünen kareler silinsin.
- Gece çalışma, güvenlik ve lojistik sorun olabilir.
- Havalimanı yakınına kurulum izni çok zor. Prototip aşamasında havalimanından uzak bir alanda çalış.

### İlk 2 hafta
Pi HQ kamera + 532 nm filtre ile karanlıkta, 100 m uzaktan tutulan düşük güçlü yeşil lazerin izini görüntüle. Hough ile çizgiyi otomatik bulduğunu göster.

### Olası jüri sorusu
**"MIT bunu zaten yapmış ve milyonlar harcamış, siz 500 dolarla ne yapacaksınız?"**
"Aynı şeyi yapamayacağız, bunu kabul ediyoruz. Sorumuz başka: aynı prensip ucuz donanımla hangi mesafe ve hangi hatayla çalışır? Cevabı ölçüp rapor edeceğiz. Sonuç 'yetersiz' çıksa bile bu bir bulgu olur; şu an bu soruya açık bir cevap bulamadık."

---

## 8.3 Hastane heliportu / küçük İHA pistinde yabancı cisim (FOD) tespiti  🟡⁻

> **Uyarı:** Bu, listedeki en zayıf özgünlüğe sahip proje. Jüri "bu zaten var, sadece ucuzu" diyebilir. Diğer iki seçenek daha güçlü.

### Ne yapıyor?
Hastane heliportuna veya küçük bir İHA pistine kurulan kamera ve radar, piste düşen yabancı cisimleri (vida, taş, plastik parça, kuş leşi, buz parçası) tespit edip personele haber veriyor.

### Sorun ve kimin sorunu?
- **Sorun:** Piste düşen küçük parçalar, pervane veya motora girerse ciddi hasar verir. Helikopter pistinde ayrıca rotor rüzgârı cisimleri savurur, bu da yaralanma riskidir. Büyük havalimanlarında otomatik FOD sistemleri var ama milyonlarca dolar. Küçük pistlerde kontrol gözle yapılıyor.
- **Kimin sorunu:** Hastane heliportu sorumluları, ambulans helikopter ekipleri, İHA operatörleri, küçük havaalanları.

### Nasıl?
**Donanım (~300 $)**
- Raspberry Pi 5 + 2 adet kamera (farklı açı) ya da 1 kamera + pan-tilt.
- mmWave radar (ör. TI IWR6843 veya daha ucuz 24 GHz modül).
- Gece için kızılötesi aydınlatma.
- Yüksek bir direk veya bina kenarına montaj.

**Algoritma**
1. **Referans görüntü farkı:** Boş pistin referans görüntüsü. Yeni kare ile fark alınır.
2. **Ortam değişimine dayanıklılık:** Gölge hareketi, ıslanma, kar, yaprak. Bunlar en büyük yanlış alarm kaynağı. Çözümler:
   - Gölgeyi renk sabitliği ile bastırma.
   - Zaman içinde kalıcı olan farkları seçme (bir kare değil, 5 dakika).
   - Radar ile teyit: metal cisimler radar kesitinde belirgindir.
3. **Sınıflandırma:** Tespit edilen nesne küçük bir CNN ile sınıflandırılır: metal parça, taş, organik (yaprak, kuş), gölge.
4. **Konum:** Kamera kalibrasyonu ile piste göre metre cinsinden koordinat.
5. **Radar + kamera füzyonu:** Radar metali, kamera her şeyi görür. İkisinin birleşimi yanlış alarmı düşürür.

**Veri ve doğrulama**
- Kontrollü test: bilinen boyutlarda cisimler (5, 10, 20, 40 mm) piste bilinen konumlara yerleştirilir.
- Farklı koşullar: gündüz, gece, yağmur, ıslak zemin, kar.
- Ölçütler:
  - Boyuta göre tespit oranı (en küçük tespit edilebilen cisim).
  - Konum hatası (m).
  - **Saatte yanlış alarm.** Bu sistemin kullanılabilirliğini belirleyen asıl sayı.
  - Tespit süresi.

### Farkımız
- Dron kamerası, dron radarı, sabit mmWave radar ve AB'nin FODBASA projesi var.
- IEEE'de İHA + yapay zekâ ile FOD çalışmaları var.
- **Kalan fark sadece "ucuz ve küçük pist için".** Bu zayıf.
- **Güçlendirme yolu:** Hastane heliportuna odaklan. Orada ek bir sorun var: rotor rüzgârının savurabileceği cisimler (hafif plastik, örtü, tıbbi atık). Bunlar FOD literatüründe metal parçalar kadar çalışılmamış olabilir. Ayrıca heliport genelde bina çatısında, bu da farklı bir geometri. Bu açıyı taradıktan sonra karar ver.

### Hipotez
- H1: 20 mm ve üstü cisimler ≥%90 duyarlılıkla ve saatte <1 yanlış alarmla tespit edilir.
- H2: Radar füzyonu, sadece kameraya göre yanlış alarmı anlamlı azaltır.

### Bütçe
**~300 $**.

### Riskler ve etik
- **Erişim:** Hastane heliportuna kurulum izni almak zor. Alternatif: üniversite kampüsünde sahte bir pist alanı.
- Aktif heliportta çalışmak tehlikeli ve izne tabi.
- Kamera pisti izliyor, insanlar (sağlık personeli, hasta) görüntüye girer. **KVKK:** yüz bulanıklaştırma, kayıt tutmama, sadece nesne tespiti yapma.
- Gerçek hava koşullarını beklemek zaman alır.

### İlk 2 hafta
Kampüste bir asfalt alana kamera kur. 10 farklı cismi bilinen konumlara koy. Gölge hareketi altında yanlış alarm sayısını ölç. Bu sayı yüksekse projenin zorluğunu erken gör.

### Olası jüri sorusu
**"FOD sistemleri zaten var, farkınız sadece fiyat mı?"**
"Büyük ölçüde evet, bunu kabul ediyoruz ve bu yüzden bu proje bizim ilk tercihimiz değil. Eklemeye çalıştığımız şey hastane heliportuna özgü olan: rotor rüzgârının savurabileceği hafif cisimler ve çatı geometrisi. Eğer tarama bunun da yapıldığını gösterirse bu fikri bırakırız."
