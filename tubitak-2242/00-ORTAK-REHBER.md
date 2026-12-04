# TÜBİTAK 2242 — Ortak Hazırlık Rehberi

Bu dosya dört projenin hepsinde geçerli olan süreçleri, kuralları, olası
senaryoları ve kontrol listelerini toplar. Projelere özel ayrıntılar ayrı
dosyalardadır:

- `01-diyaliz-donus-izleme.md`
- `02-kucukbas-gevis-tasmasi.md`
- `03-otizm-sinif-ortam-olcer.md`
- `04-kaynak-egitim-geri-bildirim.md`

> **Önemli uyarı:** Aşağıda "✅ Doğrulandı" diye işaretlenen bilgiler 2026
> kaynaklarından alınmıştır. "⚠️ Doğrulayın" diye işaretlenenler ya eski yıllara
> aittir ya da kaynaklar çelişmektedir. 2027 çağrısı yayımlandığında **ilk iş
> şartnameyi baştan sona okuyun** ve bu dosyayı güncelleyin.

---

## 1. Yarışmanın yapısı

| Konu | Bilgi | Durum |
|---|---|---|
| Ana alan sayısı | 9 (Akıllı Şehirler ve Ulaşım, Bilgi ve İletişim Teknolojileri, Eğitim, Enerji ve Çevre, Gıda ve Tarım, Makine İmalatı ve Otomotiv, Sağlık, Savunma-Uzay-Havacılık, Sosyal Yenilikçilik ve Girişimcilik) | ✅ 2026 TÜBİTAK duyurusu |
| Değerlendirme ölçütleri | Özgünlük/Yenilikçilik · Yöntem ve Süreç · Uygulanabilirlik ve/veya Kullanılabilirlik · Katma Değer ve/veya Yaygın Etki | ✅ |
| Benzerlik taraması | Başvurular geçmiş yıl projeleri ve yayımlanmış metinlerle karşılaştırılıyor, yüksek benzerlik eleme sebebi | ✅ |
| Etik ihlal | Tespit edilirse proje elenir, ödül verilmişse geri alınır | ✅ |
| Aşamalar | Ön değerlendirme → Bölge (jüri önünde sözlü sunum) → Final | ✅ |
| Ön değerlendirme puanının bölge puanına etkisi | %30 olarak geçiyor | ⚠️ Doğrulayın |
| Takım büyüklüğü | İTÜ 2026 duyurusu en fazla 5 kişi diyor, eski bir sayfada 3 geçiyor | ⚠️ Doğrulayın |
| Danışman | Üniversite düzeyinde danışman şartı ve sayısı | ⚠️ Doğrulayın |
| Bir öğrenci birden fazla projede yer alabilir mi | Belirsiz | ⚠️ Doğrulayın |
| 2026 takvimi | Fikir başvurusu Nisan başı, rapor teslimi Nisan sonu, final Haziran ortası | ✅ 2026 için. 2027 benzer olabilir. |
| Ödül miktarları | Şartnameden şartnameye değişiyor | ⚠️ Doğrulayın |
| Rapor sayfa sınırı, sunum süresi | Bulamadım | ⚠️ Şartnameden alın |
| Yapay zekâ kullanımı kuralı | Bulamadım | ⚠️ Şartnameden kontrol edin (aşağıdaki 6. bölüme bakın) |

### Şartname geldiğinde mutlaka bakılacak maddeler
- [ ] Başvuru ve rapor teslim tarihleri (saat dahil)
- [ ] Takım üye sınırı, karma takım (farklı bölüm/üniversite) serbest mi
- [ ] Danışman şartı ve danışmanın kimler olabileceği (doktoralı mı, öğretim görevlisi olur mu)
- [ ] Bir öğrencinin kaç projede yer alabileceği
- [ ] Mezun/hazırlık/yüksek lisans öğrencisinin katılım hakkı
- [ ] Proje raporu şablonu, sayfa sınırı, yazı tipi, dosya biçimi ve boyutu
- [ ] Etik kurul belgesinin **ne zaman** istendiği (başvuruda mı, bölgede mi)
- [ ] Daha önce başka bir yarışmaya katılmış veya ödül almış projenin durumu
- [ ] Patent başvurusu yapılmış projenin durumu
- [ ] Sunum süresi, soru-cevap süresi, demo/prototip getirme kuralları
- [ ] Ödül ve destek koşulları
- [ ] Yapay zekâ araçlarının kullanımına dair hüküm

