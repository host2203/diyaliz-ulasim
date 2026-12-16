# Alan 3: Eğitim

---

## 3.1 ✱ Sensörlü Heimlich (karına bası) eğitim mankeni  🟡

### Ne yapıyor?
İlk yardım eğitiminde kullanılan basit bir gövde mankenine sensörler ekliyor. Kursiyer karına bası (Heimlich) uyguladığında manken şunları anında söylüyor:
- **El doğru yerde mi?** (göbeğin üstü, göğüs kemiğinin altı)
- **Yön doğru mu?** (içe ve yukarı)
- **Hız ve kuvvet yeterli mi?**
- **"Tıkanıklık" çözüldü mü?**

### Sorun ve kimin sorunu?
- **Sorun:** Boğulma (yabancı cisimle hava yolu tıkanması) acil bir durum. Eğitimde kursiyer basıyı genelde "havaya" ya da sabit bir mankene yapıyor. Eğitmen her kursiyerin el pozisyonunu ve kuvvetini objektif olarak göremiyor.
- **Kimin sorunu:** İlk yardım eğitmenleri, kursiyerler (öğretmenler, anneler-babalar, sürücü adayları), okullar.

### Nasıl?
**Donanım (~120–150 $)**
- Köpük veya PVC gövde manken (hazır alınabilir ya da yapılabilir).
- Karın bölgesinde 4×4 FSR (kuvvete duyarlı direnç) matrisi: elin yeri ve basının dağılımı.
- Gövde içinde hava kesesi + basınç sensörü (MPX5010): basının oluşturduğu iç basınç.
- Kesenin ucunda bir köpük top. Basınç eşiği aşılınca dışarı fırlar ("tıkanıklık çözüldü").
- IMU (MPU6050): basının yönü, yani içe-yukarı açısı.
- Arduino Nano 33 BLE, LED + ses ve tablet uygulaması.

**Algoritma**
1. FSR matrisinin ağırlık merkezi el pozisyonunu verir. Kalibrasyonla anatomik bölgelere eşlenir.
2. Basınç eğrisinden tepe basınç, yükselme hızı ve süre çıkar.
3. IMU'dan basının açısı hesaplanır.
4. Doğru bası şöyle tanımlanır: pozisyon doğru **ve** açı aralıkta **ve** tepe basınç eşiği aşıldı.
5. **Eşikler nereden?** Klinik bir standart sayı olarak **bilmiyorum**. Patentlerde derinlik ve hız eşikleri var ama klinik standart değil. Bu yüzden eşikleri **sertifikalı ilk yardım eğitmenlerinin** "doğru" kabul ettiği basılardan öğreniyoruz. Eğitmenler 20–30 doğru ve hatalı bası yapar, eşikler ROC ile seçilir.
6. Ek modlar: obez ya da hamile kişi için göğüse bası pozisyonu, çocuk, kendi kendine sandalyeye bası.

**Veri**
- Eğitmen basıları (etiketli).
- Kursiyer basıları.

**Doğrulama: randomize eğitim deneyi**
- İki grup kursiyer: (A) geri bildirimli manken, (B) aynı manken, geri bildirim kapalı.
- Ölçüm: kör bir eğitmenin kontrol listesi puanı + sensörün doğru bası oranı.
- Eğitimden hemen sonra ve 4 hafta sonra (beceri kalıcılığı).
- Analiz: gruplar arası fark (Mann-Whitney), etki büyüklüğü.

### Farkımız
- Karına bası ölçen patentler var: ivmeölçerle derinlik ölçümü, şişirilebilir kese göstergesi.
- **Bulamadığım:** El pozisyonu + yön + basıncı birlikte ölçen, doğrulanmış, ucuz bir eğitim mankeni ve bunun öğrenmeye etkisini gösteren bir deney.
- Kalp masajı (KPR) mankenleri ise çok yapılmış. Jüriye **"bu KPR değil"** diye açıkça ayır.

