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
public class WaterQueen extends Queen {
    private ImageView imageViewWQ;
    
    public WaterQueen () {
        Image imageQ = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\WaterQ.png");
        imageViewWQ = new ImageView(imageQ);
        imageViewWQ.setFitWidth(75);
        imageViewWQ.setFitHeight(75);
    }
    public ImageView getImageViewWQ() {
        return imageViewWQ;
    }
}