---

## 2. Takım kurma

### Önerilen rol dağılımı (5 kişilik takım için)
| Rol | Sorumluluk | Hangi bölümden iyi olur |
|---|---|---|
| Proje lideri + yazılım | Takvim, rapor bütünlüğü, ana yazılım | Bilgisayar müh. (siz) |
| Gömülü sistem / donanım | Devre, lehim, kutu tasarımı, güç | Elektrik-Elektronik müh. |
| Veri / makine öğrenmesi | Sinyal işleme, model, istatistik | Bilgisayar / Endüstri müh. |
| Alan uzmanı öğrenci | Saha bilgisi, protokol, etik dosyası | Projeye göre: hemşirelik, veteriner, özel eğitim, makine/metal |
| Sunum + dokümantasyon + saha koordinasyonu | Görseller, video, kurum yazışmaları | Herhangi bir bölüm |

**Neden alan uzmanı öğrenci önemli?** Jüride genellikle projenin alanından bir
akademisyen vardır ve "bu sistemin kullanıcısını tanıyor musunuz?" sorusu gelir.
Takımda hemşirelik veya veterinerlik öğrencisi olması bu soruyu kendiliğinden
cevaplar.

### Danışman ve eş danışman
- **Ana danışman:** Bilgisayar veya elektronik bölümünden, gömülü sistemler,
  sinyal işleme ya da makine öğrenmesi alanında çalışan biri.
- **Alan danışmanı:** Nefrolog, veteriner hekim, özel eğitim akademisyeni veya
  kaynak teknolojisi öğretim görevlisi. Şartname tek danışmana izin veriyorsa
  alan uzmanını "işbirliği yapılan uzman" olarak raporda belirtin ve destek
  yazısı alın.

### Danışmana gönderilecek e-posta şablonu
```
Konu: TÜBİTAK 2242 projesi için danışmanlık talebi – [Proje adı]

Sayın [Unvan Ad Soyad],

[Bölüm]ümüzün [sınıf]. sınıf öğrencisiyim. TÜBİTAK 2242 Üniversite Öğrencileri
Araştırma Proje Yarışması'na "[proje adı]" başlıklı bir projeyle katılmayı
planlıyoruz.

Kısaca: [2–3 cümlelik problem ve çözüm].

Literatür taraması yaptık. [En yakın çalışma] gibi çalışmalar var ancak
[farkımız]. Prototip için [donanım] kullanmayı planlıyoruz.

[Hocamızın] [ilgili çalışma alanı] alanındaki çalışmalarından dolayı
danışmanımız olmanızı çok isteriz. Uygun olduğunuz bir zamanda 15 dakikalık
bir görüşmede projeyi ve hazırladığımız ön taslağı sunmak isteriz.

Saygılarımla,
[Ad Soyad] – [Telefon]
```

---

## 3. Genel takvim (2027 için tahmini)

| Hafta | İş | Çıktı |
|---|---|---|
| Aralık 1–2 | Proje seçimi, danışman görüşmesi | Danışman onayı |
| Aralık 3–4 | Saha kurumuyla temas, etik kurul araştırması | Kurum niyet yazısı |
| Ocak 1–2 | Etik kurul başvurusu, parça siparişi | Başvuru numarası |
| Ocak 3–4 | Donanım prototipi v1 (breadboard) | Çalışan sensör okuma |
| Şubat | Veri toplama yazılımı, laboratuvar testleri | Kalibrasyon verisi |
| Mart | Pilot veri, ilk model, rapor taslağı | Rapor v1 |
| Nisan | Fikir başvurusu ve rapor teslimi (tarihi doğrulayın) | Teslim |
| Nisan–Mayıs | Ana veri toplama, prototip v2 (kutulu) | Sonuç tabloları |
| Mayıs–Haziran | Sunum, demo, prova | Bölge/final sunumu |

