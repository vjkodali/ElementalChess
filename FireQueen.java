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
public class FireQueen extends Queen {
    private ImageView imageViewFQ;
    
    public FireQueen () {
        Image imageQ = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireQ.png");
        imageViewFQ = new ImageView(imageQ);
        imageViewFQ.setFitWidth(75);
        imageViewFQ.setFitHeight(75);
    }
    public ImageView getImageView() {
        return imageViewFQ;
    }
}