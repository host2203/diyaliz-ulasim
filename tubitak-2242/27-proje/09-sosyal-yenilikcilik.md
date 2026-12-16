# Alan 9: Sosyal Yenilikçilik ve Girişimcilik

---

## 9.1 ✱ Mahalle fırınında ekmek israfını azaltan raf tartısı + pişirme önerisi  🟡

### Ne yapıyor?
Mahalle fırınının ekmek raflarının altına tartı konuyor. Gün boyunca **saat saat kaç ekmek satıldığını** kendiliğinden ölçüyor. Buna hava durumu, gün, okul ve maç takvimi, maaş günü gibi bilgileri ekleyip "yarın saat 16'da 40 değil 25 ekmek çıkar" gibi bir pişirme planı öneriyor. Gün sonunda kalan ekmek için de hatırlatma yapıyor: askıda ekmek, gıda bankası veya hayvan barınağı.

### Sorun ve kimin sorunu?
- **Sorun:** Fırınlar satamayacakları ekmeği de pişiriyor, çünkü raf boş görünsün istiyorlar. Kaynaklara göre Avrupa'da satılmayan ekmek üretimin %5–10'u; bir başka kaynak sektörde %36'ya varan bir israf oranından söz ediyor (bu ikinci rakam yüksek, doğrula). Her ekmek un, su, enerji ve emek demek.
- **Kimin sorunu:** Küçük fırın işletmecileri (kâr marjı dar), tüketiciler, çevre (gıda israfı ve karbon), gıda bankaları.
- **Türkiye bağlamı:** Türkiye'de kişi başı ekmek tüketimi yüksek, israf da. TMO'nun "Ekmek İsrafını Önleme Kampanyası" verileri raporda kullanılabilir. Rakamları kontrol et.

### Nasıl?
**Donanım (~120 $, bir fırın)**
- Raf başına yük hücresi takımı (4 adet, 50 kg) + HX711. 3–5 raf.
- ESP32, Wi-Fi.
- Küçük ekran veya tablet: fırıncıya sabah planı gösterir.
- Mevcut yazarkasa varsa oradan veri çekmek daha kolay. **Ama küçük fırınların çoğunda satış verisi dijital değil.** Tartının esas değeri bu: kayıt tutmadan veri toplamak.

**Algoritma**
1. **Satış olayı tespiti:** Ağırlık düşüşü = ekmek alındı. Düşüş miktarı / birim ekmek ağırlığı = adet. Yeni ekmek konması ise artıştır.
2. **Zorluklar ve çözümleri:**
   - Ekmek soğudukça nem kaybeder, ağırlığı azalır. Buharlaşma eğrisi öğrenilip düzeltilir.
   - Müşteri ekmeği eline alıp geri koyar: kısa süreli iniş-çıkış, satış sayılmaz.
   - Farklı ürünler (somun, pide, simit) aynı raftaysa birim ağırlık karışır. Raf başına tek ürün kuralı konur.
3. **Talep tahmini:** Saatlik satış zaman serisi.
   - Taban çizgisi: geçen haftanın aynı saati (naif tahmin).
   - Model: Gradient boosting veya Prophet benzeri. Girdiler: saat, haftanın günü, hava (sıcaklık, yağış), okul tatili, Ramazan, maaş günü, mahalledeki etkinlikler.
   - Özel günler: Ramazan'da iftar saatine yığılma.
4. **Pişirme planı:** Tahmin + fırının parti büyüklüğü ve pişirme süresi kısıtı → "saat 14'te 2 parti, 17'de 1 parti".
5. **Maliyet dengesi:** Eksik pişirmenin maliyeti (kayıp satış) ile fazla pişirmenin maliyeti (israf) farklıdır. Kuantil regresyon ile asimetrik kayıp kullanılır. Fırıncı "israfı mı, boş rafı mı daha çok önemsiyorsun" diye ayar yapabilir.

**Veri ve doğrulama**
- 2–3 fırında 8–12 hafta veri.
- **Doğrulama deseni:**
  - İlk 4–6 hafta: sadece ölç, müdahale etme (taban çizgisi).
  - Sonraki 4–6 hafta: planı fırıncıya göster.
  - Ölçütler: günlük artan ekmek sayısı, israf oranı (%), boş raf süresi, tahminin MAPE değeri.
- Fırıncıyla görüşme: planı ne kadar uyguladı, ne kadar güvendi.

