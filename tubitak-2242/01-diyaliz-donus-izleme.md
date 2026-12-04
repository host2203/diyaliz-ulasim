# Proje 1 — Diyaliz Sonrası Eve Dönüşte Akıllı Hasta İzleme

**Önerilen alan:** Sağlık · **Alternatif:** Akıllı Şehirler ve Ulaşım

---

## ⓪ BU DOSYAYI OKUYAN ASİSTAN İÇİN: ÖNCE BURAYI OKUYUN

Bu dosya, bir öğrencinin bir yapay zekâ asistanıyla birkaç oturum boyunca
yaptığı çalışmanın **devir teslim belgesidir**. Yeni bir sohbete bu dosya
yapıştırıldıysa, aşağıdaki bağlamı esas alın ve kullanıcıya her şeyi baştan
sordurmayın.

### A. Kullanıcı kim, amacı ne?
- **Kullanıcı:** Bilgisayar mühendisliği öğrencisi. Türkçe konuşur, Türkçe cevap
  bekler. Teknik terimleri bilir (ROC, adaptif filtre, BLE vb.), ama kısa ve
  net açıklamayı tercih eder.
- **Amaç:** **TÜBİTAK 2242 Üniversite Öğrencileri Araştırma Proje Yarışması'nda
  derece almak.** Proje Arduino/ESP32 ve Raspberry Pi ile yapılabilir olmalı.
  En önemli ölçüt **özgünlük**; "özgünlük olsun diye özgünlük" değil,
  kayda değer bir özgünlük istiyor.
- **Hedef dönem:** 2027 yarışması. 2026'da fikir başvurusu Nisan başı, rapor
  Nisan sonu, final Haziran ortasıydı. 2027 tarihleri henüz doğrulanmadı.
- **Elinde olan:** "Diyaliz Ulaşım" adlı çalışan bir Android uygulaması (Kotlin,
  Firebase Auth + Firestore). Diyaliz hastalarının seans gidiş-dönüş ulaşımını
  hasta, hasta yakını, koordinatör ve görevli arasında yönetiyor. Durum zinciri:
  `REQUESTED → PLANNED → ON_THE_WAY → PICKED_UP → AT_CENTER → DROPPED_HOME`.
  Depo: GitHub `host2203/diyaliz-ulasim`. Bu dosya o deponun `tubitak-2242/`
  klasöründe, `claude/vigilant-galileo-v7wy0v` dalında duruyor. Uygulamanın
  kendi kararı (PLAN.md 2.1): **gerçek hasta verisi Firebase'e yüklenmeyecek.**

### B. Bu projeye nasıl gelindi? (Karar geçmişi)
1. TÜBİTAK 2242'nin 2026'daki 9 ana alanının her biri için 3'er proje (toplam
   27) önerildi.
2. 27 proje web üzerinden **özgünlük taramasına** sokuldu (akademik makaleler,
   patentler, ticari ürünler, Türkçe kaynaklar). Sonuç: 4 proje "gerçek boşluk
   var" (🟢), 12 proje "fark eklenirse olur" (🟡), 11 proje "zaten yapılmış" (🔴).
3. En güçlü 4 proje: **(1) bu diyaliz projesi**, (2) küçükbaş hayvanlarda geviş
   sesi tasması, (3) otizmli öğrenciler için sınıf ışık titreşimi ölçer,
   (4) kaynak eğitiminde ses + akımla geri bildirim. Her biri için aynı klasörde
   ayrıntılı dosya var (`02-...`, `03-...`, `04-...`) ve ortak bir rehber
   (`00-ORTAK-REHBER.md`).
4. **Kullanıcı diyaliz projesine odaklanmaya karar verdi.** Gerekçe: Literatürde
   diyaliz **sırasında** izleme var, seans **sonrası yolculukta** izleme
   bulunamadı (net boşluk) ve kullanıcının elinde bu projeye doğrudan bağlanan
   çalışan bir uygulama var (uygulanabilirlik ve yaygın etki puanı için büyük
   avantaj).

### C. Şu anki durum (Aralık 2026 itibarıyla)
| Konu | Durum |
|---|---|
| Proje fikri ve tasarımı | ✅ Bu dosyada ayrıntılı |
| Özgünlük taraması | ✅ Yapıldı (bölüm 2). Rapora girmeden önce kaynaklar okunmalı. |
| Maliyet ve ekonomi analizi | ✅ Yapıldı (bölüm ⓪-F) |
| Jüri provası | ✅ 1. tur yapıldı (bölüm 13), ortalama ~5,5/10 |
| Danışman | ❓ Bilinmiyor, kullanıcıya sorun |
| Takım | ❓ Bilinmiyor, kullanıcıya sorun |
| Etik kurul başvurusu | ❌ Henüz yok. **Kritik yol**, en erken başlanmalı. |
| Donanım prototipi | ❌ Henüz yok. Kod iskeletleri (bölüm 5) donanımda test edilmedi. |
| Veri / sonuçlar | ❌ Yok. Dosyadaki `[x]`, `[sonuç]` gibi köşeli parantezli yerler boş. |
| 2027 şartnamesi | ❌ Henüz okunmadı. Takım büyüklüğü, danışman kuralı, sunum süresi, yapay zekâ kullanımı kuralı **doğrulanmadı.** |

### D. Birlikte nasıl çalışıyoruz? (Asistan için çalışma kuralları)
1. **Dürüstlük önce gelir.** Rakam, istatistik, yarışma kuralı uydurulmaz.
   Doğrulanmamış bilgi "⚠️ doğrulayın" diye işaretlenir. Kaynak gösterilir.
   Bir önceki asistan bir hata yaptıysa (ör. adaptif filtre referansı) açıkça
   söylenip düzeltilir.
2. **Kullanıcı "hiçbir şeyi değiştirme, sadece soru soracağım" derse** dosyalara
   dokunulmaz, sadece sohbette cevap verilir.
3. **Kullanıcı "dosyaya ekle / düzelt" derse** değişiklik yapılır ve git deposu
   varsa `claude/vigilant-galileo-v7wy0v` dalına commit edilip gönderilir.
   Ana dala (main) ve uygulama koduna izinsiz dokunulmaz.
4. **Rapor metni yazılmaz, hazırlık notu yazılır.** Kullanıcıya her seferinde
   "kendi cümlelerinizle yazın" hatırlatılır, çünkü yarışmada benzerlik taraması
   var ve jüri sorularına ancak sindirilmiş bilgiyle cevap verilir.
5. **Jüri provası formatı** (kullanıcı "prova yapalım" derse):
   - Asistan jüri üyesi rolüne girer (nefrolog, elektronik mühendisi,
     biyoistatistikçi). **Tek tek** soru sorar, gerektiğinde üstüne gider.
   - Kullanıcı cevap verince: **puan (x/10)**, doğru yaptığı, eksik bıraktığı,
     **daha güçlü örnek cevap**. Sonra sıradaki soru.
   - Kullanıcı "bitir" deyince genel değerlendirme tablosu.
   - Kullanıcı isterse soru, cevap ve değerlendirmeler bu dosyaya eklenir
     (bölüm 13 gibi).
