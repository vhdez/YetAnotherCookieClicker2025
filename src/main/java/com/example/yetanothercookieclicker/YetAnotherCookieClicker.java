package com.example.yetanothercookieclicker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class YetAnotherCookieClicker extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(YetAnotherCookieClicker.class.getResource("CookieClickerView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("My Best Cookie Clicker Yet");
        stage.setScene(scene);
        stage.show();
    }
}
