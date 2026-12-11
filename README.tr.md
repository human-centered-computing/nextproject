[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextProject — Kurumsal Dönüşüm ve Proje Yönetimi

![Bir ekip, erişilebilir bir kamusal alan maketinin yanında proje aşamalarını birlikte planlıyor.](assets/module-cover.jpg)

[İş akışı ve algoritma](docs/WORKFLOW.tr.md)

> Bu özel depo Framework tanımından başlatılmıştır. Geliştirme, sürüm ve işletim hazırlığı ayrı inceleme gerektirir. Asıl Framework malzemesi ve geçmişi korunur.
>
> [Kaynak tanım](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.tr.md) · [Planlama ve analiz](https://github.com/human-centered-computing/nextroadmap/tree/main/NextProject)

> **Yerelleştirme standardı:** İngilizce esas, varsayılan ve yedek dildir; Almanca, Türkçe ve Arapça zorunlu seçilebilir çevirilerdir. Mevcut ek diller korunabilir. Bkz. [HCC politikası](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Amaç:** NextProject, paydaş geri bildirimlerinden ve doğrulanan yapısal ihtiyaçlardan **kalıcı kurumsal dönüşüm projeleri** oluşturmak, yürütmek ve etkilerini ölçmek üzere planlanan NextLife uygulama modülüdür. Geri bildirim toplama veya günlük görev listesi değil, **proje yaşam döngüsü** burada yönetilir.

## Depo ve modül bağımlılıkları

- **Bağımsız ürün deposu:** [NextProject](https://github.com/human-centered-computing/nextproject)
- [Framework depo kataloğu](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.tr.md)

**İlgili modüller ve depolar (tasarım bağlantılarıdır; çalışan entegrasyon kanıtı değildir):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.tr.md)
- [NextTask](https://github.com/human-centered-computing/nexttask) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.tr.md)
- [NextApproval](https://github.com/human-centered-computing/nextapproval) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.tr.md)
- [NextResult](https://github.com/human-centered-computing/nextresult) · [Framework tanımı](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.tr.md)

## Her geri bildirimin üç etkisi

**Her geri bildirim üç ayrı etki bakımından incelenecek ve her birinin değerlendirme sonucu kaydedilecektir.**

| Etki | Yapılacak işlem | İlgili yapı | İlke |
| --- | --- | --- | --- |
| **1. Yanıt / bilgilendirme** | Geri bildirimi almak, anlamlı cevap vermek, süreci ve sonucu bildirmek. | Geri bildirim alan birim | Her geri bildirimde zorunlu bilgilendirme ve takip. |
| **2. Kurum içi görev** | Mevcut yetki ve kaynaklarla çözülebilen sorun için sorumlu ve süre tanımlı görev oluşturmak. | [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.tr.md) | İhtiyaç varsa görev açılır; yoksa gerekçesi kaydedilir. |
| **3. Kurumsal dönüşüm projesi** | Tekrarlanan, yapısal veya süreç/teknoloji/politika değişimi gerektiren sorun için projeyi değerlendirmek, onaylanırsa başlatmak. | **NextProject** | İhtiyaç ve yetkili onayı varsa proje açılır; yoksa gerekçesi kaydedilir. |

**Üç etki, otomatik olarak üç işlem başlatılması anlamına gelmez; her geri bildirim için üç sonuç alanının da değerlendirilmesi anlamına gelir.** Basit bilgi taleplerinden gereksiz görev veya proje üretmeyeceğiz. Aynı geri bildirim hem acil müdahale görevi hem de kalıcı çözüm projesi doğurabilir. Bir proje birden fazla geri bildirimden beslenebilir; kaynak kayıtlar ve kişilere verilen yanıtlar korunur.

### Örnek

Geri bildirim: *“Binamız her yağmurda su altında kalıyor.”*

1. **Yanıt:** Başvurunun alındığını, sorumlu birimi, inceleme durumunu ve sonraki adımları bildir.
2. **Görev:** Yerinde inceleme, logar temizliği veya geçici önlem gibi işleri NextTask'ta görev olarak tanımla, sorumlu ve süre ata.
3. **Proje:** Sorunun altyapıdan kaynaklandığı belirlenirse kalıcı drenaj/kanalizasyon iyileştirmesi için kapsam, bütçe, onay, uygulama planı ve etki göstergeleriyle NextProject projesi hazırla.

## İş akışı ve modül sorumlulukları

```text
Geri bildirim (ileride NextVoice; NextForm veya diğer yetkili kanallar)
   ├── 1. Yanıt / bilgilendirme → ilgili kişiye durum ve sonuç bildirimi
   ├── 2. Görev değerlendirmesi → NextTask → uygulama ve sonuç kaydı
   └── 3. Proje değerlendirmesi → NextProject → onay → uygulama → etki ölçümü
                  ↘ Üç etki de ilk geri bildirim kaydına bağlanır.
```

- **NextVoice (belgelendirilen tasarım):** [NextVoice](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.tr.md) altında bireysel geri bildirimlerin **ve insan merkezli etki ölçümlerinin** tasarım belgeleri oluşturuldu. Çalışan uygulama veya NextProject entegrasyonu henüz yoktur. Toplu bilgi ve karar süreçleri [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.tr.md) kapsamında ele alınır.
- **NextTask:** Kurumun mevcut işleyişi içinde yapılabilecek görevleri, sorumluları, süreleri ve görev sonuçlarını yönetir. NextProject projelerinin alt görevleri de NextTask'a bağlanabilir.
- **NextProject:** Yapısal ihtiyaç, proje adaylığı, önceliklendirme, fizibilite, yetkili onayı, kapsam, kaynak, uygulama, risk ve kalıcı etki değerlendirmesini yönetir.
- **NextApproval ve NextFlow:** Yetkilendirme, karar geçmişi ve yönlendirme için gelecekteki entegrasyonlar.
- **NextLog, NextReport ve NextContribution:** Denetim izi, ölçülebilir sonuç raporu ve gerçek katkıların kanıta dayalı tanınması için öngörülen bağlantılar.
- **NextAgora:** [NextAgora/projects](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.tr.md) akademik tartışmadan çıkan proje taslağı ve önerilerini saklar. **NextProject ise kurumun fiilen değerlendireceği ve yürüteceği projelerin operasyonel alanıdır.** İki alan karşılıklı bağlantılı olabilir ancak aynı kayıtlar kopyalanmaz.

## Her geri bildirimin asgari kayıt alanları

- **Başvuru:** Tekil kimlik, kanal, tarih, ilgili kurum/birim, konu, önem ve erişim/gizlilik tercihleri.
- **Yanıt etkisi:** Bilgilendirme durumu, sorumlu, gerekçeli cevap, bildirim tarihleri, geri dönüş.
- **Görev etkisi:** Değerlendirme durumu, görev açılma/açılmama gerekçesi, görev numaraları, sorumlu, termin ve sonuç kanıtları.
- **Proje etkisi:** Değerlendirme durumu, kök neden, proje açılma/açılmama gerekçesi, proje numaraları, proje sorumlusu, gerekli onaylar, kilometre taşları ve insana etkisi.
- **Hesap verebilirlik:** Karar, değişiklik ve itiraz kayıtları; kişisel verilerin korunması, rol bazlı erişim ve insan denetimi.

Her üç alan başlangıçta **değerlendirme bekliyor** durumundadır. Görev veya proje için “gerekli değil” sonucuna ulaşılabilir, ancak bunun gerekçesi yazılır. Bir görevin tamamlanması, geri bildirimin kesin olarak çözüldüğünü ya da yapısal sorunun giderildiğini tek başına kanıtlamaz.

## NextProject proje yaşam döngüsü

1. **Proje adayı:** Bir veya birden çok geri bildirime bağlanarak yapısal sorunu tanımla.
2. **Değerlendirme:** Kök neden, etkilenen insanlar, alternatif çözüm, uygulanabilirlik, risk, erişilebilirlik ve insan hakları etkisini incele.
3. **Onay ve plan:** Yetkili proje sahibi belirle; kapsam, kaynak, takvim ve başarı ölçütlerini kararlaştır.
4. **Uygulama:** Projeyi ve NextTask alt görevlerini takip et; değişiklik ve kararları kayıt altına al.
5. **Etki değerlendirme:** Çözümün ilgili insanlarda ve kurumda gerçek iyileşme sağlayıp sağlamadığını doğrula; olumsuz etkileri de kaydet.
6. **Kapanış veya iyileştirme:** Sonucu kaynak geri bildirimlere bildir; sorun sürüyorsa projeyi gözden geçir.

**Ölçülecek göstergeler:** Yanıt süresi ve niteliği, değerlendirme tamamlanma oranı, gerçekleşen görevler, sorunun tekrar etme sıklığı, projelerin kalıcı etkisi ve etkilenenlerin geri bildirimleri. Görev sayısını veya proje sayısını insan yararıyla eşitlemeyiz.

## Proje kapanışında insan merkezli etki kontrolü

Projenin teslim edilmesi, görevlerin kapanması veya takvime uyulması **insanlar için gerçek yarar sağlandığını kanıtlamaz**. Kapanış değerlendirmesinde başlangıç koşulları, etkilenen bireylerin doğruladığı değişim, erişilebilirlik ve haklar, istenmeyen zararlar, sorunun yeniden yaşanması ve gerekiyorsa düzeltici adımlar ele alınmalıdır. [İnsan Merkezli Etki Değerlendirmesi](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.tr.md) çerçevesi ve [vaka şablonu](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.tr.md) esas alınabilir. Bu, henüz otomasyona dönüştürülmemiş bir **tasarım gereğidir**.

**NextResult entegrasyonu (planlanan):** [NextResult](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.tr.md), NextProject projelerinin insanlar üzerindeki gerçek sonuçlarını, hak güvencelerini, zararlarını ve bağımsız/insan denetimli değerlendirme kanıtlarını izlemek için ortak modül olacaktır. NextProject uygulamayı ve yetkili kapanışı yönetir; NextResult insana etkisini değerlendirir. **Projenin tamamlanması faydanın doğrulandığı anlamına gelmez.** Entegrasyon henüz geliştirilmedi.

## Belgelendirme ve mevcut durum

Bu README `NextProject/` klasörünün amacını ve işleyişini açıklar. Gelecekte açılacak her alt klasörde ayrı açıklayıcı README olacak ve üst klasör README'sinden bağlantı verilecektir. Temel belge İngilizcedir; Almanca, Türkçe ve Arapça sürümler de burada tutulur.

**Durum: Tasarım ve belgelendirme aşaması.** NextProject servis kodu, veritabanı, API, gerçek yetkilendirme, NextVoice entegrasyonu ve otomatik görev/proje oluşturma bu depoda henüz bulunmuyor.

[NextLife ana sayfası](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.tr.md) · [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.tr.md) · [NextAgora projelendirme](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/projects/README.tr.md)

## Yazılım projeleri entegrasyonu

NextDeveloper'ın ilk aşamasında yazılım projesi kayıtları GitHub Projects ve Issues üzerinden yönetilir. Bu, NextProject'in kurumsal dönüşüm yaşam döngüsünün yerine geçmez. Gereksinim, kilometre taşı, kabul kriterleri ve etki kanıtları kalıcı kimlikler ve bağlantılarla tutulur; bağımsız NextProject servisi geliştirildiğinde GitHub geçmişi korunarak entegrasyon yapılır.

## 2026-12-01 local pilot

Local pilot implements draft transformation candidates, source-verified feedback links and authorized views. It does not approve budgets or launch projects. NextVoice validates each source link using the same scoped user identity; only necessary source IDs/revisions are returned. Creation and linking are retry-safe. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.
