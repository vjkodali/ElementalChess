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
public class EarthKing extends King {
    private ImageView imageViewEK;
    
    public EarthKing () {
        Image imageK = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthK.png");
        imageViewEK = new ImageView(imageK);
        imageViewEK.setFitWidth(75);
        imageViewEK.setFitHeight(75);
    }
    public ImageView getImageViewEK() {
        return imageViewEK;
    }
}