# JavaFX nədir? (Tələbələr üçün dərs)

JavaFX masaüstü (desktop) və qismən də qurulmuş cihazlar üçün müasir, modul və Java əsaslı UI kitabxanasıdır. Scene Graph (səhnə qrafı), FXML (UI üçün XML təsviri), CSS (tərtibat), güclü event sistemi və bağlamalar (bindings) ilə rahat və oxunaqlı UI-lar qurmağa imkan verir.

## Niyə JavaFX?
- Müasir UI komponentləri (Controls) və Layout panelləri ilə gəlir
- FXML və CSS ilə UI kodunu məntiqdən ayırır
- Java ekosistemi: Gradle/Maven, JUnit, modul sistemi (JPMS)
- Scene Graph modeli ilə deklarativ UI qurmaq rahatdır

## Əsas anlayışlar
### Application → Stage → Scene → Node (Scene Graph)
- `Application`: Proqramın başlanğıc nöqtəsi. `start(Stage)` metodunu override edirsiniz.
- `Stage`: Pəncərə. Baş pəncərə `primaryStage` adlanır.
- `Scene`: Pəncərənin içindəki kök (root) UI ağacı.
- `Node`: Bütün UI elementləri (məsələn, `Button`, `Label`, `Pane`) bir `Node`-dur və səhnə qrafında yerləşirlər.

### FXML
- UI-nı XML faylında təsvir etməyə imkan verir.
- Controller sinfi ilə birlikdə işləyir; UI eventləri və məntiq controller-də olur.
- Fayl yükləmə: `FXMLLoader.load(...)`.

### CSS
- JavaFX komponentlərinin görünüşünü CSS ilə temalandırmaq mümkündür.
- Standart CSS xüsusiyyətləri + JavaFX-ə özəl selector-lar.

### Layihə modulları (JPMS)
- `module-info.java` ilə hansı modullardan istifadə etdiyinizi qeyd edirsiniz: `javafx.controls`, `javafx.fxml`, `javafx.graphics`, və s.
- Açıq etmək üçün: `opens com.example to javafx.fxml;`

### Event-lər və Binding-lər
- Event handling: `onAction`, `setOnMouseClicked`, və s.
- `Property` və `Binding`: UI ilə model arasında avtomatik sinxronizasiya.

### Concurrency (iş paralelliyi)
- UI thread bloklanmamalıdır. Uzunmüddətli işlər üçün `Task` və `Service` istifadə edin.
- UI dəyişiklikləri yalnız JavaFX Application Thread-də edilməlidir.

## Kiçik nümunə
FXML (UI):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.control.*?>
<VBox xmlns:fx="http://javafx.com/fxml" fx:controller="com.example.DemoController" spacing="10" alignment="CENTER">
    <Label fx:id="messageLabel" text="Salam, JavaFX!"/>
    <TextField fx:id="nameField" promptText="Adınızı yazın"/>
    <Button text="Təsdiq et" onAction="#onConfirm"/>
</VBox>
```

Controller (məntiq):
```java
public class DemoController {
    @FXML private Label messageLabel;
    @FXML private TextField nameField;

    @FXML
    private void onConfirm() {
        String name = nameField.getText();
        messageLabel.setText("Salam, " + (name == null || name.isBlank() ? "Dünya" : name) + "!");
    }
}
```

Application (başlatma):
```java
public class DemoApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("demo.fxml"));
        Scene scene = new Scene(loader.load(), 400, 300);
        stage.setTitle("JavaFX Demo");
        stage.setScene(scene);
        stage.show();
    }
}
```

## Layout panelləri
- `HBox`, `VBox`: üfiqi/dik düzülüş
- `BorderPane`: top/right/bottom/left/center sahələr
- `GridPane`: cədvəl tipli yerləşdirmə
- `StackPane`, `AnchorPane`, `FlowPane`: ehtiyacdan asılı seçimlər

## Faydalı komponentlər (Controls)
- `Label`, `Button`, `TextField`, `PasswordField`
- `ListView`, `TableView`, `TreeView`
- `ComboBox`, `DatePicker`, `Slider`, `ProgressBar`

## CSS ilə tərtibat
- Stylesheet qoşma: `scene.getStylesheets().add(getClass().getResource("app.css").toExternalForm());`
- Məsələn:
```css
.root { -fx-font-family: "Inter"; }
.button.primary { -fx-background-color: #2962ff; -fx-text-fill: white; }
```

## Gradle ilə işləmə
- Plugin: `id("org.openjfx.javafxplugin")`
- `javafx { modules = ["javafx.controls", "javafx.fxml"] }`
- İşə salmaq: `./gradlew run`

## Modul konfiqurasiyası
`module-info.java` nümunə:
```java
module com.example.app {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example to javafx.fxml;
    exports com.example;
}
```

## Test və səhvlər
- UI testləri üçün TestFX və ya inteqrasiya testləri istifadə oluna bilər.
- Yayılan səhvlər: modul konfiqurasiyası, səhv classpath/modulepath ayarları, FXML-də `fx:id`/controller uyğunsuzluğu.

## Performans məsləhətləri
- UI thread-i bloklamayın; fon işlərini `Task`/`Service` ilə edin.
- Çox iri Scene Graph-dan qaçın; lazımsız `Node`-ları azaltmaq.

## Paketləmə və yayım
- `org.beryx.jlink` plugin ilə yüngül "runtime image" yaratmaq mümkündür.
- Və ya `jpackage` ilə quraşdırıcılar hazırlaya bilərsiniz.

## Öyrənmə resursları
- Rəsmi bələdçi: https://openjfx.io
- UI komponentləri üçün JavaDocs
- Nümunə layihələr və GitHub repoları

---
Bu sənəd tələbələrə JavaFX-in əsas anlayışlarını, tipik layihə quruluşunu və ən yaxşı təcrübələri tez mənimsəmək üçün nəzərdə tutulub. Daha dərinə getdikcə FXML + Controller dizaynı, Binding-lər və Concurrency kimi mövzuları kod nümunələri ilə təcrübə etməyiniz tövsiyə olunur.