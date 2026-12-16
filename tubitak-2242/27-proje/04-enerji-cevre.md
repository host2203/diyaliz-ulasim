# Alan 4: Enerji ve Çevre

---

## 4.1 ✱ Zeytinyağı karasuyunun dereye boşaltılmasını yakalayan sensör çifti  🟢? (sığ tarama)

### Ne yapıyor?
Zeytinyağı fabrikalarının bulunduğu derelere iki ucuz sensör istasyonu konuyor: biri fabrikanın **yukarısına**, biri **aşağısına**. Karasu (fabrikanın atık suyu) dereye boşaltıldığında, iki istasyon arasındaki farktan bunu dakikalar içinde yakalıyor. Olayı, saatini ve tahmini şiddetini İl Çevre Müdürlüğü'ne raporluyor.

### Sorun ve kimin sorunu?
- **Sorun:** Zeytinyağı üretim sezonunda (yaklaşık Kasım–Şubat) çıkan karasu çok yüksek organik yük, fenol ve tuz içerir ve koyu renklidir. Kaçak olarak dereye boşaltıldığında balıkları öldürür, suyu kirletir. Denetim genelde şikâyet üzerine yapılıyor. Boşaltım çoğu zaman gece ve kısa sürede olduğu için yakalanması zor.
- **Kimin sorunu:** Ege, Marmara ve Akdeniz'deki köyler, çiftçiler (sulama suyu), balıkçılar, İl Çevre Müdürlükleri, DSİ.
- **Ölçek:** Türkiye'de kaç fabrika olduğunu ve yıllık karasu miktarını **doğrulamadım**. Raporda Tarım Bakanlığı veya sektör verisi kullan.

### Nasıl?
**Donanım (bir istasyon, ~120–200 $)**
- ESP32 + LoRa veya GSM (köyde LoRa ağ geçidi olmayabilir).
- **İletkenlik (EC) sensörü:** Karasu potasyum tuzları nedeniyle iletkenliği çok yükseltir.
- **Bulanıklık sensörü.**
- **Renk ve soğurma:** AS7341 spektral sensör + beyaz LED ile 8 dalga boyunda geçirgenlik. Karasu kahverengi-siyah renk verir.
- İsteğe bağlı UV soğurma: fenoller UV'yi soğurur. UV-C LED + fotodiyot pahalıdır, ikinci aşamaya bırakılır.
- pH ve sıcaklık (DS18B20).
- Güneş paneli + pil, akış kanalı ve temizleme fırçası.

**Algoritma: yağmuru karasudan ayırmak**
Asıl zorluk yağmurdur, çünkü yağmur da bulanıklığı artırır. Ama imzaları farklıdır:

| Olay | Bulanıklık | İletkenlik | Koyu renk (soğurma) |
|---|---|---|---|
| Yağmur sonrası çamur | ↑ | ↓ (seyrelme) | Hafif, toprak rengi |
| Karasu | ↑ | ↑↑ | ↑↑ kahverengi-siyah |

1. Her sensör için sezonsal ve günlük taban çizgisi öğrenilir.
2. Değişim noktası tespiti: CUSUM ile çok değişkenli bir anomali skoru.
3. Sınıflandırma: (EC artışı, soğurma artışı, bulanıklık artışı, yağış verisi) → karasu / yağmur / diğer. Önce kural tabanlı, sonra veri birikince lojistik regresyon.
4. **Yukarı ve aşağı istasyon farkı:** Aşağıda var, yukarıda yoksa kaynak iki istasyon arasındadır.
5. Şiddet tahmini: laboratuvarda çıkarılan seyreltme kalibrasyon eğrisinden yaklaşık karasu oranı.

**Veri**
- **Laboratuvar (zorunlu ilk adım):** Bir fabrikadan gerçek karasu örneği alınır. Dere suyuyla seyreltme serisi hazırlanır (ör. 1:10'dan 1:10.000'e). Her seyreltmede sensör okumaları alınır. Üniversite çevre mühendisliği laboratuvarında **KOİ (kimyasal oksijen ihtiyacı)** ölçümü yapılır. Bu, altın standarttır.
- **Saha:** Bir üretim sezonu boyunca 2–3 dere noktası.

