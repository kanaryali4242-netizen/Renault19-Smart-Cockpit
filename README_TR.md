# Renault 19 Smart Cockpit

Bu depo, Renault 19 Smart Cockpit projesinin başlangıç kaynak kodudur.

## Modüller
- `cockpit`: Araçta kullanılacak ana ekran uygulaması.
- `bridge`: İkinci telefondaki yardımcı uygulama.

## APK derleme
GitHub deposuna yüklendikten sonra Actions sekmesinden **Android APK Build** iş akışını çalıştırın.
Başarılı derleme sonunda APK dosyaları Actions çalıştırmasının **Artifacts** bölümünden indirilebilir.

## Önemli
Bu paket tamamlanmış ürün değildir; ilk geliştirme iskeletidir. Telefonlar arası veri aktarımı,
YouTube Music kontrolü, Türkçe sesli bildirim, gerçek arama kontrolü ve Google Maps entegrasyonu
henüz tamamlanmamıştır. Derleme iş akışı da GitHub üzerinde ilk kez çalıştırılıp doğrulanmalıdır.

Başlangıçta ücretli API veya ücretli servis kullanılacak şekilde yapılandırılmamıştır.
GitHub Actions kullanım limitleri hesap türüne ve depo ayarlarına göre değişebilir.