### Hipotez
- H1: Geri bildirimli grup, 4 hafta sonra doğru bası oranında anlamlı olarak daha yüksek olur.
- H2: Sensörün "doğru" kararı ile eğitmen kararı arasındaki uyum κ ≥ 0,7 olur.

### Bütçe
**~150 $** manken ve sensörler. Katılımcılara ödül olarak ilk yardım sertifikası (kurum iş birliğiyle) verilebilir.

### Riskler ve etik
- İnsan katılımcı (eğitim araştırması) olduğu için **etik kurul** gerekir. Genelde sosyal ve beşeri bilimler etik kurulu yeterlidir.
- Gerçek insana bası yaptırılmaz, sadece mankene.
- Kılavuzlar (ERC, AHA) önce sırta vuruş, sonra karına bası diyor. Manken bu sırayı da öğretebilir.
- Uygulama sağlık önerisi değil, eğitim aracı.

### İlk 2 hafta
Tek bir hava kesesi + basınç sensörü + IMU ile 10 basının basınç ve açı eğrisini çiz. Doğru ve hatalı basıların görsel olarak ayrıştığını göster.

### Olası jüri sorusu
**"Eşikleriniz bilimsel mi, siz mi uydurdunuz?"**
"Klinik bir sayı yok, bunu açıkça söylüyoruz. Eşikleri sertifikalı eğitmenlerin doğru kabul ettiği basılardan ROC ile öğreniyoruz. Uyumu kappa ile raporluyoruz. Yani hedefimiz 'doğru basının fizyolojik tanımı' değil, 'eğitmenin doğru dediği basıyı objektifleştirmek'."

---

## 3.2 ✱ Türkçe sesli okuma akıcılığını internetsiz ölçen cihaz  🟢? (sığ tarama)

### Ne yapıyor?
İlkokul öğrencisi sınıf düzeyine uygun bir metni cihaza sesli okuyor. Cihaz, internete bağlanmadan şunları hesaplıyor:
- **Dakikada doğru okunan sözcük (DDS)**
- **Hata türleri:** atlama, ekleme, yanlış okuma, tekrar
- **Duraklamalar:** prozodinin basit göstergesi

Öğretmen her öğrenci için 1 dakikalık okuma testini elle dinleyip saymak yerine bu raporu görüyor.

### Sorun ve kimin sorunu?
- **Sorun:** Okuma akıcılığı ilkokulda temel bir ölçüm. Elle ölçmek zaman alıyor (30 kişilik sınıf, öğrenci başına birkaç dakika) ve değerlendiriciden değerlendiriciye değişiyor.
- **Kimin sorunu:** Sınıf öğretmenleri, okuma güçlüğü olan çocuklar ve aileleri, rehberlik servisleri.

### Nasıl?
**Donanım (~150 $)**
- Raspberry Pi 5 (8 GB), USB yaka mikrofonu veya iyi bir USB mikrofon, küçük dokunmatik ekran.
- Tamamen internetsiz çalışır. Bu, KVKK için önemli bir artı.

**Algoritma: "metin biliniyor" avantajı**
1. Çocuğun hangi metni okuyacağı biliniyor. Bu yüzden serbest konuşma tanıma yerine **metne kısıtlı tanıma ve hizalama** yapılır. Bu, çocuk sesinde serbest tanımadan çok daha sağlamdır.
2. Model: Whisper (small/base, Türkçe) veya Vosk Türkçe, Pi üzerinde.
3. Tanınan sözcük dizisi hedef metinle Levenshtein / Needleman-Wunsch benzeri sözcük düzeyinde hizalanır. Eşleşme, atlama, ekleme ve değiştirme olayları çıkar.
4. Türkçe eklemeli bir dil. "evlerimizden" yerine "evlerimiz" okunması yarı hata mı? Hata tanımını sınıf öğretmenleriyle birlikte yazıyoruz. Bu tanım raporda açıkça veriliyor.
5. Zaman damgalarından DDS ve 300 ms'den uzun duraklamalar hesaplanır.
6. Çocuk sesi için iyileştirme: toplanan verinin bir kısmıyla ince ayar (fine-tune) yapılıp başarı farkı ölçülür.

