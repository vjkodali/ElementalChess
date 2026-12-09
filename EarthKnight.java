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
public class EarthKnight extends Knight {
    private ImageView imageViewEN;
    
    public EarthKnight () {
        Image imageN = new Image("file:C:\\Users\\vijay\\Desktop\\CSI 2300\\EarthN.png");
        imageViewEN = new ImageView(imageN);
        imageViewEN.setFitWidth(75);
        imageViewEN.setFitHeight(75);
    }
    public ImageView getImageViewEN() {
        return imageViewEN;
    }
}