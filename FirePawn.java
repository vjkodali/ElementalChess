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
public class FirePawn extends Pawn {
    private ImageView imageViewFP;
    
    public FirePawn () {
        Image imageP = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireP.png");
        imageViewFP = new ImageView(imageP);
        imageViewFP.setFitWidth(75);
        imageViewFP.setFitHeight(75);
    }
    public ImageView getImageViewFP() {
        return imageViewFP;
    }
}