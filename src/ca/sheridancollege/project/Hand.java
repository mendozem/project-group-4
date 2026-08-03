/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author vegan
 */
public class Hand extends GroupOfCards{
    public Hand() {
        super(52);
    }

    public Card draw() {
        return removeCard();
    }

    public int getCardCount() {
        return count();
    }
}