### Farkımız
- Büyük fırın zincirleri için yapay zekâ destekli talep tahmini ticari olarak var (Almanya, Belçika). Bunlar yazarkasa ve ERP verisine bağlanıyor.
- **Bulamadığım:** Satış verisi olmayan küçük fırınlarda **raf tartısıyla** veri üretip tahmin yapan bir sistem. Fark "tahmin modeli" değil, **"veri hiç yokken veriyi üretmek"**.
- Türkiye'deki mahalle fırını yapısı (günde birkaç parti, nakit satış, kayıt yok) bu farkı anlamlı kılıyor.

### Hipotez
- H1: Tartı ile sayılan satış adedi, elle sayıma göre ≤%5 hatayla çıkar.
- H2: Model tahmini, naif tahminden (geçen hafta aynı saat) anlamlı daha düşük MAPE verir.
- H3: Plan uygulanan haftalarda artan ekmek sayısı azalır.

### Bütçe
- 2 fırın × ~120 $ ≈ **250 $**. Çok ucuz bir proje.

### Riskler ve etik
- **Fırıncının güveni asıl risk.** Cihaz satışını ölçüyor, bu vergi endişesi yaratabilir. Veriyi sadece fırıncıya ver, kimseyle paylaşma, bunu yazılı taahhüt et.
- İşletme verisi kişisel veri değil ama ticari sır. Rapor için izin al ve isim verme.
- Fırın sıcak ve unlu bir ortam. Yük hücresi ve elektroniği tozdan koru.
- Etik kurul muhtemelen gerekmez (insan katılımcı yok, sadece işletme). Görüşme yaparsan gerekebilir, danışmanına sor.
- Yaygın etki anlatımı güçlü: israf, gıda bankası, askıda ekmek, karbon ayak izi.

### İlk 2 hafta
Bir rafı evde kur. Üzerine birkaç ekmek koy, teker teker al. Tartının adet saymayı doğru yaptığını göster. Ekmeklerin 4 saat içinde ne kadar ağırlık kaybettiğini ölç (buharlaşma eğrisi).

### Olası jüri sorusu
**"Fırıncı zaten kaç ekmek sattığını biliyor, tartıya ne gerek var?"**
"Günlük toplamı biliyor, evet. Ama saatlik dağılımı bilmiyor ve kayıt tutmuyor. Tahmin modeli için saatlik veri gerekiyor. Kayıt tutmasını istemek işe yaramaz, denedik diyen çalışmalar var. Tartı bu veriyi fırıncıdan hiçbir şey istemeden üretiyor. Doğruluğunu elle sayımla karşılaştırıp ölçüyoruz."

---

## 9.2 Mevsimlik tarım işçileri için çok dilli ısı stresi (WBGT) istasyonu  🟡

### Ne yapıyor?
Tarla kenarına kurulan güneş enerjili bir istasyon, ısı stresini ölçüyor. Sadece sıcaklığı değil, **WBGT** denen ve nemi, güneşi ve rüzgârı da hesaba katan endeksi hesaplıyor. Risk arttığında **Türkçe, Kürtçe ve Arapça** sesli uyarı veriyor: "Mola verin, gölgeye geçin, su için." Isı ve mola kaydını tutuyor.

### Sorun ve kimin sorunu?
- **Sorun:** Mevsimlik tarım işçileri yazın tarlada, en sıcak saatlerde çalışıyor. Sıcak çarpması ve ısı bitkinliği ölüme kadar gidebilir. Çoğu işçi sıcaklığın ne zaman tehlikeli hale geldiğini bilmiyor, bilse bile çalışmayı durdurma kararını veremiyor. Dil engeli de var.
- **Kimin sorunu:** Mevsimlik tarım işçileri ve aileleri (çocuklar dahil), tarım işverenleri, Tarım ve Çalışma Bakanlıkları, valilikler.
- **Türkiye'de ısı kaynaklı iş kazası sayısını bilmiyorum.** SGK iş kazası istatistiklerinden ara.

### Nasıl?
**Donanım (~130 $)**
- **Siyah küre termometresi:** Mat siyah boyalı bakır veya pinpon topu büyüklüğünde küre + içine DS18B20. Güneş ışınımının etkisini ölçer. WBGT'nin olmazsa olmazı. Kendi yapımı çok ucuz.
- Kuru termometre ve nem: SHT31, güneşten korunaklı bir radyasyon kalkanı içinde (plastik tabaklarla ev yapımı olabilir).
- **Doğal ıslak termometre:** Fitilli bir sensör. Zor kısım fitilin sürekli ıslak kalması. Alternatif: WBGT'yi kuru sıcaklık, nem ve küre sıcaklığından hesaplayan bir yaklaşıma (Liljegren modeli) geçmek. Bu, literatürde kabul gören bir çözüm.
- Rüzgâr: ucuz anemometre veya sabit kabul.
- ESP32 + hoparlör + büyük renkli LED gösterge (yeşil / sarı / kırmızı).
- Güneş paneli + pil.
- GSM ile uzaktan izleme (valilik veya işveren).

