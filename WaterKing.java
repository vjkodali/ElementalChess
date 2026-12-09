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
public class WaterKing extends King {
    private ImageView imageViewWK;
    
    public WaterKing () {
        Image imageK = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterK.png");
        imageViewWK = new ImageView(imageK);
        imageViewWK.setFitWidth(75);
        imageViewWK.setFitHeight(75);
    }
    public ImageView getImageViewWK() {
        return imageViewWK;
    }
}