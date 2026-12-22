Diyaliz Ulaşım
Atatürk Üniversitesi Bilgisayar Mühendisliği, 2026-2027 Güz
Mobil Programlama dersi dönem projesi raporu · 24 Aralık 2026

Kaynak kodumuz: github.com/host2203/diyaliz-ulasim
Sırasıyla Grup Üyelerimiz
Üye	Öğrenci no
Yaşar Yıldız	230707078
Barış Sayan	230707052
Baran Burak Kaya	230707050
Emir Salih Yazıcı	230707026
Proje konusu, amacı ve çözdüğü problem
Diyaliz Ulaşım uygulamamız diyaliz hastalarının merkeze gidiş ve dönüşünü planlayan ve takip eden bir Android uygulamasıdır. Hasta talep açar, koordinatör araç ve görevli atar, görevli yolculuğu adım adım işaretler. Herkes aynı kaydı görür.
Türk Nefroloji Derneği’nin 2024 kayıtlarına göre Türkiye’de böbrek yetmezliği tedavisi gören 92.461 kişinin %70,4’ü, yani yaklaşık 65 bini hemodiyalize giriyor. Seanslar haftada birkaç kez tekrarlandığı için aynı ulaşım planı da sürekli yeniden kuruluyor. Bu plan telefonla yürütüldüğünde hasta aracın nerede olduğunu, koordinatör de hastanın hazır olup olmadığını arayarak öğrenir. Bir gecikme olduğunda haberin hastaya, görevliye ve koordinatöre ayrı ayrı ulaşması gerekir.
Amacımız yeni bir taşıma hizmeti kurmak değil, var olan ulaşım planını dört tarafın da görebildiği tek bir kayda dönüştürmek.
Hedef kullanıcı
Uygulamayı dört rol kullanır. Her rol giriş yaptığında kendi paneline yönlendirilir.
Rol	Uygulamada yaptığı iş
Hasta	Ulaşım talebi açar, düzenler, iptal eder; hazır olduğunu veya gecikeceğini bildirir
Hasta yakını	Hastadan aldığı davet koduyla bağlanır, aynı işlemleri hasta adına yapar
Koordinatör	Araç ve görevli atar, gecikmeyi ve dönüş planını onaylar, kayıtları ve rolleri yönetir
Görevli	Kendisine atanan yolculukları görür, durumu ilerletir, gecikme bildirir
Telefon kullanmakta zorlanan bir hastanın işlemlerini, bağlı yakını kendi telefonundan yürütebilir.
Temel özellikler ve mobil cihaz özellikleri
Uygulamada giriş, talep formu ve dört rol paneli var. Bir yolculuk şu durumlardan geçer: talep oluşturuldu, planlandı, hastaya gidiliyor, hasta alındı, merkeze ulaştı, eve bırakıldı. Her geçişin saati ve yapan kişi durum geçmişine yazılır.
Talep formunda tarih, saat, adres ve hastane seçilir. Hastane listesinde OpenStreetMap’ten aldığımız 1.864 kayıt var; adres seçiliyse en yakın hastane üstte çıkar. Tekerlekli sandalye ve refakatçi ihtiyacı da formda belirtilir, koordinatör araç atarken bunlara göre uyarı alır.
 
