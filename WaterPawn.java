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
public class WaterPawn extends Pawn {
    private ImageView imageViewWP;
    
    public WaterPawn () {
        Image imageP = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterP.png");
        imageViewWP = new ImageView(imageP);
        imageViewWP.setFitWidth(75);
        imageViewWP.setFitHeight(75);
    }
    public ImageView getImageViewWP() {
        return imageViewWP;
    }
}