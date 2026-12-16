# Alan 5: Gıda ve Tarım

---

## 5.1 Fındık kurutmada aflatoksin riski izleme + UV ön tarama  🟡

### Ne yapıyor?
İki parçadan oluşuyor:
- **(a) Harman yeri istasyonu:** Fındığın serildiği kurutma alanında nem, sıcaklık ve yağışı izliyor. Bir kurutma modeliyle "bu parti küf riski taşıyor, örtün veya kurutmayı uzatın" uyarısı veriyor.
- **(b) UV ön tarama kutusu:** Kırılmış iç fındık örneğini 365 nm UV ışık altında kamerayla tarıyor. Parlak yeşilimsi-sarı floresans (BGYF) gösteren taneleri sayıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Karadeniz'de fındık genelde açık havada, yağışlı bir iklimde kurutuluyor. Nemli kalan fındıkta Aspergillus küfleri aflatoksin üretebilir. Aflatoksin kanserojendir. AB, limitleri aşan partileri iade ediyor.
- **Kimin sorunu:** Fındık üreticisi (Türkiye dünyanın en büyük üreticisi), ihracatçılar, tüketiciler.
- **AB limitleri:** Hatırladığım kadarıyla doğrudan tüketilecek fındık için B1 5 µg/kg, toplam 10 µg/kg; ayıklamaya tabi tutulacak fındık için daha yüksek. **AB Tüzüğü 2023/915'ten kontrol et.**

### Nasıl?
**Donanım**
- **İstasyon (~60 $):** ESP32 + SHT31 + yağmur sensörü + yığın içine gömülü DS18B20 prob. Veri LoRa veya GSM ile gönderilir.
- **UV kutusu (~120 $):** Raspberry Pi + kamera + 365 nm UV LED'ler. Kameranın önünde UV kesici filtre olmalı ki sadece floresans görünsün. Kutu dış ışığa kapalı.

**Algoritma**
1. **Kurutma modeli:** Sıcaklık, bağıl nem ve rüzgârdan ince tabaka kurutma denklemiyle (literatürden Page veya Henderson modeli) fındık neminin zamanla nasıl düştüğü tahmin edilir. Model, tartımla ölçülen nemle kalibre edilir.
2. **Risk:** Tahmini nemin güvenli eşiğin üstünde kaldığı saat sayısı × sıcaklık. Eşik literatürden alınır.
3. **UV tarama:** HSV renk uzayında eşikleme ile parlayan bölgeler bulunur. Tane segmentasyonundan sonra floresanlı tane oranı hesaplanır.

**Önemli sınır:** BGYF, aflatoksinin kendisi değil. Küfün ürettiği kojik asitle ilgili bir işaret. Aflatoksinle **ilişkili ama birebir değil.** Hem yanlış pozitif hem yanlış negatif olur. Bu yüzden cihazın adı "ön tarama".

**Doğrulama**
- Altın standart: HPLC veya ELISA ile aflatoksin ölçümü. Pahalı olduğu için Fındık Araştırma Enstitüsü (Giresun), Gıda Kontrol Laboratuvarı veya bir üniversiteyle iş birliği gerekir.
- 30–60 örnek: floresan oranı yüksek ve düşük olanlar.
- Ölçütler:
  - UV taramanın limit aşımını yakalama duyarlılığı ve özgüllüğü.
  - İstasyon risk skoru ile aflatoksin düzeyi arasında korelasyon.

### Farkımız
- Türkiye'de incir için sanayi tipi UV ayıklama makinesi var (%98 başarı). Mısır için ucuz bir UV cihazı da var.
- **Bulamadığım:** **Fındığın** kurutma aşamasında, çiftçi ölçeğinde risk izleme ve buna eşlik eden ucuz UV ön tarama.

### Hipotez
- H1: Kurutma sırasında yüksek risk saati alan partilerde aflatoksin düzeyi anlamlı olarak daha yüksek çıkar.
- H2: UV ön tarama, limit aşan örnekleri ≥%80 duyarlılıkla işaretler.

### Bütçe
- Cihazlar ~300 $.
- **Laboratuvar analizi asıl maliyet:** örnek başına ücret laboratuvara göre değişir. Kurum iş birliğiyle ücretsiz veya indirimli yaptırmaya çalış.

