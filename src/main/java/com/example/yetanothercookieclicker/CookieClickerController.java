package com.example.yetanothercookieclicker;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class CookieClickerController {
    // Fields for my GUI controls
    public Label cookiesLabel;
    public ImageView cookieImgV;

    // Fields for app data
    int numberOfCookies;
    boolean displayCookie1 = true;
    ArrayList<Image> cookies = new ArrayList<>();
    Image cookieImg1;
    Image cookieImg2;

    // a method that gets called first (right after the Controls are displayed, but
    // before the user can use the GUI)
    public void initialize() throws Exception {
        FileInputStream input = new FileInputStream("src/Cookie1.png");
        cookieImg1 = new Image(input);
        input = new FileInputStream("src/Cookie2.png");
        cookieImg2 = new Image(input);
        cookieImgV.setImage(cookieImg1);
    }

    // Methods for onAction code
    public void updatesCookies() throws Exception {
        numberOfCookies = numberOfCookies + 1;
        cookiesLabel.setText("Cookies #" + numberOfCookies);
        System.out.println("Cookies updated to:" + numberOfCookies);
        if (displayCookie1) {
            cookieImgV.setImage(cookieImg2);
            displayCookie1 = false;
        } else {
            cookieImgV.setImage(cookieImg1);
            displayCookie1 = true;
        }
    }


}
