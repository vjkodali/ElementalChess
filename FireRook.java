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
public class FireRook extends Rook {
    private ImageView imageViewFR;
    
    public FireRook () {
        Image imageR = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireR.png");
        imageViewFR = new ImageView(imageR);
        imageViewFR.setFitWidth(75);
        imageViewFR.setFitHeight(75);
    }
    public ImageView getImageViewFR() {
        return imageViewFR;
    }
}