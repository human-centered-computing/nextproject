# NextProject · Aday projeden incelenmiş kapanışa

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Modül sayfası](../README.tr.md)

Yerel pilot: aday taslakları, yetki kapsamındaki kaynak bağlantıları ve sürümlü dışa aktarım. Pilot bütçe onayı, proje başlatma veya modüller arası etki doğrulaması yapmaz.

![İş akışı ve durma koşulu](../assets/workflow.tr.svg)

## Algoritma

1. **Yapısal ihtiyacı değerlendir.** Yetkili geri bildirimleri bağla; bilgi, görev ve proje değerlendirmelerini ayrı kaydet. Basit bir başvuru proje gerektirmeyebilir.
2. **Projenin kaynak sürümünü sabitle.** Sunucudaki sürümlü proje çıktısını ve özet kimliğini kullan; düzenlenebilir tarayıcı alanı esas kaynak değildir.
3. **Kapsamı incelet ve yetkiyi doğrula.** Sorumlu insan seçenekleri, kaynakları, hakları, riskleri ve insan faydası ölçütlerini inceler. Taslak bütçe veya başlatma kararı değildir.
4. **Teslimi ve kapsam değişikliklerini izle.** Kilometre taşlarını, iş kayıtlarını ve değişiklikleri incelenen sürümlere bağla. Kapsam değişirse uygulamadan önce yeniden değerlendir.
5. **Kapanıştan önce etkiyi değerlendir.** Başlangıç durumunu etkilenen insanların sonuçlarıyla karşılaştır, belirsizlikleri ve zararları kaydet; kapanış veya tekrar kararını yetkili kişi versin.

## Durma koşulları

Dışa aktarılan proje özeti değişirse eski sürümün onayı geçerli değildir. Tamamlanan bir görev tek başına geri bildirimi kapatmaz veya faydayı kanıtlamaz.

## Önerilen kabul kontrolleri

- Üç değerlendirme otomatik olarak üç eylem oluşturmasın.
- Proje dışa aktarımı değişince eski fabrika girdisi geçersiz olsun.
- Kapanış notu yapılan işi kanıtla desteklenen sonuçtan ayırsın.

Bu dokümantasyon değişikliği yeni bir çalışma zamanı testi veya dağıtım kanıtı değildir.

## Kaynak ve kapsam

- İncelenen `main` commit’i: `b1b4e646da524af61b1a42469110b974e143cd8c`.
- [IMPLEMENTATION.md](../IMPLEMENTATION.md)
