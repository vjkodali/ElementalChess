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
public class WaterBishop extends Bishop {
    private ImageView imageViewWB;
    
    public WaterBishop () {
        Image imageB = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterB.png");
        imageViewWB = new ImageView(imageB);
        imageViewWB.setFitWidth(75);
        imageViewWB.setFitHeight(75);
    }
    public ImageView getImageViewWB() {
        return imageViewWB;
    }
}