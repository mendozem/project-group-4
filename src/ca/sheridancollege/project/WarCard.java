/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author vegan
 */
public class WarCard extends Card{
    public WarCard(Suit suit, Number number) {
        super(suit, number);
    }
    
    @Override
    public String toString() {
        return getNumber() + " of " + getSuit();
    }
}
