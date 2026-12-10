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
public class FireKing extends King {
    private ImageView imageViewFK;
    
    public FireKing () {
        Image imageK = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\FireK.png");
        imageViewFK = new ImageView(imageK);
        imageViewFK.setFitWidth(75);
        imageViewFK.setFitHeight(75);
    }
    public ImageView getImageView() {
        return imageViewFK;
    }
}