**Kritik yol:** Etik kurul. Kurullar ayda bir veya iki kez toplanır, düzeltme
istenirse süre iki katına çıkar. **Ocak sonuna kadar başvurmamışsanız insan veya
hayvan verisi içeren aşamaları B planına çekmeniz gerekir.**

---

## 4. Etik kurul — hangi kurul, hangi belge?

| Proje | Muhtemel kurul | Not |
|---|---|---|
| 1. Diyaliz | Girişimsel Olmayan Klinik Araştırmalar Etik Kurulu (tıp fakültesi) | Hasta katılımı varsa kesin gerekir. Sağlıklı gönüllü aşaması için de genellikle gerekir. |
| 2. Koyun | Hayvan Deneyleri Yerel Etik Kurulu (HADYEK) | Girişimsel değilse "etik kurul izni gerekmez" yazısı da alınabilir. Kurula sorun. |
| 3. Otizm | Sosyal ve Beşeri Bilimler (veya Bilimsel Araştırma ve Yayın) Etik Kurulu + İl MEM araştırma izni | Sadece ortam ölçümü yapılıyorsa daha basit. Uzman anketi de onay gerektirebilir. |
| 4. Kaynak | Sosyal ve Beşeri Bilimler Etik Kurulu | Öğrenci katılımcılar için. 18 yaş altı varsa veli onamı. |

### Etik dosyasında genellikle istenenler
1. Başvuru formu (amaç, yöntem, katılımcı sayısı, dahil etme/hariç tutma ölçütleri)
2. Bilgilendirilmiş gönüllü onam formu
3. Veri toplama araçları (anket, gözlem formu)
4. Kurum izin yazısı (hastane, okul, çiftlik, atölye)
5. Araştırmacıların özgeçmişleri
6. Bütçe ve sigorta (klinik araştırmalarda)
7. Kullanılan cihazın tanımı ve güvenlik açıklaması

### Gönüllü onam formunun asgari maddeleri
- Araştırmanın amacı, sade dille
- Ne yapılacağı ve ne kadar süreceği
- Olası riskler ve rahatsızlıklar
- Gönüllülük, istediği an ayrılabilme ve bunun bakımı/notunu etkilemeyeceği
- Toplanacak veri, nerede saklanacağı, ne kadar süre saklanacağı, kimlerin göreceği
- Anonimleştirme
- Cihazın tıbbi cihaz **olmadığı**, tanı veya tedavi amacı taşımadığı
- İletişim bilgileri (araştırmacı + danışman + etik kurul)

---

## 5. KVKK özeti

- **Sağlık verisi ve biyometrik veri özel nitelikli kişisel veridir.** Açık rıza ve
  ek güvenlik önlemleri gerekir.
- **En az veri ilkesi:** Ad, TC kimlik numarası, adres toplamayın. Katılımcıya kod
  verin (D01, D02...). Kod–isim eşleştirme listesi kağıt üzerinde danışmanda
  kilitli dursun.
- **Yurt dışına aktarım:** Firebase, Google Drive, ChatGPT gibi hizmetler veriyi
  yurt dışında işleyebilir. Ham sağlık verisini buralara yüklemeyin. Yerel diskte,
  şifreli tutun.
- **Ses ve görüntü:** Ses kaydı ve video kişisel veridir. Otizm ve kaynak
  projelerinde ham ses kaydı tutmayın veya sadece katılımcının onayıyla ve
  kısa süre tutun.
- Proje bittiğinde veriyi ne yapacağınızı (silme / anonim olarak yayımlama)
  baştan yazın.

---

## 6. Rapor yazma

