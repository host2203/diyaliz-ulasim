# Alan 7: Sağlık

---

## 7.1 Diyaliz sonrası eve dönüşte araçta hasta izleme  🟢  ⭐ en güçlü aday

> **Tam hali:** `../01-diyaliz-donus-izleme.md`. O dosyada şunlar var: literatür, hipotezler AS1–AS4, mimari, Arduino ve Python kod iskeletleri, eşikler, protokoller, güvenlik ve "beklenmeyen bulgu" politikası, istatistik planı, bütçe, iş paketleri, 12 senaryo (D1–D12), 15 jüri sorusu (S1–S15), yapılmış jüri provası ve devir teslim bölümü. Burada sadece özet var.

### Ne yapıyor?
Hemodiyaliz seansından sonra servis aracıyla eve dönen hastaları ucuz bir bileklik ve araçtaki bir Raspberry Pi ile yol boyunca izliyor. Tansiyon düşmesine eşlik eden belirtiler görülürse önce hastayı, gerekirse şoförü ve koordinatörü uyarıyor. **Tansiyon ölçmüyor.**

### Sorun ve kimin sorunu?
- Diyalizde hastadan birkaç saatte litrelerce sıvı çekiliyor. Seans sonrası tansiyon düşebilir, baş dönmesi ve bayılma olabilir.
- Hemşire hastayı seans sonunda bir kez ölçüp taburcu ediyor. Merkezden eve kadar geçen sürede kimse izlemiyor. Serviste 4–6 hasta var, şoför araç kullanırken bakamıyor.
- **Kimin sorunu:** Hastalar, servis şoförü ve koordinatör, hasta yakınları, diyaliz merkezleri ve belediyeler.
- **Ölçek:** Türk Nefroloji Derneği 2024'e göre 92.461 KRT hastası. Diyaliz hasta sayısı tahminleri çelişiyor: Sağlık Bakanlığı ~70 bin (Ekim 2024), TND başkanı 85–90 bin.

### Nasıl? (özet)
**Donanım**
- Bileklik: ESP32-C3, MAX30102 (PPG), MPU6050 (ivmeölçer), "kötüyüm" butonu, titreşim motoru.
- Araç: Raspberry Pi + ikinci ivmeölçer.

**Algoritma**
1. PPG 0,5–5 Hz bant geçiren filtreden geçer, tepe noktaları bulunur.
2. 30 saniyelik pencerelerde kalp hızı, HRV (RMSSD) ve perfüzyon indeksi hesaplanır.
3. Hareket gürültüsü iki ivmeölçerle ele alınır:
   - **Bilekteki ivmeölçer NLMS adaptif filtrenin referansıdır.**
   - Araçtaki ivmeölçer gürültünün yoldan mı hastadan mı geldiğini ayırır.
   - Sinyal kalitesi düşük pencerelerde karar verilmez.
4. Değerler hastanın **kendi** seans sonu değerleriyle karşılaştırılır. Kural tabanlı risk skoru çıkar ve lojistik regresyonla karşılaştırılır.
5. Üç seviyeli uyarı: (1) hastaya titreşim, (2) şoföre sesli uyarı ve koordinatöre bildirim, (3) butona basılırsa veya skor kritikse acil.

**Veri ve doğrulama**
- Aşama 0: takım üyeleri araçta, referans oksimetreyle.
- Aşama A: sağlıklı gönüllülerde oturup kalkma testi, referans tansiyon aletiyle.
- Aşama B: diyaliz hastalarında yolculukta sadece kayıt. **Hastane etik kurulu onayı gerekir.**
- Altın standart: KDOQI tanımı (sistolikte ≥20 mmHg veya ortalama arter basıncında ≥10 mmHg düşüş) + belirtiler.
- ROC analizi, kişi bazlı çapraz doğrulama (leave-one-subject-out), AUC için bootstrap güven aralığı.

### Farkımız
- Literatürde diyaliz **sırasında** giyilebilir PPG ile izleme var (2024 MDPI makalesi, klinik çalışma kaydı, bir ABD patenti). Hepsi hasta yatakta sabitken.
- Seans **sonrasında, hareket halindeki araçta, çok hastalı** izleme bulamadım.
- **Bilmediğim:** Geçmiş TEKNOFEST ve 2242 projeleri, sistematik patent taraması, tam metinler, yolculuktaki olay sıklığı, araçta PPG'nin işe yarar olup olmadığı.
- **En büyük ekstra avantaj:** Elinde çalışan bir "Diyaliz Ulaşım" Android uygulaması var (Kotlin, Firebase, OSRM, osmdroid). Bu, uygulanabilirlik puanını ciddi artırır.