### Riskler ve etik
- Aflatoksin kanserojen. Örnekleri eldivenle tut, kontamine örnekleri imha etme kurallarına uy.
- Sezon kısa (Ağustos–Eylül hasadı). Takvimi buna göre kur.
- İnsan verisi yok.

### İlk 2 hafta
Marketten iç fındık al. UV kutusunda floresan gösteren tane olup olmadığına bak. Kamera ve filtre düzeneğinin floresansı arka plandan ayırabildiğini göster.

### Olası jüri sorusu
**"BGYF aflatoksin değil, yanlış alarm vermez mi?"**
"Verir, bunu sınır olarak yazıyoruz. Sistemi tanı değil ön tarama olarak konumlandırıyoruz. Duyarlılık ve özgüllüğü HPLC'ye karşı ölçüyoruz. Esas katkımız, kurutma sırasında riski önceden göstermek. Böylece sorunun oluşmadan önlenmesine çalışıyoruz."

---

## 5.2 Yaş çay yaprağı kalitesi ve "fire" (yüzey suyu) ölçümü  🟡

### Ne yapıyor?
Çay alım noktasında üreticinin getirdiği yaş çaydan bir avuç örnek ışık kutusuna konuyor. Cihaz şunları yapıyor:
- **Filiz oranını** (iki yaprak bir tomurcuk), kaba yaprak ve sap oranını görüntü işlemeyle ölçüyor.
- **Ezilme ve solma oranını** çıkarıyor.
- **Ek özgün kısım:** Yağmurlu havada toplanan çayın üzerindeki **yüzey suyunu** tahmin ediyor. Bu su, tartımda haksız ağırlık ya da "fire" kesintisi tartışmasına yol açıyor.

### Sorun ve kimin sorunu?
- **Sorun:** Alım noktasında kalite ve fire kesintisi göz kararıyla yapılıyor. Üretici ile alıcı arasında anlaşmazlık çıkıyor.
- **Kimin sorunu:** Doğu Karadeniz'deki çay üreticileri, ÇAYKUR ve özel alıcılar.

### Nasıl?
**Donanım (~200 $)**
- Raspberry Pi 5 + HQ kamera + homojen LED ışık kutusu + renk kalibrasyon kartı.
- Yüzey suyu için iki seçenek:
  - (a) Örnek önce tartılır, 2 dakika fanla kurutulup tekrar tartılır. Fark yüzey suyudur. Basit ve fiziksel.
  - (b) Görüntüde yaprak üzerindeki parlak yansımaların (speküler) oranı. Bu bir dolaylı tahmindir ve (a) ile kalibre edilir.
- Yük hücresi + HX711.

**Algoritma**
1. YOLOv8n-seg veya benzeri bir küçük segmentasyon modeliyle sürgün tipleri ayrılır: filiz, kaba yaprak, sap, yabancı madde.
2. Alan oranlarından filiz oranı hesaplanır.
3. HSV + doku özelliklerinden ezik ve solgun yaprak oranı çıkar.
4. Kalite puanı = bu oranların ağırlıklı toplamı. Ağırlıklar uzman puanına regresyonla uydurulur.
5. Yüzey suyu tahmini.

**Veri**
- Rize veya Trabzon'da bir alım noktasından 300–500 örnek.
- Her örnek 2–3 eksper tarafından puanlanır.

**Doğrulama**
- Eksperlerin kendi aralarındaki uyum (ICC veya kappa) ile cihaz-eksper uyumu karşılaştırılır. Asıl soru: cihaz bir eksper kadar tutarlı mı?
- Segmentasyonda mAP.
- Yüzey suyunda yöntem (b)'nin (a)'ya göre hatası.

### Farkımız
- Çin'de YOLO ile yaş çay yaprağı sınıflandırma makaleleri çok fazla. Sadece sınıflandırma yaparsan özgünlük **zayıf** kalır.
- Fark şunlardan gelmeli:
  - Türkiye alım noktası bağlamı ve eksper tutarlılığıyla karşılaştırma.
  - **Yüzey suyu ve fire ölçümü.** Bunu literatürde bulamadım, ama ayrıca taramadım.

### Hipotez
- H1: Cihaz-eksper uyumu, eksperlerin kendi aralarındaki uyumdan düşük değildir.
- H2: Görüntüden yüzey suyu tahmini, tartım yöntemine göre kabul edilebilir hatayla çalışır.

### Bütçe
**~250 $**.