**Algoritma**
1. WBGT hesabı:
   - Güneş altında: `WBGT = 0,7·Tnw + 0,2·Tg + 0,1·Ta`
   - Gölgede: `WBGT = 0,7·Tnw + 0,3·Tg`
   - Doğal ıslak termometre yoksa Liljegren yaklaşımıyla tahmin edilir.
2. **Risk eşikleri:** ISO 7243 standardı, işin ağırlığına (metabolik hız) ve kişinin alışkanlığına göre eşik verir. Örneğin ağır işte eşik daha düşüktür. Eşikleri standarttan al, uydurma. **ISO 7243:2017'yi kontrol et.**
3. **Mola önerisi:** Risk seviyesine göre saatte çalışma/dinlenme oranı (ör. 45 dk çalış, 15 dk dinlen). Bu oranlar da standartta var.
4. **Sesli uyarı:** Önceden kaydedilmiş ses dosyaları, üç dilde. Yerel bir çevirmenle doğru ve anlaşılır cümleler hazırlanır.
5. Kayıt: gün boyu WBGT eğrisi ve verilen uyarılar.

**Veri ve doğrulama**
- **Cihaz doğruluğu:** Ticari bir WBGT ölçerle (ör. Kestrel) yan yana karşılaştırma. Ölçüt: MAE (°C-WBGT) ve risk seviyesi sınıflandırmada uyum (kappa).
- Liljegren tahmininin gerçek ıslak termometreye göre hatası.
- **Etki değerlendirmesi:** Bir tarlada istasyon var, diğerinde yok. Ölçütler: mola sıklığı, su tüketimi, işçilerin bildirdiği baş ağrısı ve halsizlik (basit anket), ısı kaynaklı olay sayısı.
- Anlaşılabilirlik: işçilere "uyarıyı anladın mı, ne yapman gerektiğini biliyor musun" diye sorma.

### Farkımız
- Ucuz Arduino WBGT ölçerler yapılmış (Ekvador, İspanya).
- **Bulamadığım:** Çok dilli sesli uyarı ve mevsimlik tarım işçisi bağlamı. Fark teknolojide değil, **erişilebilirlikte ve sosyal bağlamda**.
- Bu, 2242'nin "Sosyal Yenilikçilik" alanıyla çok uyumlu. Teknik özgünlüğü orta, **yaygın etki puanı yüksek**.

### Hipotez
- H1: Cihazın WBGT değeri, ticari ölçere göre ±1 °C içinde.
- H2: İstasyon kurulan tarlada mola sıklığı ve su tüketimi artar.

### Bütçe
- 3 istasyon × ~130 $ ≈ **400 $** + referans WBGT ölçer (ödünç alınabilir, satın alınırsa 300–600 $).

### Riskler ve etik
- **Kırılgan grup:** Mevsimlik tarım işçileri, dil engeli olan ve ekonomik baskı altındaki insanlar. **Etik kurul kesinlikle gerekir.**
- **Rıza alma zorluğu:** Okuma yazma oranı düşük olabilir. Sözlü rıza ve yerel dilde anlatım gerekir. Etik kurula bunu özellikle açıkla.
- **Çocuk işçilik:** Tarlada çocuk görürsen bu bir çocuk işçiliği meselesidir. Projen bunu çözmez ama raporda görmezden gelme ve çocukları veri kaynağı olarak kullanma.
- **İşveren baskısı:** İşçi uyarıyı duysa bile mola veremeyebilir. Bu, sistemin ana sınırı. Uyarının işverene de gitmesi ve valilik kaydı tutulması bu yüzden önemli.
- Proje bir sağlık cihazı değil, bilgilendirme aracı.
- Tarlaya erişim için Tarım İl Müdürlüğü veya bir STK (ör. Kalkınma Atölyesi gibi bu alanda çalışan kurumlar) aracılığıyla git. Tek başına gitme.

### İlk 2 hafta
Siyah küre termometresini pinpon topundan yap. Güneşli bir günde kuru sıcaklıkla küre sıcaklığı arasındaki farkı ölç. Liljegren yaklaşımıyla WBGT hesapla.

### Olası jüri sorusu
**"İşçi uyarıyı duysa bile mola veremezse neye yarar?"**
"Bu sistemin en büyük sınırı ve bunu baştan kabul ediyoruz. Bu yüzden uyarı sadece işçiye gitmiyor: işverene ve istenirse valiliğe de gidiyor ve kayıt tutuluyor. Yani cihaz işçinin karar yükünü azaltıyor, 'ben yorgunum' demek yerine 'kırmızı yandı' diyebiliyor. Etkisini mola sıklığı ve su tüketimiyle ölçüyoruz. Artmazsa bunu da raporlayacağız."

