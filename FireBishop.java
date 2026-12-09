/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elementalchess;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 *
 * @author vijay
 */
public class FireBishop extends Bishop {
    private ImageView imageViewFB;
    
    public FireBishop () {
        Image imageB = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireB.png");
        imageViewFB = new ImageView(imageB);
        imageViewFB.setFitWidth(75);
        imageViewFB.setFitHeight(75);
    }
    public ImageView getImageViewFB() {
        return imageViewFB;
    }
}