### Bütçe
- Asgari kurulum ~150–200 $, ideal ~250–400 $.
- Kesilmemesi gerekenler: doğrulanmış tansiyon aleti ve yedek bileklik.

### Riskler ve etik
- Asla AV fistül kolunda ölçüm yapma.
- Beta blokerler kalp hızı tepkisini baskılar, atriyal fibrilasyon HRV'yi bozar. Bunları dışlama ölçütü olarak yaz.
- KVKK: bir uyarı olayı sağlık verisidir. Ham veri cihazda kalır, Firebase'e sadece takma adlı uyarı olayı gider.
- Beklenmeyen bulgu politikası ve güvenlik protokolü ana dosyada yazılı.

### Şu anki aşama
**Sadece fikir ve tasarım.** Kod iskeletleri var ama hiç çalıştırılmadı. Donanım, veri, danışman, takım ve etik kurul başvurusu yok.
**Kritik ilk adım:** Tek bir bileklik yapıp (~25 $) arabada kalp hızını oksimetreyle karşılaştırmak.

### Olası jüri sorusu
**"Akıllı saat zaten bunu yapıyor, neden kendi cihazınız?"**
(Provada çalışılmış cevap:) "Akıllı saatler kalp hızı veriyor ama ham PPG verisine erişim yok. Perfüzyon indeksini ve sinyal kalitesini hesaplayamıyoruz, filtrelerine müdahale edemiyoruz. Araç titreşimi altında saatin kendi algoritması veriyi sessizce atıyor, biz ise hangi pencereyi neden attığımızı bilmek zorundayız. Ayrıca aracın ivmesini referans alan ikinci bir sensörümüz var, saatte bu yok."

---

## 7.2 ✱ Hemodiyaliz hastası için sıvı takibi yapan bardak altlığı  🟡

### Ne yapıyor?
Hastanın evindeki masaya konan bir tartı altlığı, üstüne konan her bardağı tartıyor. Bardak kaldırılıp geri konduğunda ağırlık farkından **ne kadar içildiğini** hesaplıyor. Günlük sıvı bütçesini (ör. 750 mL + idrar miktarı) takip ediyor ve kalan miktarı gösteriyor. Türkiye'ye özgü kısım: ince belli çay bardağı, kahve fincanı ve çorba gibi kapların otomatik tanınması.

### Sorun ve kimin sorunu?
- **Sorun:** Diyaliz hastasının sıvı kısıtlamasına uyması çok zor. Bir kaynağa göre hastaların sadece %30–60'ı uyabiliyor. Uyulmazsa iki seans arası kilo alımı (IDWG) artıyor, bu da seans sırasında tansiyon düşmesi, nefes darlığı ve uzun vadede kalp yükü demek.
- Hastalar günlük sıvıyı akılda tutmaya çalışıyor. Kaç bardak çay içtiğini kimse tam hatırlamıyor.
- **Kimin sorunu:** Hemodiyaliz hastaları ve yakınları, diyaliz diyetisyenleri ve hemşireleri.
- **Bağlantı:** Bu proje 7.1 ile aynı hasta grubuna hizmet ediyor. İkisi birlikte tek bir "diyaliz hasta takibi" ekosistemi olarak sunulabilir.

