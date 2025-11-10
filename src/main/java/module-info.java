module com.example.yetanothercookieclicker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.yetanothercookieclicker to javafx.fxml;
    exports com.example.yetanothercookieclicker;
}