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
public class EarthQueen extends Queen {
    private ImageView imageViewEQ;
    
    public EarthQueen () {
        Image imageQ = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthQ.png");
        imageViewEQ = new ImageView(imageQ);
        imageViewEQ.setFitWidth(75);
        imageViewEQ.setFitHeight(75);
    }
    public ImageView getImageViewEQ() {
        return imageViewEQ;
    }
}