### Bölüm bazında ipuçları (ölçütlere göre)
| Ölçüt | Raporda ne olmalı |
|---|---|
| Özgünlük | En yakın 5–8 çalışmanın tablosu: çalışma, yöntem, eksik yönü, bizim farkımız. Tablo "biz her şeyi yapıyoruz" gibi görünmesin, dürüst olsun. |
| Yöntem | Ölçülebilir hedefler, referans cihazla karşılaştırma, istatistik testi, örneklem gerekçesi, iş paketleri |
| Uygulanabilirlik | Prototip fotoğrafları, maliyet tablosu, risk/B planı tablosu, kurum destek yazıları |
| Yaygın etki | Kullanıcı sayısı (resmi istatistikle), maliyet karşılaştırması, açık kaynak/açık veri, yayın veya girişim planı |

### Hedefleri SMART yazın
- ❌ "Hastaların sağlığını izleyen bir sistem geliştirmek"
- ✅ "Araç içinde, referans cihaza göre kalp hızını ortalama ±5 atım/dk hata ile
  ölçen ve saatte en fazla 1 yanlış alarm üreten bir bileklik geliştirmek"

### Benzerlik ve yapay zekâ
- Raporu **kendi cümlelerinizle** yazın. Bu dosyalardaki metinleri olduğu gibi
  kopyalamayın. Bunlar sizin için hazırlık notlarıdır, rapor metni değil.
  Kopyalanan metin benzerlik taramasına takılabilir ve jüri sorularında
  zorlanırsınız.
- Şartnamede yapay zekâ kullanımına dair hüküm varsa ona uyun. Hüküm yoksa bile
  danışmanınıza danışın ve kullandıysanız dürüstçe belirtin.
- Literatürden alınan her bilgi için kaynak gösterin. Bu dosyalardaki
  kaynakların hepsini açıp okuyun. Okumadığınız kaynağı rapora koymayın,
  jüri sorabilir.

---

## 7. Genel senaryolar ve B planları