6. **Cevap uzunluğu:** Kullanıcı kısa cevaplardan hoşlanır. Uzun içerik
   gerekiyorsa dosyaya yazılır, sohbette özetlenir.
7. **Mühendislik bakışı:** Kullanıcı maliyet, fayda ve "mühendislik
   matematiğine uyuyor mu" gibi sorular soruyor. Cevaplarda formül, varsayım ve
   sınır açıkça gösterilir.

### E. Kullanıcının bilmesi gereken, provada ortaya çıkan zayıf noktalar
- Cevaplar çok kısa (tek cümle). Hedef 20–30 saniye: **kabul et → cevap ver →
  kanıt/rakam → sınırı söyle.**
- Sorunun her parçasını cevaplamıyor (ör. maliyet ve yanlış alarm atlandı).
- Rakam yok. Veri toplanınca ezberlenecek 6 rakam: kalp hızı hatası, kullanılabilir
  pencere oranı, AUC, saatlik yanlış alarm, maliyet, örneklem sayısı.
- Etik soruda kendi tasarımıyla çelişti (bkz. bölüm 13, Soru 6).
- "Hiç veri yok", "erişim yok" gibi kesin ifadeler kullanıyor. "Bulamadık",
  "çoğunda" daha güvenli.

### F. Maliyet ve mühendislik ekonomisi (sohbette yapılan analiz)
**Maliyet:**
- Asgari kurulum ~150–200 $ (3 bileklik, ödünç Raspberry Pi, telefon hotspotu,
  tansiyon aleti, oksimetre). İdeal kurulum ~250–400 $ (bölüm 8).
- **Kısılmaması gerekenler:** klinik olarak doğrulanmış tansiyon aleti
  (doğrulamanın temeli) ve yedek bileklik.
- **Kısılabilecekler:** bileklik sayısı (5 → 3), Raspberry Pi ve oksimetre
  ödünç alınabilir, kutu 3D yazıcıyla basılır.
- Finansman: üniversite BAP birimi, TÜBİTAK 2209-A, danışman bütçesi, sponsor.
  2242 bildiğimiz kadarıyla önceden destek değil, derece ödülü veriyor
  (⚠️ şartnameden doğrulayın).

**Yarışma açısından beklenen değer:**
```
Beklenen kazanç = p × Ö + D − M
Başa baş derece olasılığı: p* = M / Ö
```
- M: harcama, Ö: ödül, p: derece olasılığı, D: paraya çevrilemeyen kazançlar
  (donanımın yeniden kullanımı, bitirme projesi, 2209-A, yayın, özgeçmiş).
- Örnek (varsayım): M ≈ 15.000 TL, Ö ≈ 150.000 TL → p* ≈ %10. Asgari kurulumla
  %5'in altına iner. ⚠️ Kur ve 2242 ödül miktarları doğrulanmadı. 150.000 TL
  başka bir TEKNOFEST şartnamesinden alınmış örnek bir değer.
- **Asıl maliyet zaman:** 5 kişi × 6 ay × haftada 5 saat ≈ 600 saat (fırsat
  maliyeti).
- **Aşamalı harcama (reel opsiyon):** (1) tek bileklik masada ~25 $ → (2) tek
  bileklik araçta +0 $ → (3) tansiyon aleti + Raspberry Pi +100–170 $ →
  (4) bileklik sayısını artırma +50–100 $. Her aşamada "devam mı, dur mu?"
  kararı.

**Ürün açısından (jüri sorabilir, Yaygın Etki bölümüne):**
```
Yılda önlenmesi gereken olay sayısı (başa baş): n* = S / C
S: araç başına sistem maliyeti, C: bir acil olayın maliyeti
```
- Tek bir acil başvurunun maliyeti sistem maliyetinden büyükse n* < 1, yani
  yılda tek bir olay önlemek bile sistemi amorti eder.
- C için rakam uydurulmamalı. SUT (Sağlık Uygulama Tebliği) fiyatlarından
  alınmalı. Bulunamazsa formül sembolik bırakılır.
- İsteğe bağlı: net bugünkü değer (cihaz ömrü ~3 yıl + pil/bakım) ve geri ödeme
  süresi.

### G. Sıradaki adımlar (öncelik sırasıyla)
1. Danışman ve **nefrolog eş danışman/işbirlikçi** bulmak (`00-ORTAK-REHBER.md`
   içinde e-posta şablonu var).
2. **Etik kurul başvurusu** (Girişimsel Olmayan Klinik Araştırmalar Etik Kurulu).
   Ocak sonuna kadar yapılmazsa Aşama B "gelecek çalışma" olur, proje Aşama 0 + A
   ile tamamlanır.
3. 2027 şartnamesini okumak, `00-ORTAK-REHBER.md`'deki ⚠️ maddeleri doğrulamak.
4. Aşamalı harcamanın 1. adımı: tek bileklik, masada kalp hızı testi.
5. Bölüm 13'teki örnek cevapları kendi cümleleriyle yeniden yazıp ikinci prova.
6. Literatürdeki kaynakları **okumak** (okumadığı kaynağı rapora koymamalı):
   özellikle seans içi hipotansiyon sıklığı ve seans sonrası ortostatik
   hipotansiyon için birer kaynak.
7. Hangi akıllı saat/SDK'nın ham PPG verdiğini araştırmak (bölüm 13, Soru 8).

### H. Henüz sorulmamış jüri soruları (2. prova turu için)
Bölüm 11'deki soru bankasından şunlar provada **sorulmadı:** S4 (beta bloker),
S5 (fistül kolu), S6 (neden kural tabanlı), S7 (yanlış alarm oranı), S9
(maliyet), S10 (kim kullanacak, kim ödeyecek), S11 (gerçek olay yakaladınız
mı), S12 (bilek mi parmak mı), S13 (başka kullanım alanları), S14 (atriyal
fibrilasyon), S15 (etik kurul onayı). Ek olarak sorulabilecekler: "Bu tıbbi
cihaz mı, ruhsat gerekir mi?" (D8), "Takımda kim ne yaptı?", "Projenin bir
sonraki adımı ne?", "Şoförün dikkatini dağıtmıyor mu?" (D11).

