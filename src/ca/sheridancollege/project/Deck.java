/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author vegan
 */
public class Deck extends GroupOfCards{
    public Deck() {
        super(52);
    }

    public void createDeck() {
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.Number number : Card.Number.values()) {
                addCard(new WarCard(suit, number));
            }
        }
    }

    public Card dealCard() {
        return removeCard();
    }
}

