module com.ltc.javafxlesson {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.ltc.javafxlesson to javafx.fxml;
    exports com.ltc.javafxlesson;
}