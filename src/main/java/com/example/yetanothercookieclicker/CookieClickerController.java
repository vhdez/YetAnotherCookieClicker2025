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
    ArrayList<Image>  cookieImages = new ArrayList<>();
    int currentImageNumber;

    // a method that gets called first (right after the Controls are displayed, but
    // before the user can use the GUI)
    public void initialize() throws Exception {
        // Load all images
        FileInputStream input = new FileInputStream("src/Cookie1.png");
        cookieImages.add(new Image(input));
        input = new FileInputStream("src/Cookie2.png");
        cookieImages.add(new Image(input));
        input = new FileInputStream("src/Cookie3.png");
        cookieImages.add(new Image(input));

        // Display first image
        currentImageNumber = 0;
        cookieImgV.setImage(cookieImages.get(currentImageNumber));
    }

    // Methods for onAction code
    public void updatesCookies() throws Exception {
        numberOfCookies = numberOfCookies + 1;
        cookiesLabel.setText("Cookies # " + numberOfCookies);
        System.out.println("Cookies updated to:" + numberOfCookies);
        if (currentImageNumber < cookieImages.size()-1 ) {
            currentImageNumber = currentImageNumber + 1;
        } else {
                currentImageNumber = 0;
        }
        cookieImgV.setImage(cookieImages.get(currentImageNumber));
    }


}