**Doğrulama**
- Tespit sınırı: hangi seyreltmede güvenilir tespit yapılabiliyor.
- Sensör skoru ile KOİ arasındaki korelasyon.
- Sahada: yağmur olaylarında yanlış alarm oranı. Bilinen boşaltım olaylarıyla eşleşme (il müdürlüğü kayıtları veya köylü bildirimi).

### Farkımız
- Kanalizasyon ve yağmur suyu kanallarında kaçak boşaltım tespiti yapan ucuz sensör çalışmaları var: İspanya, Melbourne, Kaliforniya (2024).
- Sulama kanalında yağ tespiti yapan optik sensör var (2021).
- **Bulamadığım:** Zeytinyağı karasuyuna özgü imzayı (iletkenlik + renk) kullanıp yağmuru ayıran ve yukarı-aşağı istasyon çiftiyle kaynağı daraltan bir sistem.
- **Dikkat:** Tarama İngilizce yapıldı. İspanya, İtalya ve Yunanistan da büyük zeytinyağı üreticisi. "alpechín vertido sensor" (İspanyolca) ve DergiPark'ta "karasu deşarj izleme" diye mutlaka ara.

### Hipotez
- H1: Sistem laboratuvarda belirli bir seyreltmeye kadar (hedef ≥1:1000, ölçülecek) karasuyu tespit eder.
- H2: Sahada yağmur kaynaklı bulanıklık olaylarının ≥%90'ı karasu olarak sınıflandırılmaz.

### Bütçe
- 3 istasyon × ~180 $ + laboratuvar KOİ ölçümleri (üniversite içinde düşük maliyetli olabilir) ≈ **600–800 $**.

### Riskler ve etik
- İnsan verisi yok, etik kurul gerekmez. Bu büyük bir avantaj.
- **Hukuki ve sosyal hassasiyet:** Sistem bir fabrikayı "suçlu" gösterebilir. Veriyi sadece yetkili kuruma (İl Çevre Müdürlüğü) ver, kamuya isim verme.
- Dereye montaj için DSİ veya belediye izni gerekebilir.
- Sensörün kirlenmesi (biyofilm, yağ): temizleme ve referans kontrolü gerekli.
- Sezon kısa. Laboratuvar aşamasını sezondan önce bitir.

### İlk 2 hafta
Karasu bulamazsan geçici olarak koyu demlenmiş çay + tuz ile laboratuvar benzetimi yap. EC + AS7341 okumalarının seyreltmeyle değiştiğini göster. Sonra gerçek karasuya geç.

### Olası jüri sorusu
**"Ucuz sensörler KOİ ölçmez, nasıl güveneceğiz?"**
"Doğru, KOİ ölçmüyoruz. Amacımız olay tespiti, konsantrasyon ölçümü değil. KOİ'yi laboratuvarda altın standart olarak kullanıp sensör skorumuzla korelasyonunu çıkarıyoruz. Sahada ise 'şu saatte şu iki nokta arasında olay oldu' diyoruz. Ölçüm ve yaptırım resmi kurumun işi."

---

## 4.2 Çamaşır makinesi atık suyunda mikrofiber sayımı (Nile Red floresan)  🟡

### Ne yapıyor?
Çamaşır makinesinin atık su hortumuna bağlanan bir ölçüm hücresi, sudan küçük örnekler alıyor. Bu örnekleri Nile Red boyasıyla boyuyor ve mavi ışık altında kamerayla bakıyor. Sentetik liflerin parladığı görüntüden lifleri sayıyor. Böylece farklı kumaşların, sıcaklıkların ve programların ne kadar mikrofiber saldığı karşılaştırılabiliyor.

### Sorun ve kimin sorunu?
- **Sorun:** Sentetik kıyafetler yıkanırken mikroplastik lifler döker. Bunlar arıtmadan kaçıp denize ulaşır. Hangi programın daha az döktüğünü ölçmek için laboratuvar mikroskobu gerekiyor.
- **Kimin sorunu:** Çevre, beyaz eşya üreticileri (program tasarımı), tekstil firmaları, tüketiciler.

### Nasıl?
**Donanım (~250 $)**
- Raspberry Pi 4 + HQ kamera + makro lens.
- 470 nm mavi LED dizisi (uyarma) ve turuncu uzun dalga geçiren filtre (emisyon, ~>550 nm).
- Akış hücresi: lam veya ince kanal. Peristaltik pompa ile örnek alma.
- Nile Red çözeltisi (laboratuvardan).

