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
public class FireKnight extends Knight {
    private ImageView imageViewFN;
    
    public FireKnight () {
        Image imageN = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireN.png");
        imageViewFN = new ImageView(imageN);
        imageViewFN.setFitWidth(75);
        imageViewFN.setFitHeight(75);
    }
    public ImageView getImageViewFN() {
        return imageViewFN;
    }
}