**Veri**
- 1–4. sınıflardan 40–80 çocuğun 1 dakikalık okumaları. Veli onayı ve okul izni gerekir.
- Her kaydı iki uzman (sınıf öğretmeni veya okuma uzmanı) bağımsız olarak puanlar.

**Doğrulama**
- Cihazın DDS değeri ile uzmanların DDS değeri arasında ICC (sınıf içi korelasyon) ve Bland-Altman analizi.
- Sözcük düzeyinde hata tespitinde F1 skoru.
- İki uzmanın kendi aralarındaki uyum. Cihazın uzmanlar kadar tutarlı olup olmadığı buna göre değerlendirilir.

### Farkımız
- İngilizce, Hollandaca ve Gana İngilizcesi için ASR ile okuma akıcılığı ölçen çalışmalar var.
- Türkçe için elle ölçülen bir tarama aracı var (Medipol, 2025–26, ASR yok).
- **Türkçe çocuk okumasında ASR ile ölçüm yapan bir çalışma bulamadım.** OMÜ deposunda dili belirsiz bir kayıt var, onu mutlaka kontrol et.
- İnternetsiz ve düşük maliyetli olması da ayrıca bir fark.

### Hipotez
- H1: Cihaz ile uzman DDS değerleri arasında ICC ≥ 0,90 çıkar.
- H2: Metne kısıtlı hizalama, serbest tanımadan anlamlı derecede daha yüksek hata tespiti F1 skoru verir.

### Bütçe
**~150 $** (Pi 5, mikrofon, ekran). Ayrıca uzman puanlamasına zaman gerekir.

### Riskler ve etik
- **Çocuk ses verisi.** KVKK'da ses kaydı, kişiyi tanımlamak için kullanılırsa biyometrik veri sayılabilir. Burada kimlik tespiti yapılmıyor, ama yine de veli açık rızası, okul izni, MEB araştırma izni ve **etik kurul** gerekir. Bu süreç uzun sürer, en erken bunu başlat.
- Veri cihazda kalır, isimler kodlanır.
- Çocuk sesinde ASR başarısı düşük olabilir. Kısıtlı hizalama bu riski azaltır.
- Cihaz tanı koymaz, "tarama ve takip" aracıdır. Disleksi tanısı iddiası yapma.

### İlk 2 hafta
Kendi sesinle ve bir yetişkin gönüllüyle (çocuk verisi henüz yok) bilinen bir metni bilerek hatalı oku. Whisper + hizalamanın atlama ve değiştirmeleri bulup bulmadığını göster.

### Olası jüri sorusu
**"Whisper çocuk sesinde kötü, nasıl güveneceğiz?"**
"Haklısınız, serbest tanımada çocuk sesi zor. Biz serbest tanıma yapmıyoruz. Metin önceden bilindiği için tanıyıcıyı o metne kısıtlıyoruz ve hizalıyoruz. Bunun etkisini iki yöntemi karşılaştırarak ölçüyoruz. Son ölçüt ise uzman puanıyla ICC."

---

## 3.3 Görme engelli öğrenciye grafiği dokunarak ve sesle okutan kızak  🟡

### Ne yapıyor?
Öğrenci bir kızağı x ekseni boyunca kaydırıyor. Fonksiyonun o noktadaki y değeri iki şekilde veriliyor:
- **Ses:** perde yüksekliği.
- **Parmak altında dokunsal yükseklik:** küçük bir servoyla yükselip alçalan pim.

Kök, tepe noktası, asimptot ve süreksizlik gibi önemli noktalar ayrı ses ve titreşim işaretleriyle bildiriliyor.

