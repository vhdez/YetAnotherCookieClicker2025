package com.example.yetanothercookieclicker;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CookieClickerController {
    // Fields for my GUI controls
    public Label cookiesLabel;

    // Fields for app data
    int numberOfCookies;

    // Methods for onAction code
    public void updatesCookies() {
        numberOfCookies = numberOfCookies + 1;
        cookiesLabel.setText("Cookies #" + numberOfCookies);
        System.out.println("Cookies updated to:" + numberOfCookies);
    }


}