### I. Bu dosyanın bölümleri (hızlı gezinme)
| Bölüm | İçerik |
|---|---|
| 0 | Tek cümlede proje ve özgün yön |
| 1 | Bilimsel arka plan, diyaliz hastasına özgü tuzaklar, problem büyüklüğü |
| 2 | Literatür ve farkımız tablosu |
| 3 | Araştırma soruları ve hipotezler |
| 4 | Sistem mimarisi, bağlantı tablosu, güç bütçesi, uygulamaya entegrasyon, KVKK |
| 5 | Arduino (bileklik) ve Python (araç içi merkez) kod iskeletleri, eşik belirleme |
| 6 | Deney protokolleri (Aşama 0, A, B), güvenlik ve tesadüfi bulgu politikası |
| 7 | İstatistik analiz planı |
| 8 | Bütçe |
| 9 | İş paketleri |
| 10 | Projeye özel aksilik senaryoları ve B planları |
| 11 | Jüri soru bankası |
| 12 | Sunum önerileri |
| 13 | Jüri provası (1. tur): sorular, cevaplar, puanlar, örnek cevaplar |
| 14 | Kaynaklar |

### J. Yarışma hakkında bilinenler (özet; ayrıntı `00-ORTAK-REHBER.md`'de)
- 2026'da 9 ana alan: Akıllı Şehirler ve Ulaşım, Bilgi ve İletişim
  Teknolojileri, Eğitim, Enerji ve Çevre, Gıda ve Tarım, Makine İmalatı ve
  Otomotiv, Sağlık, Savunma-Uzay-Havacılık, Sosyal Yenilikçilik ve Girişimcilik.
- Değerlendirme ölçütleri: Özgünlük/Yenilikçilik · Yöntem ve Süreç ·
  Uygulanabilirlik/Kullanılabilirlik · Katma Değer/Yaygın Etki.
- Başvurular benzerlik taramasından geçiyor. Etik ihlal eleme sebebi.
- Aşamalar: ön değerlendirme → bölge (jüri önünde sözlü sunum) → final.
- ⚠️ Doğrulanmamış: takım büyüklüğü (İTÜ 2026 duyurusu en fazla 5 diyor),
  danışman kuralı, ödül miktarı, sunum süresi, rapor sayfa sınırı, yapay zekâ
  kullanımı kuralı.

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