**Algoritma**
1. Arka plan çıkarma, eşikleme ve bağlı bileşen analizi.
2. Her parçacık için uzunluk, en-boy oranı ve parlaklık hesaplanır. Lif = uzun ve ince.
3. Hacim başına lif sayısı, yıkama boyunca zaman serisi olarak çıkar.

**Bilinen sınır:** Nile Red bazı doğal organik maddeleri ve pamuktaki yağlı maddeleri de boyayabilir. Bu yüzden:
- Kumaş başına "yalnız pamuk" kontrol yıkaması yapılır.
- Parlaklık ve şekil eşikleri, saf polyester ve saf pamuk lifleriyle kalibre edilir.
- Sentetik ve doğal lifi tam ayıramıyorsak bunu sınır olarak raporla.

**Doğrulama**
- Atık su filtreden süzülür ve mikroskopla elle sayılır. Bu, referans ölçümdür.
- Cihaz sayısı ile elle sayım arasında korelasyon ve geri kazanım oranı (%).
- Deney deseni: kumaş (polyester, akrilik, pamuk) × program (30, 40, 60 °C) × sıkma hızı, tekrarlı.

### Farkımız
- Torino Politeknik çamaşır makinesi suyunda floresan yöntemi kullanmış. Ucuz Nile Red cihazları da var.
- **Bulamadığım:** Makine çıkışına takılan ve yıkama boyunca sürekli ölçen bir sensör. Fark "sürekli ve yerinde" olması.

### Hipotez
- H1: Cihaz sayımı ile mikroskop sayımı arasında r ≥ 0,85 çıkar.
- H2: Program ve kumaş türü mikrofiber salınımını anlamlı olarak etkiler (ANOVA).

### Bütçe
**~250 $** + Nile Red ve laboratuvar sarf malzemesi.

### Riskler ve etik
- Nile Red bir laboratuvar kimyasalı. Eldiven kullan, laboratuvar güvenliğine uy, atığı doğru imha et.
- Pamuk tozu (lint) baskın çıkabilir. Kontrol deneyleri bu yüzden şart.
- İnsan verisi yok.

### İlk 2 hafta
Polyester bir kumaştan elle lif kopar, Nile Red ile boya. Mavi LED + filtre + Pi kamera ile parlayan lifleri görüntüle ve say.

### Olası jüri sorusu
**"Mikroplastiği nasıl ayırıyorsunuz, Nile Red her şeyi boyamıyor mu?"**
"Tamamen ayırmıyoruz, bu yöntemin bilinen bir sınırı. Kontrol yıkamaları ve şekil-parlaklık eşikleriyle hatayı ölçüyoruz ve raporluyoruz. Amacımız mutlak sayı değil, programlar arası karşılaştırma. Karşılaştırmada sistematik hata büyük ölçüde sadeleşiyor."

---

## 4.3 ✱ Kombinin gerçekten yoğuşup yoğuşmadığını ölçüp ayar öneren cihaz  🟡

