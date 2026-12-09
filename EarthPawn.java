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
public class EarthPawn extends Pawn {
    private ImageView imageViewEP;
    
    public EarthPawn () {
        Image imageP = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthP.png");
        imageViewEP = new ImageView(imageP);
        imageViewEP.setFitWidth(75);
        imageViewEP.setFitHeight(75);
    }
    public ImageView getImageViewEP() {
        return imageViewEP;
    }
}