| # | Senaryo | Ne yapılır |
|---|---|---|
| G1 | Danışman 1 hafta içinde dönmüyor | Bölüm sekreterliğinden randevu alıp yüz yüze gidin. Paralel olarak 2. aday hocaya yazın. |
| G2 | Takımdan biri ayrılıyor | Her işin bir "yedek sorumlusu" olsun. Kod ve belgeler ortak depoda (GitHub) tutulsun, kimse işini kendi bilgisayarında saklamasın. |
| G3 | Parça geç geliyor veya bozuk çıkıyor | Kritik parçaları **2 adet** ve iki farklı satıcıdan alın. Bir parça bozulursa çalışmaya devam edilsin. |
| G4 | Bütçe yok | Üniversitenin BAP birimi, bölüm laboratuvarı, danışmanın proje bütçesi, sponsor firma. Projelerin hepsi düşük maliyetli tasarlandı. |
| G5 | Etik kurul reddediyor veya gecikiyor | Her proje dosyasında "insan/hayvan verisi olmadan yapılabilecek kapsam" var. Bunu B planı olarak raporda baştan yazın. |
| G6 | Saha kurumu (hastane, çiftlik, okul) vazgeçiyor | En az iki aday kurumla görüşün. Laboratuvar ortamında simülasyonla devam edilebilecek deney tasarımı hazır olsun. |
| G7 | Rapor tesliminden sonra benzer bir proje/yayın çıkıyor | Sunumda bunu kendiniz söyleyin: "Bu çalışma çıktı, bizim farkımız şu." Saklamak en kötü seçenek. |
| G8 | Sonuçlar beklenenden kötü çıkıyor | Dürüstçe raporlayın, nedenini analiz edin ve iyileştirme planı sunun. Jüri sonucun kötü olmasını değil, yöntemin zayıf olmasını cezalandırır. Negatif sonuç da bir bulgudur. |
| G9 | Sunum sırasında demo çalışmıyor | Her zaman **yedek demo videosu** hazır olsun. Ayrıca cihaz, sunumdan önceki gece şarj edilmiş ve yedek kablosuyla birlikte gelsin. |
| G10 | Sunum salonunda internet yok | Demo internetsiz çalışabilmeli. Raspberry Pi kendi Wi-Fi erişim noktasını açabilir. Sunum dosyası USB'de ve PDF olarak da yanınızda olsun. |
| G11 | Jüri "bu zaten yapılmış" diyor | Farkımız tablosunu ekrana getirin: "Evet, X yapmış ama şu eksikti, biz şunu ekledik." Literatürü bildiğinizi göstermek artı puandır. |
| G12 | Jüri "bunu ticari ürün yapar mısınız" diyor | Maliyet tablosu, hedef müşteri, satış/hizmet modeli, sonraki adım (TÜBİTAK 1512 BiGG, teknokent, KOSGEB). 1 slayt yedek hazır olsun. |
| G13 | Jüri sizin alanınız dışında teknik bir soru soruyor | "Bu konuda takımdaki [alan uzmanı] arkadaşım cevap versin" ya da "Bunu bilmiyorum, ancak şöyle araştırırdım" deyin. Uydurmayın. |
| G14 | Fikir başvurusu aşamasında elenme | Gerekçeyi isteyin. Proje başka yarışmalara uyarlanabilir: TEKNOFEST'in ilgili tematik yarışmaları, TÜBİTAK 2209-A (üniversite öğrencileri araştırma projeleri desteği), bitirme projesi. |
| G15 | Patent / fikri mülkiyet sorusu | Proje bilgilerini yayımlamadan önce üniversitenin teknoloji transfer ofisine danışın. Yarışma kuralı patentli projeye izin veriyor mu kontrol edin. |
| G16 | Bilgisayar bozuluyor / veri kayboluyor | 3-2-1 yedekleme: 3 kopya, 2 farklı ortam, 1'i başka yerde. Ham veri her gün şifreli harici diske. |

---

## 8. Genel jüri soruları (her projede gelebilir)

1. **"Projenizin özgün yönü tam olarak nedir?"**
   → Tek cümlelik cevap ezberleyin. Her proje dosyasında var.
2. **"Literatürde en yakın çalışma hangisi ve sizden farkı ne?"**
   → İsim, yıl ve fark. Tabloyu gösterin.
3. **"Neden Arduino/Raspberry Pi? Gerçek ürün böyle mi olur?"**
   → "Prototip ve maliyet kanıtı için. Ürünleşme aşamasında özel PCB ve
   düşük güçlü mikrodenetleyiciye geçilir, algoritma aynı kalır."
4. **"Sisteminizin doğruluğunu neye göre ölçtünüz?"**
   → Referans cihaz, metrik, sonuç. Asla "test ettik, çalışıyor" demeyin.
5. **"Örneklem küçük değil mi?"**
   → "Evet, bu bir fizibilite / pilot çalışma. Etki büyüklüğünü hesapladık ve
   daha büyük bir çalışma için gereken örneklemi şu yöntemle tahmin ettik."
6. **"Yanlış alarm olursa ne olur?"**
   → Yanlış alarm oranı ve onu düşürmek için yaptığınız tasarım.
7. **"Verilerin gizliliği nasıl sağlanıyor?"**
   → Yerel saklama, kodlama, buluta sadece olay gitmesi, KVKK.
8. **"Maliyeti nedir, ticari alternatife göre ne kadar ucuz?"**
   → Tablo.
9. **"Sahada gerçekten denediniz mi?"**
   → Fotoğraf/video kanıtı. Denemediyseniz açıkça söyleyin ve planı anlatın.
10. **"Etik kurul onayınız var mı?"**
    → Belge numarası.
11. **"Takımda kim ne yaptı?"**
    → Her üye kendi kısmını 30 saniyede anlatabilmeli.
12. **"Projenin bir sonraki adımı ne?"**
    → Yayın, ürünleşme, daha büyük saha çalışması.