### Ne yapıyor?
Yoğuşmalı kombilerde verim, kombiye dönen suyun sıcaklığına bağlı. Dönüş suyu yeterince soğuk değilse (yaklaşık 55 °C'nin altına inmiyorsa) kombi yoğuşma yapmaz ve "yoğuşmalı" olmasının faydası kaybolur. Bu cihaz kombinin dışına, borulara ve yoğuşma suyu hortumuna takılıyor. **Kombi gerçekte ne kadar süre yoğuşmada çalışıyor** ölçüyor ve kullanıcıya "kalorifer suyu sıcaklığını şu değere düşür" gibi ayar önerisi veriyor.

### Sorun ve kimin sorunu?
- **Sorun:** Türkiye'de evlerin büyük kısmı kombiyle ısınıyor. Birçok kullanıcı kalorifer sıcaklığını en yükseğe ayarlıyor. Bu durumda kombi yoğuşmaz. Kısa aralıklarla açılıp kapanma (sık devreye girme) da verimi düşürür. Kullanıcı bunu göremiyor.
- **Kimin sorunu:** Hane halkı (doğalgaz faturası), enerji verimliliği politikası, kombi servisleri.
- **Kazanç:** Kaynaklar, iyi ayarlanmış yoğuşmalı kombinin klasik kombiye göre %10–12'ye kadar avantaj sağladığını, ayar değişiklikleriyle ise birkaç % tasarruf olduğunu söylüyor (Minnesota CEE çalışmasında ~%3). **Abartma.**

### Nasıl?
**Donanım (~60–80 $)**
- ESP32.
- 2 × DS18B20: gidiş ve dönüş borusuna kelepçeyle, üstü yalıtılarak.
- **Yoğuşma suyu sayacı:** Yoğuşma hortumunun çıkışına küçük bir devrilen kepçe (yağmur ölçer gibi) veya iletken damla sensörü konur. Damla hızı yoğuşmanın **doğrudan** göstergesidir. Projenin ayırt edici parçası bu.
- Dış ortam sıcaklık sensörü veya hava durumu API'si.
- İsteğe bağlı: doğalgaz sayacının darbe çıkışı ya da sayaç göstergesini kamerayla okuyup OCR yapmak.
- **Hiçbir gaz parçasına dokunulmaz.** Tüm sensörler dışarıdan takılır.

**Algoritma**
1. Yoğuşma oranı = yoğuşma suyu (mL/saat) / beklenen en yüksek değer, ya da dönüş sıcaklığının 55 °C'nin altında kaldığı süre oranı. İkisi karşılaştırılır.
2. Sık devreye girme tespiti: gidiş sıcaklığı dalga şeklinde saatteki açılma sayısı.
3. Isıtma derece-günü (HDD) ile normalleştirilmiş tüketim: m³ gaz / HDD.
4. **Öneri motoru:** "Gidiş sıcaklığını 70'ten 55'e düşür" gibi. Evin ısınma ihtiyacını karşılayan en düşük gidiş sıcaklığı, oda sıcaklığı geri bildirimiyle adım adım bulunur.

**Doğrulama: A/B haftaları**
- Aynı evde dönüşümlü haftalar: (A) kullanıcının alışık olduğu ayar, (B) cihazın önerisi.
- Ölçüt: m³ / HDD ve oda sıcaklığı konforu (hedef sıcaklıkta kalma süresi).
- 5–10 ev, kış boyunca.
- Ek ölçüt: yoğuşma suyu miktarı ile dönüş sıcaklığı arasındaki ilişki.

### Farkımız
- Yoğuşma için dönüş sıcaklığının önemi iyi biliniyor. İngiltere'de saha çalışmaları var, forumlarda kendin-yap ölçümler var.
- **Bulamadığım:** Yoğuşma suyunu doğrudan sayan, ucuz ve dışarıdan takılan bir cihaz ve buna dayalı ayar önerisi.
- Türkiye'deki daire tipi kombi kullanımına odaklanmak da bir fark.

### Hipotez
- H1: Önerilen ayarla m³/HDD anlamlı olarak düşer ve konfor bozulmaz.
- H2: Yoğuşma suyu hızı ile dönüş sıcaklığı arasında güçlü negatif ilişki vardır.

### Bütçe
- Ev başına ~70 $ → 8 ev ≈ **560 $**.

### Riskler ve etik
- **Güvenlik:** Gaz hattına, kombinin içine ve elektrik kartına dokunma. Sadece dış yüzey sensörleri kullan.
- Ev verisi ve gönüllü katılımcı olduğu için açık rıza al. Danışmanına etik kurul gerekip gerekmediğini sor.
- Kış tek bir sezon. Erken kurulum yap.
- Evler arası farklar büyük. Her ev kendi kontrol grubu olduğu için A/B deseni bu sorunu çözer.

### İlk 2 hafta
Kendi evindeki (ya da bir yakınının) kombide gidiş ve dönüş boru sıcaklıklarını kaydet. Yoğuşma hortumunun altına ölçekli kap koyup saatlik miktarı yaz. İki farklı kalorifer ayarında karşılaştır.

### Olası jüri sorusu
**"Kombiler zaten akıllı termostatla geliyor, ne farkı var?"**
"Akıllı termostat oda sıcaklığını yönetiyor. Kombinin yoğuşup yoğuşmadığını ölçmüyor. Biz yoğuşma suyunu doğrudan sayarak verimin gerçekte ne olduğunu gösteriyoruz ve ayar öneriyoruz. Etkisini aynı evde A/B haftalarıyla, derece-güne göre normalleştirilmiş tüketimle ölçüyoruz."