### Riskler ve etik
- Alım noktasına erişim gerekiyor. Rize'de tanıdık veya ÇAYKUR ile iş birliği olmadan zor.
- Eksperlerin puanlamaya katılması bir insan katılımı sayılabilir. Anket veya kişisel veri yoksa genelde etik kurul gerekmez, danışmanına sor.
- Sezonlar mayıs, temmuz ve eylül civarı. Takvim buna bağlı.

### İlk 2 hafta
Herhangi bir yaprak örneğiyle (çay bulamazsan başka yaprakla) ışık kutusu + kamera kurulumunu yap. Yaprakları ıslatıp tart, fanla kurut, tekrar tart. Yüzey suyu ölçüm yöntemini dene.

### Olası jüri sorusu
**"Çinliler bunu zaten yapmış, sizinki ne katıyor?"**
"Sınıflandırma kısmını kabul ediyoruz, orada bir iddiamız yok. Katkımız iki şey. Birincisi, cihazın Türk eksperler kadar tutarlı olup olmadığını ölçüyoruz. İkincisi, yağmurlu toplanan çaydaki yüzey suyunu nesnel ölçüyoruz. Fire tartışmasının ana kaynağı bu ve literatürde bulamadık."

---

## 5.3 Küçükbaş geviş sesi tasması (TinyML)  🟢

> **Tam hali:** `../02-kucukbas-gevis-tasmasi.md` (kod, LoRa paket yapısı, senaryolar K1–K12, 13 jüri sorusu). Burada sadece özet var.

### Ne yapıyor?
Koyun veya keçinin boynuna takılan ucuz bir tasma, geviş getirme sesini dinliyor. Mikrodenetleyici üzerinde çalışan küçük bir modelle (TinyML) günlük geviş süresini hesaplıyor. Sadece özet sonucu LoRa ile gönderiyor. Geviş süresi hayvanın kendi normaline ve sürünün ortancasına göre belirgin düşerse "bu hayvana bak" uyarısı veriyor.

### Sorun ve kimin sorunu?
- Geviş süresindeki düşüş, hastalığın (ör. işkembe sorunları, ateşli hastalık) erken işaretidir.
- Büyükbaş için ticari tasmalar var. Koyun ve keçi için **ucuz bir ürün yok**. Bir sistematik derleme de "koyun için tasarlanmış ticari sensör yok" diyor.
- **Kimin sorunu:** Küçükbaş yetiştiricileri. TÜİK'e göre 31.12.2025'te 46,7 milyon koyun ve 11,2 milyon keçi var. Veteriner hekimler.

### Nasıl? (özet)
- **Donanım:** Arduino Nano 33 BLE Sense Rev2 (dahili PDM mikrofon + IMU), boğaz bölgesine piezo kontak mikrofon, LoRa (EU868, %1 görev döngüsü kısıtı), pil.
- **Algoritma:**
  - Ses zarfı + otokorelasyon ile çiğneme ritmi bulunur. Gordon çalışmasında saman yiyen koyunda dakikada 83–99 çiğneme.
  - IMU ile baş pozisyonu çıkarılır (otlama mı, geviş mi).
  - Küçük bir sınıflandırıcı çalışır: geviş / otlama / dinlenme.
  - Günlük özet 8 baytlık bir paket olarak gönderilir.
- **Uyarı:** 7 günlük kayan ortalamaya göre z < −2 **ve** %25'ten fazla düşüş. Sürü ortancasıyla normalleştirme yapılır, çünkü yem değişimi tüm sürüyü etkiler.
- **Doğrulama:** Videoyla elle etiketleme. Cohen's kappa ve geviş süresi için Bland-Altman analizi.

### Bütçe ve riskler
- **~650–900 $** (10–15 tasma).
- **Hayvan deneyleri yerel etik kurulu (HADYEK)** onayı gerekir. Gözlemsel bir çalışma olsa bile sor.
- Riskler: tasmanın kayması, rüzgâr gürültüsü, hayvanın tasmayı kemirmesi.

### Olası jüri sorusu
**"İnekte çalışan sistemi koyuna takmak neden özgün?"**
"Koyunun çiğneme sesi daha zayıf, boynu küçük ve yün var. Ekonomisi de farklı: hayvan başına maliyet çok düşük olmalı. Biz sinyal işlemeyi mikrodenetleyicide yapıp sadece özeti göndererek maliyeti ve pil tüketimini düşürüyoruz. Sürü ortancasıyla normalleştirme de küçükbaşa özgü bir çözüm."
