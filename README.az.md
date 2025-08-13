# JavaFX Dərsi: Asılqan Adam (Hangman)

Bu repozitoriya JavaFX ilə dərs keçmək üçün minimal layihədir. Tətbiq sadə "Asılqan Adam" (Hangman) oyunu nümunəsidir. Kod strukturunu, FXML istifadəsini, controller məntiqini və `gradle` ilə qurulmanı göstərir.

## Tələblər
- Java 17 (və ya daha yeni)
- Gradle Wrapper repoda var (`./gradlew`)
- JavaFX 21 (Gradle plugin avtomatik gətirir)

## Layihəni işə salmaq
```bash
./gradlew run
```
Əgər macOS-da modul problemləri görsəniz, JDK 17 istifadə etdiyinizə əmin olun.

## Struktur
- `src/main/java/com/ltc/javafxlesson/HelloApplication.java`: Proqramın başlanğıc nöqtəsi, `hangman-view.fxml` yüklənir.
- `src/main/java/com/ltc/javafxlesson/HelloController.java`: Oyun məntiqi və UI ilə qarşılıqlı əlaqə.
- `src/main/resources/com/ltc/javafxlesson/hangman-view.fxml`: UI tərtibatı (FXML).
- `src/main/java/module-info.java`: Java modul təsviri (JavaFX modulları tələb olunur).
- `build.gradle.kts`: Layihə konfiqurasiyası (Java 17, JavaFX plugin və s.).

## Oyunun qaydaları
- Təsadüfi seçilən bir söz üçün hərf təxmin edirsiniz.
- Düz hərf açılır, səhv hərf həyatları azaldır.
- 6 səhv hüququnuz var. 0 olduqda uduzursunuz.
- Bütün hərfləri açdıqda qalib gəlirsiniz.

## Dərsdə müzakirə mövzuları
- JavaFX `Application` və `Stage`/`Scene` anlayışları
- FXML faylının yüklənməsi: `FXMLLoader`
- Controller sinfi və `@FXML` annotasiyası
- Event handling: `onAction` metodları
- Observable UI elementləri və `initialize()` metodu
- Layihə qurulması: Gradle, `org.openjfx.javafxplugin`

## Məşq üçün fikirlər
- Söz siyahısını fayldan yükləmək
- UI-ya qrafik "adam" çəkmək (Canvas, Shapes)
- Klaviatura ilə giriş (KeyEvent) dəstəyi
- Dil dəstəyi (Azerbaycan dili/ingilis dili arasında keçid)
- Qalıq həyatları progress bar ilə göstərmək

Uğurlar və xoş dərslər!
