/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elementalchess;

import javafx.scene.image.ImageView;

/**
 *
 * @author vijay
 */
public abstract class Piece {
//Represents a piece of any type, player, or element.
private String name;
protected boolean player;
private String element;
private String ability;
//Constructor: Sets placeholders for each variable.
public Piece()
{
name = "Pawn";
player = true;
element = "Air";
ability = "None";
}
//Piece Name mutator.
public void setName(String newName)
{
    name = newName;
}
//Piece Name accessor.
public String getName()
{
    return name;
}
//Player mutator.
public void setPlayer()
{
    player = false;
}
//Player accessor.
public boolean getPlayer()
{
    return player;
}
//Piece element mutator.
public void setElement(String newElement)
{
    element = newElement;
}
//Piece element accessor.
public String getElement()
{
    return element;
}
//Piece ability mutator.
public void setAbility(String newAbility)
{
    ability = newAbility;
}
//Piece ability accessor.
public String getAbility()
{
    return ability;
}

public abstract ImageView getImageView();
}