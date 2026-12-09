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
public class EarthRook extends Rook {
    private ImageView imageViewER;
    
    public EarthRook () {
        Image imageR = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthR.png");
        imageViewER = new ImageView(imageR);
        imageViewER.setFitWidth(75);
        imageViewER.setFitHeight(75);
    }
    public ImageView getImageViewER() {
        return imageViewER;
    }
}