13. **"Bu sistemi kim satın alır / kim kullanır?"**
    → Somut kurum adları ve sayılar.
14. **"En büyük zorluğunuz neydi?"**
    → Teknik bir zorluk ve nasıl çözdüğünüz. Bu soru sizi parlatma fırsatıdır.
15. **"Yapay zekâ modeli neden bu karara vardı, açıklayabilir misiniz?"**
    → Hangi özelliklerin etkili olduğunu gösteren grafik (özellik önemi) hazırlayın.

---

## 9. Sunum şablonu (10 dakikalık varsayım; süreyi şartnameye göre ayarlayın)

| Dakika | Slayt | İçerik |
|---|---|---|
| 0:00–0:45 | 1–2 | Kısa hikâye + problemin büyüklüğü (resmi sayı) |
| 0:45–1:30 | 3 | Mevcut çözümler ve eksikleri |
| 1:30–2:30 | 4 | Bizim çözümümüz (tek görsel) + özgün yön tek cümle |
| 2:30–4:00 | 5–6 | Sistem mimarisi, donanım, yazılım |
| 4:00–5:30 | 7 | **Canlı demo** (yedek: video) |
| 5:30–7:30 | 8–9 | Deney yöntemi + sonuçlar (grafik, tablo, metrik) |
| 7:30–8:30 | 10 | Maliyet, yaygın etki, kullanıcılar |
| 8:30–9:30 | 11 | Sınırlılıklar ve gelecek çalışmalar |
| 9:30–10:00 | 12 | Teşekkür + iletişim |

**Yedek slaytlar** (soru gelirse gösterilir): ayrıntılı devre şeması, ek sonuç
grafikleri, istatistik ayrıntıları, maliyet kırılımı, etik belgesi, iş modeli.

### Prova kuralı
- En az 5 tam prova. En az 2'si **tanımadığınız** birine (başka bölümden hoca,
  arkadaş) yapılsın ve size soru sorsun.
- Kronometreyle çalışın. Süre aşılırsa jüri sunumu keser.

---

## 10. Sunum günü kontrol listesi

- [ ] Cihazlar şarjlı, yedek pil/powerbank
- [ ] Yedek kablolar (USB-C, micro-USB, HDMI, adaptör)
- [ ] Laptop şarjlı, adaptörü yanında
- [ ] Sunum: laptopta + USB'de + PDF + bulutta
- [ ] Demo videosu (internetsiz oynatılabilir)
- [ ] Raspberry Pi kendi erişim noktası ile çalışıyor (internet gerekmez)
- [ ] Etik kurul onayı ve kurum yazılarının çıktısı
- [ ] Rapordan 2 basılı kopya
- [ ] Kartvizit veya proje broşürü (isteğe bağlı)
- [ ] Takım üyelerinin hepsi kendi bölümünü anlatabiliyor
- [ ] Zor sorular listesi bir kez daha gözden geçirildi

---

## 11. Kaynaklar (genel)

- [TÜBİTAK – 2242 2026 ön değerlendirme duyurusu](https://tubitak.gov.tr/en/announcement/2242-university-students-research-project-competitions-preliminary-evaluation-results-announced)
- [İTÜ – TEKNOFEST 2026 TÜBİTAK 2242 duyurusu](https://odak.itu.edu.tr/duyurular/2026/03/07/teknofest-2026-2242)
- [TEKNOFEST – 2242 Şartnamesi (2024)](https://cdn.teknofest.org/media/upload/userFormUpload/2242_%C3%9Cniversite_%C3%96%C4%9Frencileri_Ara%C5%9Ft%C4%B1rma_Proje_Yar%C4%B1%C5%9Fmalar%C4%B1_%C5%9Eartnamesi_2_tbblF.pdf)
- [Güncel Eğitim – 2242 derlemesi](https://www.guncel-egitim.org/tubitak-universite-ogrencileri-arastirma-proje-yarismalari/)