### Sorun ve kimin sorunu?
- **Sorun:** Görme engelli öğrenciler fonksiyon grafiklerine kabartma kâğıtla ulaşıyor. Bu kâğıt pahalı, her fonksiyon için yeniden basılması gerekiyor ve etkileşimli değil.
- **Kimin sorunu:** Görme engelli ortaokul ve lise öğrencileri, matematik öğretmenleri, görme engelliler okulları.

### Nasıl?
**Donanım (~120 $)**
- Lineer kızak: 300 mm lineer potansiyometre veya ray + manyetik enkoder (AS5600).
- Kızağın üstünde dokunsal yükseklik pimi (mikro servo + kam).
- Titreşim motoru, hoparlör veya kulaklık.
- Arduino Nano. Öğretmen arayüzü için BLE ile tablet.

**Algoritma**
1. Öğretmen fonksiyonu uygulamaya yazar (ör. `x^2-4`, `1/(x-1)`). Matematik ayrıştırıcı ve örnekleyici çalışır.
2. Önemli noktalar sayısal olarak bulunur:
   - Kökler: işaret değişimi + ikiye bölme.
   - Ekstremumlar: türevin işaret değişimi.
   - Asimptotlar ve süreksizlikler: |y| sıçraması.
3. Eşlemeler:
   - y → perde (logaritmik, 200–1000 Hz).
   - y → pim yüksekliği.
   - Sıfırın üstü ve altı → farklı tını.
4. Olay işaretleri:
   - Kök: kısa "tık".
   - Tepe: çift titreşim.
   - Asimptot: hızla yükselen perde + sürekli titreşim.
5. Ölçek ve yakınlaştırma düğmeleri.

**Doğrulama: kullanıcı çalışması**
- Görme engelli öğrenciler, kabartma grafik ve kızak ile aynı görevleri yapar. Görevler: fonksiyon türünü tanıma, kök sayısını bulma, artan ve azalan aralıkları söyleme.
- Ölçütler: doğruluk, süre, SUS.
- Sıra etkisini önlemek için çapraz desen (yarısı önce kızak, yarısı önce kâğıt).

### Farkımız
- AudioFunctions (İtalya) grafiği sesle okutuyor, ama sadece yazılım olarak.
- Kabartma grafik baskı geleneksel yöntem.
- **Bulamadığım:** Fiziksel kızak + parmak altında yükseklik + sesin birlikte kullanıldığı cihaz. Fark donanımdan geliyor.

### Hipotez
- H1: Kızakla kök sayısı bulma doğruluğu kabartma kâğıda eşit veya daha yüksek olur.
- H2: Yeni bir fonksiyonu hazırlama süresi kâğıda göre çok daha kısa olur (baskı gerekmiyor).

### Bütçe
**~120 $**.

### Riskler ve etik
- Kırılgan grup (görme engelli çocuklar) olduğu için **etik kurul + MEB izni + veli onayı** gerekir.
- Katılımcı sayısı az olabilir (bir okulda 10–20 öğrenci). Bu yüzden istatistiği tekrarlı ölçümlü desenle güçlendir.
- Görme engelli bir öğretmenle tasarımı birlikte yapmak hem kaliteyi hem jüri puanını artırır.

### İlk 2 hafta
Potansiyometre + hoparlör ile `x^2-4` fonksiyonunu sese çevir. Gözü kapalı bir arkadaşının kök sayısını bulabildiğini göster.

### Olası jüri sorusu
**"Telefon uygulaması bedava, neden donanım?"**
"Uygulamada parmak ekranda kayıyor ama referans yok. Kızakta x konumu fiziksel olarak hissediliyor. Pim de y değerini dokunarak veriyor. Bunun etkisini aynı görevlerde süre ve doğrulukla ölçüyoruz. Uygulamayı da karşılaştırma koşulu olarak ekleyebiliriz."
