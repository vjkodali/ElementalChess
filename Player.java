/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.elementalchess;

/**
 *
 * @author vijay
 */
public class Player {
//Represents a player with a name and element.
private String name;
private boolean movesFirst;
private String element;
//Constructor: Sets placeholder values for all player variables.
public Player()
{
    name = "First Last";
    movesFirst = true;
    element = "Air";
}
//Mutator for Player name.
public void setName(String newName)
{
    name = newName;
}
//Accessor for Player name.
public String getName()
{
    return name;
}
//Mutator for movesFirst.
public void setMovesFirst()
{
    movesFirst = false;
}
//Accessor for movesFirst.
public boolean getMovesFirst()
{
    return movesFirst;
}
//Mutator for Player Element.
public void setElement(String newElement)
{
    element = newElement;
}
//Accessor for PlayerElement;
public String getElement()
{
    return element;
}
}