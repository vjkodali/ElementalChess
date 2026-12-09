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
public class EarthBishop extends Bishop {
    private ImageView imageViewEB;
    
    public EarthBishop () {
        Image imageB = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthB.png");
        imageViewEB = new ImageView(imageB);
        imageViewEB.setFitWidth(75);
        imageViewEB.setFitHeight(75);
    }
    public ImageView getImageViewEB() {
        return imageViewEB;
    }
}