---

## 9.3 Otizmli öğrenciler için sınıf ortamı ölçer  🟢

> **Tam hali:** `../03-otizm-sinif-ortam-olcer.md` (TIA devresi, ESP32-S3 + FFT kodu, IEEE 1789 fonksiyonu, AHP hesabı, öneri motoru, iş modeli, senaryolar O1–O10, 11 jüri sorusu). Burada özet var.

### Ne yapıyor?
Sınıfa konan bir cihaz üç şeyi ölçüyor:
- **Gürültü seviyesi** (dB(A))
- **Aydınlık düzeyi** (lüks)
- **Işığın titreşimi (flicker):** Floresan ve bazı LED lambalar gözle görülmeyen bir hızda yanıp söner. Bu titreşim otizmli bireylerde duyusal yüklenmeyi tetikleyebilir ama hiçbir denetimde ölçülmüyor.

Çıktı olarak her sınıf için bir duyusal uygunluk raporu ve somut öneriler veriyor: "bu lambayı değiştir", "bu duvara ses yutucu panel ekle".

### Sorun ve kimin sorunu?
- Otizmli öğrenciler duyusal uyaranlara karşı çok daha hassas olabilir. Sınıftaki gürültü ve ışık, öğrenmeyi doğrudan etkiler.
- Mevcut duyusal denetimler elle doldurulan kontrol listeleri. Flicker bu listelerde var ama **ölçülmüyor**, göz kararıyla değerlendiriliyor.
- **Kimin sorunu:** Otizmli öğrenciler, özel eğitim öğretmenleri, rehberlik servisleri, okul idareleri, MEB.

### Nasıl? (özet)
- **Donanım:** ESP32-S3, hızlı fotodiyot + transempedans yükselteç (TIA), mikrofon, ortam ışığı sensörü.
- **Flicker ölçümü:** Fotodiyot sinyali yüksek hızda örneklenir, FFT alınır. **IEEE 1789-2015** standardına göre yüzde modülasyon ve frekans hesaplanır. Standart, hangi frekansta ne kadar modülasyonun riskli olduğunu söylüyor.
  - Önemli bir düzeltme: Ölçümde karanlık akım farkı (DARK_RAW) çıkarılmazsa modülasyon yüzdesi yanlış çıkıyor. Ana dosyada bu düzeltildi.
- **Referans değerler:** WHO sınıf içi gürültü için 35 dB(A), EN 12464-1 sınıf aydınlatması için 300 lüks öneriyor. IEEE 1789 flicker sınırları.
- **Öneri motoru:** Ölçümler referanslara göre puanlanır. AHP (analitik hiyerarşi süreci) ile hangi sorunun önce çözülmesi gerektiği sıralanır. Tutarlılık oranı CR < 0,1 kontrol edilir.
  - Ana dosyadaki AHP örnek matrisi **uydurma**, sadece format göstermek için. Gerçek ağırlıklar özel eğitim uzmanlarından alınmalı.

### Farkımız
- Işık ve gürültü ölçen IoT sistemleri var.
- **Flicker'ı otomatik ölçen bir sistem bulamadım.** Denetim listelerinde elle geçiyor.

### Bütçe
- Detaylar ana dosyada. Teknik olarak en kolay ve en ucuz projelerden biri.

### Riskler ve etik
- Sınıfta ölçüm yapılacaksa okul ve MEB izni gerekir.
- **Mikrofon konuşma kaydetmez**, sadece seviye ölçer. Bu, KVKK için kritik. Cihazda ses kaydı tutulmamalı ve bu raporda açıkça yazılmalı.
- Otizmli öğrencilerden veri toplanacaksa (ör. davranış gözlemi) etik kurul kesin gerekir. Sadece ortam ölçümü yapılıyorsa durum daha kolay.
- Cihaz tanı koymaz, ortam değerlendirir.

### Olası jüri sorusu
**"Flicker'ın otizme etkisi kanıtlanmış mı?"**
"Kesin nedensellik kanıtı olduğunu söyleyemem. Duyusal denetim listelerinde yer alması ve bireysel bildirimler var. Bizim iddiamız 'flicker otizme zarar verir' değil, 'denetimlerde sorulan ama hiç ölçülmeyen bir şeyi ölçülebilir hale getiriyoruz'. IEEE 1789 zaten genel nüfus için risk sınırları tanımlıyor; sınıfların bu sınırlara uyup uymadığını ilk kez ölçüyoruz."
