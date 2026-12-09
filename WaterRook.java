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
public class WaterRook extends Rook {
    private ImageView imageViewWR;
    
    public WaterRook () {
        Image imageR = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterR.png");
        imageViewWR = new ImageView(imageR);
        imageViewWR.setFitWidth(75);
        imageViewWR.setFitHeight(75);
    }
    public ImageView getImageViewWR() {
        return imageViewWR;
    }
}