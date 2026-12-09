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
public class WaterKnight extends Knight {
    private ImageView imageViewWN;
    
    public WaterKnight () {
        Image imageN = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterN.png");
        imageViewWN = new ImageView(imageN);
        imageViewWN.setFitWidth(75);
        imageViewWN.setFitHeight(75);
    }
    public ImageView getImageViewWN() {
        return imageViewWN;
    }
}