Şekil 1. Haritadan adres seçimi, hasta yakını, koordinatör ve görevli panelleri (demo verisiyle).
Telefonun şu özelliklerini kullanıyoruz:
•	Konum: “Konumumu bul” düğmesi hastanın yerini haritada işaretler. Bulunan nokta adrese çevrilir, il ve ilçe kendiliğinden dolar.
•	Bildirim: Atama, gecikme, iptal ve durum değişikliklerinde ilgili kişiye cihaz bildirimi gösterilir.
•	Arama ve harita uygulaması: Görevli hastayı tek dokunuşla arar, yol tarifini ve günün rotasını Google Haritalar’da açar.
Kullanılan teknolojiler
Teknoloji	Projedeki yeri
Kotlin, Jetpack Compose, Material 3	Uygulama kodu ve arayüz (en düşük Android 7.0)
ViewModel, StateFlow	Ekran durumunun tutulması ve arayüzün güncellenmesi
Firebase Authentication	E-posta, Google ve SMS ile giriş
Cloud Firestore	Bulut veritabanı, canlı güncelleme, erişim kuralları
osmdroid, Nominatim	Harita ve koordinattan adres bulma
OSRM	İki nokta arasındaki sürüş süresi
JUnit, Firebase Emulator	Birim testleri ve erişim kuralı testleri
Harita ve rota için OpenStreetMap tabanlı servisleri seçtik çünkü Google Maps Platform faturalandırma hesabı istiyor. Kendi sunucumuz yok; uygulama Firebase’e doğrudan bağlanıyor. Bu yüzden yetki kontrolünü telefona bırakmadık, Firestore kurallarında yaptık.
Veri saklama yapısı
Veriler Cloud Firestore’da durur; uygulama kapansa da silinmez ve bir telefondaki değişiklik diğerlerinde kendiliğinden görünür.
Koleksiyon	İçerik
users	Ad, telefon, rol, bağlı hasta veya personel kaydı
transportRequests	Talep, atama, durum, tahmini varış ve dönüş planı
transportRequests/…/history	Talebin durum geçmişi
slotAvailability	Merkez, tarih ve seansa göre dolu yer sayısı
delayReports, driverDelayReports	Hasta ve görevlinin gecikme gerekçeleri
vehicles, personnel, centers	Araçlar, görevliler, merkez kapasiteleri
relativeInvites, relativeLinks	Yakın davet kodları ve bağlantıları
notifications	Rol bazlı bildirimler
Ekleme, listeleme, güncelleme ve silme işlemlerinin dördü de uygulama içinden yapılır. Örneğin hasta talep ekler ve düzenler, koordinatör talepleri listeler ve silebilir. Araç, personel ve kullanıcı kayıtları koordinatör panelinden yönetilir.
Erişim kuralları firestore.rules dosyasındadır. Hasta yalnızca kendi taleplerini, görevli yalnızca kendisine atananları okuyabilir. Kayıt olan kişi hasta veya hasta yakını olur ve rolünü kendisi değiştiremez; görevli ve koordinatör rolünü koordinatör verir.
Özgün ve yaratıcı özellikler
Gecikme, planı da değiştiriyor
Hasta “Gecikeceğim” dediğinde süreyi ve nedenini yazar. Araç yola çıkmadıysa koordinatör onaylar, seans ve alınma saati gecikme kadar ileri alınır. Araç yoldaysa iş “Planlandı” adımına geri döner. Görevli gecikirse seans saati, dönüş yolundaysa dönüş saati kayar ve hastaya yeni varış saati bildirilir.
Hastanın yazdığı neden özel olabilir. Firestore bir belgenin tek bir alanını gizleyemediği için nedeni ayrı bir koleksiyonda tutuyoruz. Koordinatör nedeni okur, görevli yalnızca süreyi, yeni saati ve hastanın ona yazdığı mesajı görür.
Dolu seansa kayıt yapılmıyor, yerine seçenek sunuluyor
Koordinatör merkezlere seans başına kapasite tanımlar. Seans doluysa talep kaydedilmez ve en fazla üç uygun seans önerilir. Hastalar birbirinin talebini göremediği için doluluğu talepleri sayarak bulamıyoruz; bunun yerine kişisel bilgi içermeyen bir sayaç tutuyoruz. Kurallar, sayacın yalnızca gerçek bir talep değişikliğiyle birlikte değişmesine izin veriyor.
Dönüş kendiliğinden planlanıyor
Hasta merkeze ulaştığında dönüş saati hesaplanır: varış saati + seans süresi + 15 dakika. Koordinatör araç ve görevliyi seçip onaylamadan görevli dönüşü başlatamaz.
Yakın, hastanın izniyle bağlanıyor
Hasta 12 karakterlik, tek kullanımlık bir davet kodu üretir. Yakın bu kodla yalnızca o hastaya bağlanır ve talepleri onun adına yönetir.
Test ve bilinen sınırlar
34 birim testi ve 138 Firestore kural testi geçiyor. Kural testleri, örneğin bir hastanın başkasının talebini okuyamadığını veya görevlinin durum atlayamadığını denetler. Dört rolün akışlarını demo hesaplarla ayrıca elle denedik.
Telefonda denerken gecikme onayı bazı taleplerde “document version changed between two reads” hatası verdi. Yeni saat aynı seans dilimine düştüğünde kod aynı sayaç belgesini iki kez okuyordu. Sayaçları yalnızca dilim değiştiğinde okuyacak biçimde düzelttik.
Uygulamanın şu anki sınırları:
•	Araç haritada canlı izlenmez. Varış süresi durum değiştiğinde hesaplanır ve trafik bilgisini içermez.
•	Uygulama tamamen kapalıyken bildirim gelmez; bunun için sunucu tarafı gerekir.
•	Kapasite üst sınırını uygulama denetler, Firestore kuralları yalnızca sayacın tutarlılığını korur.
•	Gerçek hasta verisi kullanmadık. Gerçek kullanımdan önce KVKK kapsamında izin ve ek güvenlik çalışması gerekir.
Yapay zeka kullanım açıklaması
Projede Anthropic’in Claude modelini, kod yazabilen Claude Code aracıyla kullandık. Katkısını yok sayamayız, bize yardımcı oldu.
Hangi amaçla kullandık: Kod yazma, hata ayıklama, Firestore kurallarını ve testleri hazırlama, uygulamayı telefonda ve emülatörde deneme.
Doğrudan kullandığımız çıktılar:
•	27 Kasım’daki güvenlik düzeltmeleri: doluluk sayacı kuralları ve 12 karakterli davet kodu
•	17-21 Aralık’ta eklenen özelliklerin kodu: koordinatör paneli tasarımı ve filtreleri, istatistikler, günlük rota, rol yönetimi, hastane seçici, harita düzeltmeleri, saat kaydırma, silme işlemleri
•	Bu özelliklerin testleri, uygulama logosu, sunum senaryosu ve bu raporun taslağı
Bizim yaptıklarımız: Konuyu ve rolleri biz belirledik, hangi özelliklerin ekleneceğine biz karar verdik. Uygulamayı telefonda kullanıp eksikleri çıkardık ve neyin değişeceğine karar verdik. Yol tarifinin yalnızca konumu göstermesi, haritanın yazıların üstüne taşması ve görevli gecikince seans saatinin değişmemesi bu denemelerde bulduğumuz sorunlardır. Firebase projesini de biz kurduk ve yönetiyoruz.