### Nasıl?
**Donanım (~40 $)**
- 4 adet yük hücresi (veya tek 1 kg'lık) + HX711, ESP32-C3.
- Kablosuz şarj veya USB.
- Ortam sıcaklığı sensörü (sıcak çayın buharlaşma kaybı için).
- E-ink veya küçük OLED ekran: "Bugün 420 / 750 mL".

**Algoritma: asıl zorluk burada**
1. **Olay tespiti:** Ağırlık zaman serisinde durağan platolar bulunur. Bardak konma ve kaldırma olayları ayırt edilir.
2. **İçilen miktar** = (kaldırmadan önceki ağırlık) − (geri koyduktan sonraki ağırlık). Dolu bardağın ağırlığı değil, **fark** kullanılır. Bu, kaptan bağımsız olmayı sağlar.
3. **Kap tanıma:** Boş ağırlık imzası ve dara değerinden kap türü kümelenir. Bir kez kullanıcıya "bu çay bardağı mı?" diye sorulup öğrenilir.
4. **Karıştırıcı etkenler ve çözümleri:**
   - Masaya konan başka eşya: ağırlık aralığı ve plato süresi filtresi.
   - Bardağın dökülmesi veya boşaltılması: çok hızlı ağırlık kaybı, içme sayılmaz.
   - Buharlaşma: sıcaklığa göre düzeltme, uzun süren platolarda kayma telafisi.
   - Masa dışında içilen çay: en büyük sınır. Uygulamada elle ekleme olmalı.
   - **Yemekteki gizli sıvı** (çorba, yoğurt, meyve): altlık bunu ölçemez. Sınır olarak yaz.
5. **Çıktı:** Günlük toplam, saatlik dağılım, kalan hak. Uyarı: "akşam 8'den sonra 150 mL kaldı".

**Veri ve doğrulama**
- **Aşama A (laboratuvar):** Ölçekli kapla kontrollü içme. 200+ olay. Ölçüt: olay başına hata (mL) ve günlük toplam hatası. Bland-Altman.
- **Aşama B (ev, sağlıklı gönüllüler):** 1–2 hafta. Referans: gönüllünün elle tuttuğu günlük.
- **Aşama C (hasta, etik kurul şart):** Asıl hedef ölçüt **IDWG**. Altlık kullanılan haftalar ile kullanılmayan haftalar karşılaştırılır. Tek grupta dönüşümlü desen (her hasta kendi kontrolü).

### Farkımız
- Hollanda'da MySleeve adlı bir akıllı bardak kılıfıyla yapılan randomize çalışma var, **sonuçları yayımlanmamış.**
- Telefon uygulamasıyla sıvı kaydı yapan çalışmalar var, etkileri zayıf ve karışık.
- **Bulamadığım:** Bardağı değiştirmeden, masadaki altlıkla kap türünden bağımsız ölçüm yapan bir sistem. Akıllı bardak hastaya "bu bardaktan iç" diyor. Altlık ise hastanın kendi bardağıyla çalışıyor.
- **Dürüstlük:** MySleeve çalışması yayımlanırsa farkımız daralır. Tarama sığ, mutlaka derinleştir.

### Hipotez
- H1: Laboratuvarda içme olayı başına hata ≤ ±15 mL.
- H2: Altlık kullanılan haftalarda IDWG, kullanılmayan haftalara göre düşük çıkar.

### Bütçe
- 6–8 altlık × ~45 $ ≈ **350 $** + referans tartı.

### Riskler ve etik
- **Etik kurul** gerekir (hasta katılımı).
- **Tehlikeli yanı:** Hastayı aşırı kısıtlamaya itebilir. Susuz kalmak da zararlıdır. Cihaz hedefi kendisi belirlemez, **hekimin verdiği hedefi** gösterir. Bu, raporda ve arayüzde açıkça yazılmalı.
- Su içmeyi azaltan bir "oyunlaştırma" kurma. Sadece bilgilendir.
- KVKK: içme verisi sağlık verisi sayılır. Veri yerelde tutulmalı, paylaşımda takma ad kullanılmalı.
- Masa dışı tüketim en büyük teknik sınır. Raporda "kapsama oranı" diye ölç: günlük sıvının yüzde kaçı altlıktan geçti?

### İlk 2 hafta
HX711 + yük hücresiyle bir altlık yap. Çay bardağıyla 30 içme olayı dene. Ölçülen ile gerçek miktarı karşılaştır (Bland-Altman çiz).

### Olası jüri sorusu
**"Hasta mutfakta, misafirlikte, işte de içiyor. Ölçümünüz ne işe yarar?"**
"Haklısınız, kapsama oranımız %100 değil. Bu yüzden onu bir ölçüt haline getirdik: günlük sıvının yüzde kaçının altlıktan geçtiğini ölçüyoruz. Pilotta bu oran düşük çıkarsa proje bu haliyle yürümez ve bunu raporlarız. Hedefimiz tam sayım değil, hastanın günlük tüketiminin farkına varması ve IDWG'nin düşmesi. Asıl ölçütümüz IDWG."

---

## 7.3 İnsülin kalemi kapağı: sıcaklık geçmişinden etki kaybı tahmini  🟡

### Ne yapıyor?
İnsülin kalemine takılan küçük bir kapak, insülinin maruz kaldığı sıcaklığı sürekli kaydediyor. Sadece "çok sıcak oldu" demiyor. Biriken sıcaklık maruziyetinden **tahmini etkinlik kaybını** hesaplayıp "bu kalem yaklaşık %X etkinlik kaybetmiş olabilir, doktoruna danış" diyor.

### Sorun ve kimin sorunu?
- **Sorun:** İnsülin ısıya duyarlı. Yazın arabada kalan, çantada güneşte bekleyen ya da buzdolabının yanlış yerinde donan insülin etkisini kaybedebilir. Hasta bunu anlamıyor, kan şekeri kontrolsüz gidiyor ve nedeni bilinemiyor.
- **Kimin sorunu:** Tip 1 ve insülin kullanan Tip 2 diyabet hastaları, özellikle sıcak bölgelerde, seyahat edenler ve afet bölgesindekiler.

### Nasıl?
**Donanım (~25 $)**
- ATtiny1614 veya nRF52 (çok düşük güç), TMP117 veya MAX30205 hassas sıcaklık sensörü.
- Flash bellek, hücre pil (CR2032), BLE.
- 3D baskı kapak. Sensör kaleme temas etmeli, dış havaya değil.

**Algoritma: işin özgün kısmı**
1. Sıcaklık 5–15 dakikada bir kaydedilir.
2. **Bozunma modeli:** Protein bozunması sıcaklıkla üstel hızlanır. Arrhenius denklemi kullanılır:
   `k(T) = A · exp(−Ea / (R·T))`
   Kalan etkinlik ≈ `exp(−∫k(T(t))dt)`.
3. **Parametreler nereden?** Literatürdeki insülin stabilite çalışmalarından A ve Ea değerleri alınır. **Bu değerleri doğrulamadım, bulmak projenin ilk işi.** Bulunamazsa model "göreli maruziyet skoru" olarak sunulur, mutlak yüzde verilmez.
4. **Üretici sınırlarıyla karşılaştırma:** Prospektüslerde "30 °C üstünde 28 gün" gibi kurallar var. Model çıktısı bu kurallarla birlikte gösterilir.
5. Donma tespiti: 0 °C altı, insülin için geri dönüşsüz. Ayrı ve kesin uyarı.

**Doğrulama: bu projenin kalbi**
- **Laboratuvar deneyi:** İnsülin örnekleri (veya insan insülini yerine model protein) farklı sıcaklık profillerine maruz bırakılır. Kalan etkinlik ölçülür.
  - **Ölçüm yöntemi:** HPLC ile monomer kaybı, ya da ELISA. Biyokimya veya eczacılık fakültesi iş birliği gerekir.
- Modelin tahmini ile ölçülen kayıp karşılaştırılır (korelasyon, RMSE).
- Cihazın sıcaklık doğruluğu kalibre edilmiş referansa göre ölçülür.
- Isıl gecikme: kapak dış havayı mı, kalemin içini mi ölçüyor? Isıl kütle testi yapılır.

### Farkımız
- Sıcaklık sensörlü kalem kapağı birçok patentte var (ör. US-12208251-B2).
- **Bulamadığım:** Sıcaklık geçmişinden **doğrulanmış etki kaybı tahmini** yapan bir model. Fark sadece bu kısım. Jüriye net söyle: "donanım yeni değil, model yeni".

### Hipotez
- H1: Arrhenius tabanlı tahmin, laboratuvarda ölçülen etkinlik kaybıyla anlamlı korelasyon gösterir.
- H2: Kapak, kalem içi sıcaklığını ±0,5 °C içinde temsil eder.

### Bütçe
- Cihazlar ~150 $.
- **Laboratuvar analizi asıl maliyet.** İnsülin örnekleri ve HPLC zamanı. Fakülte iş birliği olmadan bu proje yürümez.

### Riskler ve etik
- **En büyük risk:** Laboratuvar erişimi. Eczacılık veya biyokimya bölümünden danışman bul, yoksa seçme.
- **Tıbbi risk:** Cihaz "bu insülini kullanma" derse ve yanılırsa hasta tedaviyi aksatır. Bu yüzden çıktı mutlaka "doktoruna danış" şeklinde olmalı. Tanı veya tedavi kararı verme.
- Gerçek insülinle insan üzerinde deney yok. Sadece laboratuvar örnekleri. Bu yüzden etik kurul belki gerekmez, ama hasta görüşmesi yaparsanız gerekir.
- Tıbbi cihaz mevzuatı: ürünleştirme iddiasında bulunursan düzenleme gerekir. "Araştırma prototipi" de.

### İlk 2 hafta
Literatürde insülin için Arrhenius parametrelerini ara. Bulursan sentetik sıcaklık profillerinde modeli çalıştır. Bulamazsan projeyi tekrar değerlendir.

### Olası jüri sorusu
**"Yüzde kaç etkinlik kaybı dediğinizi nasıl kanıtlıyorsunuz?"**
"Model Arrhenius denklemine dayanıyor ve parametreler literatürden geliyor. Ama asıl kanıt laboratuvardan gelecek. Farklı sıcaklık profillerine maruz bıraktığımız örneklerin kalan etkinliğini HPLC ile ölçüp modelin tahminiyle karşılaştırıyoruz. Korelasyon zayıf çıkarsa mutlak yüzde vermekten vazgeçip göreli maruziyet skoruna döneriz. Bunu önden planladık."