**Olay sıklığı hakkında dikkat (provada ortaya çıktı):** "Hiç veri yok" demeyin.
Seans **içi** hipotansiyonun ve seans **sonrası** ortostatik hipotansiyonun
sıklığı literatürde çalışılmış. Bulamadığımız şey, **yolculuk sırasındaki**
olayların sıklığı. Sunumdan önce seans içi ve seans sonrası için birer kaynak
okuyun ki rakam sorulursa söyleyebilin.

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
- **Uyarı olayı da sağlık verisidir.** "D03'te seviye 2 uyarı" bilgisi,
  Firebase'deki `users` kaydıyla eşleştirilebildiği için kimliği belirlenebilir
  sağlık verisi sayılır. Bu yüzden:
  - **Araştırma aşamasında Firebase'e gerçek hasta verisi hiç gitmez.** Aşama B
    gözlemseldir ve uyarı vermez. Firebase entegrasyonu sadece kurgusal demo
    verisiyle gösterilir.
  - Bildirim metni sağlık detayı içermez ("Hastanızla ilgilenmeniz gereken bir
    durum var"). Seviye ve ayrıntı sadece yetkili koordinatörün ekranında görünür.
  - Olay kaydında isim değil hasta kodu bulunur (takma ad). Kod–kimlik eşleştirmesi
    ayrı ve erişimi kısıtlı tutulur.
  - Ürün aşamasında sağlık olayları Türkiye'de barındırılan bir sunucuda tutulur
    ya da güncel KVKK yurt dışı aktarım şartları sağlanır. KVKK'nın yurt dışı
    aktarım hükümleri 2024'te değişti, kesin hüküm için hukuki görüş alın.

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
2. **Eşik seçim ölçütünü belirtin.** Önerilen: "yanlış alarmı saatte 1'in
   altında tutan en yüksek duyarlılık". Alternatif: Youden indeksi
   (duyarlılık + özgüllük − 1'in en büyük olduğu nokta).
3. **Aşırı uyumu (overfitting) önleyin.** Eşiği seçtiğiniz veride başarıyı
   ölçmeyin. **Kişi bazlı çapraz doğrulama** yapın: her seferinde bir gönüllüyü
   dışarıda bırakın, eşiği diğerleriyle seçin, dışarıdaki kişide test edin.
4. **Olay (altın standart) tanımı:** KDOQI'ye dayalı olarak seans sonu değerine
   göre sistolikte ≥20 mmHg veya ortalama arter basıncında ≥10 mmHg düşüş.
   İkincil sonlanım: hastanın bildirdiği belirtiler.
5. **Zaman eşleştirmesi:** Manşonlu ölçüm aralıklıdır. Her referans ölçümünü,
   öncesindeki 1–2 dakikalık sistem çıktısıyla eşleştirin.
6. Raporda "eşikler pilot veriden ROC analiziyle, kişi bazlı çapraz doğrulamayla
   belirlendi" yazın.
7. Kural tabanlı skoru, lojistik regresyon ile karşılaştırın. Basit modeli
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

**Güvenlik protokolü (hasta güvenliğini cihaz değil insan sağlar):**
- Standart bakım hiç değişmez. Hemşire değerlendirmesi ve taburculuk kuralları
  aynen sürer. Hasta çalışmaya katıldığı için hiçbir şeyden mahrum kalmaz.
- Araçtaki araştırmacı belirtileri gözler. Hasta "kötüyüm" derse **cihazdan
  bağımsız** standart prosedür uygulanır: araç güvenli yerde durur, 112 aranır,
  merkeze bilgi verilir.
- Cihazın doğruluğu henüz bilinmediği için alarmıyla klinik müdahale yapılmaz.
  Bu, onam formunda da yazar. Doğrulanmamış cihazla müdahale etmek yanlış alarm
  riski taşır ve çalışmayı girişimsel hale getirir (klinik denge / equipoise).

**Tesadüfi bulgu politikası:** Sonradan yapılan analizde dikkat çekici bir bulgu
görülürse ne yapılacağı etik kurul başvurusunda önceden tanımlanır. Örneğin:
nefrolog danışmana bildirilir, o da hastanın hekimiyle paylaşır. Kafadan değil,
onaylı protokole göre hareket edilir.

**Örneklem:** 8–15 hasta × 3–5 yolculuk = 24–75 yolculuk. Bu bir fizibilite
çalışmasıdır. Raporda böyle yazın.

---

## 7. İstatistik analiz planı

| Analiz | Ne için | Yöntem |
|---|---|---|
| KH doğruluğu | AS3 | Ortalama mutlak hata (MAE), Bland-Altman (ortalama fark ± 1,96 SD), Pearson/Spearman r |
| Artefakt ayıklamanın etkisi | AS2 | Aynı pencerelerde ayıklamalı vs ayıklamasız hata → Wilcoxon işaretli sıralar testi |
| Kullanılabilir veri oranı | AS1 | Yol tipine göre oran, %95 güven aralığı |
| Risk skoru ayırt ediciliği | AS4 | ROC eğrisi, AUC (**%95 güven aralığıyla, ör. bootstrap**), duyarlılık, özgüllük, saatlik yanlış alarm. Eşik seçimi ve test için kişi bazlı çapraz doğrulama |
| Adaptif filtrenin etkisi | AS2 | Filtre öncesi/sonrası kullanılabilir pencere oranı ve KH hatası (yol tipine göre), Wilcoxon |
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
| D3 | Araçta PPG sinyali çok kötü | Parmak tipi PPG'ye geçin (sinyal daha güçlü). LED akımını artırın. Adaptif filtre (NLMS) deneyin: **referans sinyal bilekteki ivmeölçer olmalı**, çünkü PPG artefaktı sensörün deriye göre kaymasından oluşur. Araç ivmesi gürültünün kaynağını (yol mu, hasta mı) ayırmak ve pencere ayıklama kararı için kullanılır; istenirse çok girişli referansa eklenir. Filtre öncesi/sonrası kullanılabilir pencere oranını raporlayın. Sınırlılık: yol titreşimi kalp hızı bandına (~0,7–3 Hz) düşerse filtre zorlanır. Bu dönemlerde hasta butonu her zaman aktiftir. Bu çözüm sürecini raporda "yaşanan zorluk" olarak anlatın. |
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
C: Bozulur. Bilekteki ivmeölçer hem hasta hem araç hareketini ölçüyor, araçtaki
ikinci ivmeölçer sadece araç hareketini. Böylece gürültünün kaynağını
ayırıyoruz. Bilek ivmesini referans alan adaptif filtreyle artefaktı azaltıyor,
sinyal kalite indeksi düşük pencerelerde karar vermiyoruz. Kullanılabilir pencere
oranını yol tipine göre ölçtük: [sonuç]. (Ayrıntılı cevap: bölüm 13, Soru 3–4.)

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
C: Ham veri sadece araçtaki cihazda, şifreli diskte. Uyarı olayının da sağlık
verisi olduğunun farkındayız: araştırma aşamasında Firebase'e gerçek hasta verisi
hiç gitmiyor, entegrasyonu kurgusal veriyle gösteriyoruz. Ürün aşamasında
bildirimler sağlık detayı içermeyecek, kayıtlar takma adla tutulacak. (Ayrıntılı
cevap: bölüm 13, Soru 7.)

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

## 13. Jüri provası (1. tur)

Bu bölüm, sohbette yaptığımız jüri provasının kaydıdır. Her soru için jürinin
sorusu, sizin provadaki cevabınız, değerlendirme ve daha güçlü bir örnek cevap
yer alır. Örnek cevapları **kendi cümlelerinize çevirin**, ezberlenmiş metin gibi
okumayın. Köşeli parantezli yerleri gerçek sonuçlarınızla doldurun.

**Cevap kalıbı (her soruda kullanın, hedef 20–30 saniye):**
1. Kabul et ("Haklısınız hocam...")
2. Cevap ver
3. Kanıt veya rakam ekle
4. Sınırı söyle

---

### Soru 1 — Klinik gerekçe
**Jüri üyesi (nefrolog):**
> "Sunumunuz için teşekkürler. İlk sorum şu: Hasta seans bitiminde zaten hemşire
> tarafından değerlendiriliyor, tansiyonu ölçülüyor ve ancak durumu stabilse
> taburcu ediliyor. O halde eve dönüş yolculuğunda neden ayrıca bir izleme
> sistemine ihtiyaç olsun? Bu sistemin klinik gerekçesi nedir?"

**Provadaki cevabınız:** "Seans sonu ölçüm tek bir an, yolda tansiyon düşebilir."

**Değerlendirme: 4/10.** Ana fikir doğru, ama bu haliyle jüriyi ikna etmez. Tek
cümle olduğu için savunmaya geçmiş gibi duruyor ve jüri hemen "Kanıtınız var mı?"
diye üstünüze gelir.

**Doğru yaptığınız:** Asıl noktayı, yani seans sonu ölçümün tek bir anı
yansıttığını yakaladınız.

**Eksik bıraktıklarınız:**
1. **Neden düşebileceğini anlatmadınız.** Fizyolojik mekanizmayı söylemeniz
   gerekiyordu: sıvı çekimi, plazmanın damara geri dolumunun gecikmesi, ayağa
   kalkınca oluşan ortostatik değişim, otonom sinir sistemi bozukluğu.
2. **Hemşirenin işini küçümsüyormuş gibi algılanma riski var.** Karşınızda bir
   nefrolog oturuyor. Önce mevcut uygulamayı kabul edin, sonra boşluğu gösterin.
3. **Ulaşım boyutunu söylemediniz.** Bu sizin özgün yönünüz: araçta 4–6 hasta
   var ve şoför araç kullanırken onları izleyemez.
4. **Haddini bilen bir kapanış eksik.** "Sistemimiz klinik değerlendirmenin yerini
   almıyor, merkezden eve kadar olan boşluğu dolduruyor" gibi bir cümle jüriyi
   rahatlatır.

**Daha güçlü bir cevap:**
> "Haklısınız hocam, hemşire değerlendirmesi standart ve çok değerli. Ancak bu
> değerlendirme tek bir an. Hasta sonrasında kalkıyor, yürüyor, araca biniyor.
> Ultrafiltrasyon sonrasında plazma geri dolumu gecikebiliyor ve özellikle otonom
> disfonksiyonu olan diyabetik hastalarda ortostatik değişimler yolda
> gelişebiliyor. Üstelik servis aracında birden fazla hasta var ve şoför araç
> kullanırken onları izleyemez. Sistemimiz klinik değerlendirmenin yerine
> geçmiyor. Merkezden eve kadar olan izlenmeyen süreyi kapatıyor."

**Uzunluk ayarı:** 20–30 saniye ideal. Çok kısa cevap hazırlıksız, çok uzun cevap
kaçamak gibi görünür.

---

### Soru 2 — Olay sıklığı, maliyet ve yanlış alarm
**Aynı jüri üyesi, üstüne gidiyor:**
> "Peki, diyaliz sonrası yolculukta tansiyon düşmesinin ne sıklıkta yaşandığını
> biliyor musunuz? Literatürde bununla ilgili bir veri var mı? Eğer bu olay çok
> nadirse, böyle bir sistemin maliyetini ve yanlış alarm yükünü nasıl haklı
> çıkarırsınız?"

**Provadaki cevabınız:** "Kesin sıklık verisi yok, bu yüzden fizibilite çalışması
yapıyoruz."

**Değerlendirme: 6/10.** Dürüst bir cevap ve dürüstlük artı puan. Bilmediğinizi
uydurmadınız ve fizibilite çalışmasına bağladınız, bu doğru bir hamle. Ama iki
sorun var.

**1. "Kesin veri yok" demek fazla geniş.** Jüri şöyle düşünebilir: "Literatürü
taramamışlar."
- Seans **içi** hipotansiyon için literatürde sıklık oranları var.
- Diyaliz **sonrası** ortostatik hipotansiyon da çalışılmış bir konu.
- Bulamadığımız şey, **yolculuk sırasındaki** olayların sıklığı.

Bu ayrımı yapmak literatüre hâkim olduğunuzu gösterir. Rapora koymadan önce seans
içi ve seans sonrası için birer kaynak okuyun ki rakam sorulursa söyleyebilin.

**2. Sorunun ikinci yarısını cevapsız bıraktınız.** Jüri "nadirse maliyeti ve
yanlış alarmı nasıl haklı çıkarırsınız?" diye de sordu. Jüri cevapsız kalan
kısmı fark eder. Elinizde üç güçlü cevap vardı:
- **Maliyet:** Sistem ucuz. Önlenecek tek bir acil olay bile maliyeti karşılar
  (başa baş hesabı).
- **Yanlış alarm:** Çok seviyeli uyarı. Seviye 1 sadece hastaya titreşim olarak
  gider, şoföre ulaşmaz. Bu sayede yanlış alarm sürüşü etkilemez.
- **Nadirlik:** Olay nadir olsa bile, gerçekleştiğinde sonucu ağır olabilir.
  Düşme, kırık ve acil başvuru gibi. Mühendislikte risk olasılık ile sonucun
  şiddetinin çarpımıdır.

**Daha güçlü bir cevap:**
> "Seans içi hipotansiyon ve seans sonrası ortostatik hipotansiyon literatürde
> çalışılmış, ancak özellikle yolculuk sırasındaki sıklığa dair bir veri
> bulamadık. Çalışmamızın bir amacı da bu konuda ilk veriyi üretmek. Maliyete
> gelince, sistem araç başına birkaç yüz dolar ve tek bir acil başvuruyu önlemek
> bile bu maliyeti karşılıyor. Yanlış alarm yükünü de çok seviyeli uyarıyla
> azaltıyoruz: ilk seviye sadece hastaya titreşim olarak gidiyor, şoföre
> ulaşmıyor."

---

### Soru 3 — Hareket artefaktı ve sinyal kalitesi
**İkinci jüri üyesi (elektronik mühendisi):**
> "Teknik tarafa geçelim. PPG sensörleri hareket artefaktına çok duyarlıdır.
> Hareket halindeki bir araçta, yol sarsıntısı, fren, viraj varken bilekten
> güvenilir bir PPG sinyali alabildiğinizi nasıl gösterdiniz? Sinyal kalitesini
> nasıl ölçtünüz?"

**Provadaki cevabınız:** "Araçta ikinci ivmeölçerle gürültülü pencereleri
ayıklıyoruz."

**Değerlendirme: 5/10.** Doğru yöntemi söylediniz, ama soru "**nasıl
gösterdiniz** ve **nasıl ölçtünüz**" idi. Siz sadece ne yaptığınızı anlattınız.
Mühendis jüri kanıt ve sayı ister.

**Eksik bıraktıklarınız:**
1. **İkinci ivmeölçerin neden gerektiğini açıklamadınız.** Bilekteki ivmeölçer hem
   hastanın hem aracın hareketini birlikte ölçer. Araçtaki ivmeölçer sadece araç
   hareketini verir. İkisini karşılaştırınca gürültünün hastadan mı yoldan mı
   geldiğini ayırabilirsiniz. Projenin akıllıca kısmı bu, mutlaka söyleyin.
2. **Sinyal kalitesini neyle ölçtüğünüzü söylemediniz.** Elinizde bir sinyal
   kalite indeksi var: atımlar arası sürenin tutarlılığı ve hareket eşikleri.
3. **Kanıt yok.** Aşama 0'daki deneyi anlatmanız gerekiyordu: üç yol tipi,
   referans oksimetre, kullanılabilir pencere oranı ve kalp hızı hatası.
   Sonuçlarınız elinizdeyse rakam verin.
4. **Ayıklamanın bedelini söylemediniz.** Jüri hemen şunu sorar: "Pencereleri
   atıyorsanız o sürede kör kalmıyor musunuz?" Bunu önceden kendiniz söylemek
   güçlü durur.

**Daha güçlü bir cevap:**
> "Haklısınız, en büyük teknik zorluğumuz bu oldu. Bilekteki ivmeölçer hem hasta
> hem araç hareketini ölçüyor. Araca koyduğumuz ikinci ivmeölçer ise sadece araç
> hareketini veriyor. Böylece gürültünün kaynağını ayırabiliyoruz. Her 30
> saniyelik pencerede bir sinyal kalite indeksi hesaplıyoruz ve eşiği geçemeyen
> pencerelerde karar vermiyoruz. Bunu şehir içi, bozuk yol ve otoyolda referans
> oksimetreyle test ettik. Kullanılabilir pencere oranı sırasıyla yüzde [x], [y],
> [z] çıktı, kalp hızı hatası ise [w] atım/dakika. Pencere atmanın bir bedeli var,
> o sürede karar vermiyoruz. Ama hastanın kendi bildirim butonu her zaman aktif."

**Önemli:** Köşeli parantezli yerleri sunuma kadar gerçek sonuçlarınızla
doldurmanız gerekiyor. Rakamsız cevap bu jüri üyesini tatmin etmez.

---

### Soru 4 — Adaptif filtre
**Aynı jüri üyesi, üstüne gidiyor:**
> "Bozuk yolda pencerelerin büyük kısmını atıyorsanız, en riskli anlarda sistem
> fiilen kapalı olabilir. Bunu nasıl çözüyorsunuz? Sadece atmak yerine artefaktı
> gerçekten temizleyen bir yöntem denediniz mi?"

**Provadaki cevabınız:** "Adaptif filtreyle araç ivmesini referans alıp artefaktı
temizliyoruz."

**Değerlendirme: 6/10.** Doğru terimi kullandınız ve "sadece atmıyoruz" demeniz
iyi. Ama bu cevapta bir **teknik hata** var.

#### ⚠️ Düzeltme: Referans sinyal araç ivmesi değil, bilek ivmesi olmalı
- Adaptif filtrenin (LMS/NLMS) çalışması için referans sinyal, PPG'deki gürültüyle
  **ilişkili** olmalı.
- PPG'deki hareket artefaktı, sensörün **bilekteki deriye göre** kaymasından
  oluşur. Bu yüzden bu gürültüyle en ilişkili sinyal **bilekteki ivmeölçerdir**.
- Araç ivmesi gürültünün **kaynağıdır** ama sensöre ulaşana kadar kol, gövde ve
  koltuk üzerinden değişir. Tek başına referans olarak zayıf kalır.
- **Doğru tasarım:** Bilek ivmesi adaptif filtrenin referansı olur. Araç ivmesi
  ise gürültünün kaynağını ayırmak ve pencere ayıklama kararı vermek için
  kullanılır. İsterseniz ikisi birlikte çok girişli referans olarak da
  denenebilir.
- Bu hata ilk olarak bu dosyanın D3 senaryosunda vardı ("referans: araç ivmesi").
  **D3 senaryosu düzeltildi.**

Elektronik mühendisi jüri üyesi bu hatayı büyük ihtimalle yakalardı.

#### Diğer eksikler
1. **"Temizliyoruz" dediniz, yaptınız mı?** Denemediyseniz "deniyoruz" ya da
   "planlıyoruz" deyin. Jüri hemen "sonuç ne?" diye sorar.
2. **Sonuç yok.** Filtreden önce ve sonra kalp hızı hatası ile kullanılabilir
   pencere oranı. Önce/sonra karşılaştırması tam olarak bu sorunun cevabı.
3. **Sınırlılık:** Yol titreşiminin bir kısmı kalp hızıyla aynı frekans
   aralığına (yaklaşık 0,7–3 Hz) düşerse filtre zorlanır. Bunu kendiniz
   söylerseniz konuya hâkim olduğunuz görünür.
4. **Kör kalma sorusunun tam cevabı:** Filtre her şeyi kurtarmaz. Bu yüzden
   hastanın butonu her zaman açık. Ayrıca araç sarsıntılı yoldan çıkınca sistem
   hemen yeniden değerlendirme yapar. En riskli dönem, yani seans sonrası ilk
   dakikalar, genellikle şehir içi yolculuğa denk gelir.

**Daha güçlü bir cevap:**
> "Sadece pencere atmıyoruz. Bilekteki ivmeölçeri referans alan NLMS adaptif
> filtreyle artefaktı azaltmayı deniyoruz. Araç ivmesini ise gürültünün yoldan mı
> hastadan mı geldiğini ayırmak için kullanıyoruz. Bozuk yolda filtre öncesi
> kullanılabilir pencere oranı yüzde [x] iken filtre sonrası yüzde [y] oldu.
> Sınırımızın da farkındayız: titreşim kalp hızı bandına düşerse filtre
> zorlanıyor. Bu dönemlerde hasta butonu her zaman aktif ve sistem karar
> veremediğini açıkça kaydediyor."

---

### Soru 5 — Eşikler ve altın standart
**Üçüncü jüri üyesi (biyoistatistik / yöntem):**
> "Risk skorunuzda kalp hızında yüzde 20 artış, perfüzyon indeksinde yüzde 30
> düşüş gibi eşikler kullanıyorsunuz. Bu eşikleri nereden belirlediniz? Ve
> sisteminizin doğru alarm verdiğini neye göre değerlendiriyorsunuz, altın
> standardınız ne?"

**Provadaki cevabınız:** "Pilot veride ROC analiziyle belirliyoruz, altın standart
referans tansiyon."

**Değerlendirme: 7/10.** Şu ana kadarki en iyi cevabınız. Kısa, doğru terimler ve
somut bir altın standart. Bir yöntem uzmanı ise şu üç noktaya takılır.

#### 1. Aşırı uyum (overfitting) riski
Eşiği pilot veride ROC ile seçip **aynı veride** başarıyı ölçerseniz sonuç
olduğundan iyi çıkar. Jüri bunu kesin sorar. Cevabınız hazır olsun:
- Eşik **eğitim** verisinde seçilir, başarı **ayrı** bir veride ölçülür.
- Veri azsa **kişi bazlı çapraz doğrulama** yapılır: her seferinde bir gönüllü
  dışarıda bırakılır, eşik diğerleriyle seçilir ve dışarıdaki kişide test edilir.
- Eşik seçim ölçütünü de söyleyin. Örneğin Youden indeksi (duyarlılık +
  özgüllük − 1'in en büyük olduğu nokta), ya da "yanlış alarmı saatte 1'in
  altında tutan en yüksek duyarlılık". İkincisi sizin probleminize daha uygun ve
  gerekçesi güçlü.

#### 2. Altın standardın tanımı eksik
"Referans tansiyon" dediniz ama hangi düşüşü olay sayıyorsunuz? Bunu net söyleyin:
> "Olay tanımımız KDOQI'ye dayanıyor: seans sonu değerine göre sistolikte 20 mmHg
> veya ortalama arter basıncında 10 mmHg düşüş. İkincil sonlanım olarak hastanın
> bildirdiği belirtileri de kullanıyoruz."

#### 3. Referans ölçümün seyrekliği (dürüst sınırlılık)
- Manşonlu tansiyon aleti sürekli ölçmez, birkaç dakikada bir ölçer. Sizin
  sisteminiz ise her 5 saniyede bir karar veriyor. **Zaman eşleştirmesi** bu
  yüzden önemli: her referans ölçümü, öncesindeki 1–2 dakikalık sistem
  çıktısıyla eşleştiriyorsunuz.
- Aşama B'de tansiyon sadece yolculuk başında ve sonunda ölçülüyor. Yani yolculuk
  ortasındaki gerçek durumu bilmiyorsunuz. Bunu kendiniz söyleyin.
- Örneklem küçük olduğu için AUC'yi **güven aralığıyla** verin (ör. bootstrap
  ile). "AUC 0,82" yerine "AUC 0,82 (%95 GA: 0,70–0,91)" demek ciddi bir fark
  yaratır.

**Daha güçlü bir cevap:**
> "Eşikler şu an başlangıç tahmini. Kesin eşikleri pilot veride ROC analiziyle,
> yanlış alarmı saatte birin altında tutan en yüksek duyarlılığa göre seçiyoruz.
> Aşırı uyumu önlemek için kişi bazlı çapraz doğrulama yapıyoruz, yani eşik test
> edilen kişinin verisi görülmeden belirleniyor. Altın standardımız KDOQI tanımına
> göre referans tansiyon düşüşü, ikincil sonlanımımız hastanın bildirdiği
> belirtiler. Sınırlılığımız şu: referans ölçüm aralıklı, bu yüzden sistem
> çıktısını önceki iki dakikayla eşleştiriyoruz ve AUC'yi güven aralığıyla
> raporluyoruz."

---

### Soru 6 — Etik ikilem: uyarı vermeyen gözlemsel tasarım
**İlk jüri üyesi (nefrolog):**
> "Aşama B'de sisteminizin sadece kayıt yaptığını, hastaya ve şoföre uyarı
> vermediğini söylediniz. Peki kayıt sırasında sisteminiz bir hastada ciddi bir
> risk tespit ederse ve siz bunu verilerde sonradan görürseniz ne olacak? Yani
> elinizde uyarı verebilecek bir sistem varken uyarı vermemek etik midir?"

**Provadaki cevabınız:** "Kritik bulgu görürsek hemşireye ve hastaya hemen haber
veriyoruz."

**Değerlendirme: 4/10.** Niyetiniz doğru, hastayı korumak istiyorsunuz. Ama bu
cevap **kendi tasarımınızla çelişiyor** ve jüri bunu yakalar.

#### Cevaptaki iki sorun
**1. "Hemen" mümkün değil.** Soru, riski verilerde **sonradan** görmenizle
ilgiliydi. Aşama B'de sistem uyarı vermediği için veriyi yolculuktan sonra analiz
ediyorsunuz. Bu durumda hasta çoktan evine varmış olur, "hemen haber vermek" diye
bir seçenek yoktur.

**2. Doğrulanmamış cihaza göre müdahale etmek de etik sorun.** Sistemin doğruluğu
henüz bilinmiyor, zaten çalışmanın amacı bunu ölçmek. Doğrulanmamış bir cihazın
alarmıyla hastaya müdahale ederseniz:
- Yanlış alarmla hastayı gereksiz yere korkutabilir veya gereksiz işleme
  yönlendirebilirsiniz.
- Çalışma "gözlemsel" olmaktan çıkar ve "girişimsel" olur. Etik onayınızın
  kapsamı değişir.

#### Doğru cevabın mantığı
Hastanın güvenliğini **cihaz değil, insan** sağlar. Çalışmanın etik gerekçesi
buna dayanır:
- **Standart bakım hiç değişmiyor.** Hemşire değerlendirmesi ve taburculuk
  kuralları aynen sürüyor. Hasta çalışmaya katıldığı için hiçbir şeyden mahrum
  kalmıyor.
- **Araçta bir araştırmacı var.** Protokolünüzde zaten yazıyor. Araştırmacı
  belirtileri gözlüyor ve hasta "kötüyüm" derse **standart prosedür** işliyor:
  araç güvenli yerde durur, 112 aranır, merkeze bilgi verilir. Bu, cihazdan
  bağımsız bir güvenlik ağıdır.
- **Sistemin doğruluğu bilinmiyor.** Klinik karar için kullanılamayacağı onam
  formunda da yazıyor. Doğruluk kanıtlanmadan uyarı vermemek etik açıdan daha
  doğrudur. Bu kavrama klinik araştırmalarda **"klinik denge" (equipoise)** denir.
- **Tesadüfi bulgu politikası önceden belirlenmiş.** Analizde dikkat çekici bir
  bulgu görülürse ne yapılacağı (ör. nefrolog danışmana bildirim) etik kurul
  başvurusunda tanımlanır ve kurul onaylar. Bunu kafanızdan değil, onaylı
  protokole göre yaparsınız.

**Daha güçlü bir cevap:**
> "Hocam, hastanın güvenliğini cihaza bırakmıyoruz. Standart bakım hiç değişmiyor
> ve her yolculukta araçta bir araştırmacı bulunuyor. Hasta belirti bildirirse
> cihazdan bağımsız olarak standart acil prosedürü uyguluyoruz. Cihazın doğruluğu
> henüz kanıtlanmadığı için, onun alarmıyla müdahale etmek yanlış alarm riski
> taşır ve etik açıdan daha sorunlu olur. Sonradan analizde dikkat çekici bir
> bulgu görürsek ne yapacağımız etik kurul onaylı protokolümüzde tanımlı:
> nefrolog danışmanımıza bildiriyoruz, o da hastanın hekimiyle paylaşıyor."

**Not:** Bu soru, etik kuruldan da gelebilir. Başvuru dosyanızda "tesadüfi bulgu"
ve "güvenlik" başlıkları mutlaka bulunsun. (Bölüm 6.3'e eklendi.)

---

### Soru 7 — KVKK ve Firebase
**İkinci jüri üyesi (elektronik mühendisi):**
> "Sunumunuzda sistemin mevcut bir mobil uygulamaya bağlandığını ve Firebase
> kullandığınızı gördüm. Firebase'in sunucuları yurt dışında. Sağlık verisi özel
> nitelikli kişisel veri. KVKK açısından bu mimari nasıl savunulabilir?"

**Provadaki cevabınız:** "Ham veri cihazda kalıyor, Firebase'e sadece uyarı olayı
gidiyor."

**Değerlendirme: 6/10.** Mimarideki doğru kararı söylediniz ve bu iyi. Ama KVKK
bilen bir jüri üyesi hemen şunu sorar: **"Uyarı olayı da sağlık verisi değil
mi?"** Cevap: evet.

#### Neden uyarı olayı da sağlık verisidir?
- "D03 numaralı hastada seviye 2 sağlık uyarısı, saat 14:32" bir sağlık bilgisi
  içerir.
- Firebase'deki `users` koleksiyonunda hastanın adı ve telefonu var. Hasta kodu bu
  kayıtla eşleştirilebiliyorsa veri **kimliği belirlenebilir** sayılır.
- Yani ham veriyi cihazda tutmak riski çok azaltır, ama sorunu **tamamen** çözmez.

#### Cevabı güçlendirecek dört nokta
1. **Çalışmada Firebase'e gerçek veri gitmiyor.** Aşama B gözlemsel, sistem uyarı
   vermiyor. Firebase entegrasyonu sadece **kurgusal demo verisiyle**
   gösteriliyor. Bu zaten PLAN.md'deki kararınız ("gerçek veri Firebase'e
   yüklenmeyecek"). Jürinin sorusunu büyük ölçüde boşa çıkaran en güçlü argüman
   bu.
2. **Veri en aza indirilir.** Bildirim metni sağlık detayı içermez, sadece
   "Hastanızla ilgilenmeniz gereken bir durum var" der. Seviye ve ayrıntı yalnızca
   yetkili koordinatörün ekranında görünür. Uygulamanızda gizli gecikme
   gerekçesini bildirime yazmayan bir kural zaten var, aynı mantık.
3. **Takma ad (pseudonymization).** Olay kaydında isim değil, hasta kodu bulunur.
   Kod–kimlik eşleştirmesi ayrı ve erişimi kısıtlı tutulur.
4. **Gerçek ürün aşamasında** sağlık olayları Türkiye'de barındırılan bir
   sunucuda tutulur veya hukuki yurt dışı aktarım şartları sağlanır. KVKK'nın yurt
   dışı aktarım hükümleri 2024'te değişti, standart sözleşme gibi yeni
   mekanizmalar geldi. Kesin hüküm için bir hukukçuya veya KVKK'nın güncel
   rehberine danışın. Jüriye de "güncel mevzuata göre hukuki görüş alınacak"
   demeniz yeterli.

**Daha güçlü bir cevap:**
> "Ham fizyolojik veri sadece araçtaki cihazda, şifreli olarak kalıyor. Ancak
> uyarı olayının da sağlık verisi olduğunun farkındayız. Bu yüzden araştırma
> aşamasında Firebase'e gerçek hasta verisi hiç gitmiyor. Saha çalışması
> gözlemsel ve uyarı vermiyor, Firebase entegrasyonunu sadece kurgusal verilerle
> gösteriyoruz. Ürün aşamasında bildirim metni sağlık detayı içermeyecek, kayıtlar
> takma adla tutulacak ve sağlık olayları Türkiye'de barındırılan bir sunucuya
> taşınacak ya da güncel KVKK yurt dışı aktarım şartları sağlanacak."

---

### Soru 8 — Neden akıllı saat değil?
**Üçüncü jüri üyesi (yöntem):**
> "Son bir soru. Bugün piyasada nabız, SpO₂, hatta düşme algılama yapan akıllı
> saatler var ve birçok hastanın elinde zaten bir akıllı telefon var. Neden kendi
> bilekliğinizi geliştirdiniz? Hazır bir akıllı saatle aynı işi yapamaz mıydınız?"

**Provadaki cevabınız:** "Akıllı saatin ham PPG verisine erişim yok, diyaliz
senaryosuna özel tasarladık."

**Değerlendirme: 6/10.** İki doğru noktaya değindiniz: ham veriye erişim ve
senaryoya özel tasarım. Ama ilk cümle fazla kesin, jüri bunu çürütebilir.

#### "Erişim yok" demek tam doğru değil
- Tüketici akıllı saatlerin çoğunda ham PPG verisine erişim gerçekten **kapalı
  veya kısıtlı**.
- Ama bazı üreticilerin geliştirici veya araştırma SDK'ları ham PPG verebiliyor.
  Bunlar genellikle iş ortaklığı onayı gerektiriyor ya da araştırma cihazları
  pahalı.
- Daha güvenli ifade şu: "Tüketici saatlerinin çoğunda ham PPG'ye erişim kapalı.
  Erişim verenler ise ya iş ortaklığı onayı istiyor ya da pahalı araştırma
  cihazları."
- Hangi saat ve SDK'ların erişim verdiğini sunumdan önce araştırın. Jüri "X
  markası veriyor ama" derse hazırlıklı olun.

#### Söylemediğiniz güçlü argümanlar
1. **Hasta profili.** Diyaliz hastaları çoğunlukla yaşlı ve kronik hasta. Önemli
   bir kısmının akıllı saati yok, olsa bile şarj etmek ve eşleştirmek zor. Basit,
   tek butonlu bir bileklik bu kullanıcıya daha uygun.
2. **Çok hastalı servis.** Akıllı saat sahibinin telefonuna bağlanır. Sizin
   sisteminizde ise bileklikler **araçtaki merkeze** bağlanıyor ve şoför tek bir
   noktadan bütün hastaları izliyor. Bu, mimari açıdan asıl farkınız.
3. **Araç ivmeölçeriyle birleştirme.** Saat aracın hareketini bilmez. Sizin
   sistemde yol gürültüsünü ayırmak için ikinci ivmeölçer var.
4. **Veri egemenliği.** Saat verisi genellikle üreticinin yurt dışındaki bulutuna
   gider. Sizin sistemde veri araçtaki cihazda kalıyor.
5. **Maliyet.** Bir bileklik birkaç on dolar. Akıllı saat bunun birkaç katı.
6. **Ve en akıllıca kapanış:** "Algoritmamız donanıma bağlı değil. Gelecekte ham
   veri veren bir saate taşınabilir." Bu cümle "biz saatlere rakip değiliz, yöntem
   geliştiriyoruz" mesajı verir.

**Daha güçlü bir cevap:**
> "Tüketici saatlerinin çoğu ham PPG'ye erişim vermiyor, verenler de iş ortaklığı
> onayı istiyor ya da pahalı. Ama asıl sebep senaryonun kendisi: hastalarımız
> çoğunlukla yaşlı, saat kullanmıyor. Saatler sahiplerinin telefonuna bağlanırken
> bizim bileklikler araçtaki tek bir merkeze bağlanıyor ve şoför bütün hastaları
> tek noktadan izliyor. Araç ivmeölçeriyle gürültü ayırma ve verinin araçta
> kalması da saatle mümkün değil. Algoritmamız donanımdan bağımsız, ileride ham
> veri veren bir saate taşınabilir."

---

### Provanın genel değerlendirmesi

| Soru | Konu | Puan |
|---|---|---|
| 1 | Klinik gerekçe | 4 |
| 2 | Olay sıklığı ve maliyet | 6 |
| 3 | Hareket artefaktı | 5 |
| 4 | Adaptif filtre | 6 |
| 5 | Eşikler ve altın standart | 7 |
| 6 | Etik ikilem | 4 |
| 7 | KVKK ve Firebase | 6 |
| 8 | Neden akıllı saat değil | 6 |
| **Ortalama** | | **~5,5 / 10** |

#### Güçlü yanlarınız
- **Dürüstsünüz,** bilmediğinizi uydurmuyorsunuz. Jüri bunu çok takdir eder.
- **Doğru kavramları biliyorsunuz:** ROC, adaptif filtre, altın standart,
  fizibilite.
- **Tasarımı kafanızda tutuyorsunuz:** veri ayrımı, ikinci ivmeölçer.

#### Geliştirmeniz gerekenler
1. **Cevaplarınız çok kısa.** Ortalama tek cümle. Hedef 20–30 saniye. Bunun için
   şu kalıbı kullanın:
   - Kabul et ("Haklısınız hocam...")
   - Cevap ver
   - Kanıt veya rakam ekle
   - Sınırı söyle
2. **Sorunun her parçasını cevaplayın.** 2. soruda maliyeti ve yanlış alarmı
   atladınız.
3. **Rakam yok.** Kanıtınız yok gibi görünüyor. Veri toplayınca köşeli parantezli
   yerleri doldurun ve 5–6 temel rakamı ezberleyin:
   - kalp hızı hatası
   - kullanılabilir pencere oranı
   - AUC
   - saatlik yanlış alarm
   - maliyet
   - örneklem sayısı
4. **Kendi tasarımınızla çelişmeyin.** 6. soru buna örnekti. Etik protokolünüzü ve
   güvenlik prosedürünüzü çok iyi bilin.
5. **Kesin ifadelerden kaçının.** "Hiç veri yok", "erişim yok" gibi ifadeleri jüri
   tek bir karşı örnekle çürütebilir. "Bulamadık", "çoğunda" gibi ifadeler daha
   güvenli.

#### Bu provadan sonra dosyada düzeltilenler
- D3 senaryosu: adaptif filtre referansı **bilek ivmesi** olarak düzeltildi.
- Bölüm 2: olay sıklığı hakkında "hiç veri yok" yerine doğru ayrım eklendi.
- Bölüm 4.1: uyarı olayının da sağlık verisi olduğu ve alınan önlemler eklendi.
- Bölüm 5.3: eşik seçim ölçütü, kişi bazlı çapraz doğrulama, KDOQI olay tanımı ve
  zaman eşleştirmesi eklendi.
- Bölüm 6.3: güvenlik protokolü ve tesadüfi bulgu politikası eklendi.
- Bölüm 7: AUC güven aralığı ve adaptif filtre etkisi analizi eklendi.
- Bölüm 11: S3 ve S8 cevapları güncellendi.

---

## 14. Kaynaklar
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
