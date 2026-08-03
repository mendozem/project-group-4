/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

/**
 * A class that models each Player in the game.
 * Each player has a unique name and a hand of cards.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 * @author Collins Noble August 2026
 */
public abstract class Player {

    private String name;
    private Hand hand;

    /**
     * Creates a player with a unique name and an empty hand.
     *
     * @param name the unique name of the player
     */
    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    /**
     * Returns the player's name.
     *
     * @return the player name
     */
    public String getName() {
        return name;
    }

    /**
     * Changes the player's name.
     *
     * @param name the player name to set
     */
    public void setName(String name) {
        this.name = name;
    }



    /**
     * Draws the top card from the player's hand.
     *
     * @return the card drawn, or null if the hand is empty
     */
    public Card drawCard() {
        return hand.draw();
    }

    /**
     * Adds a won card to the player's hand.
     *
     * @param card the card won by the player
     */
    public void receiveCard(Card card) {
        hand.addCard(card);
    }

    /**
     * Returns the number of cards currently held by the player.
     *
     * @return the player's card count
     */
    public int getCardCount() {
        return hand.getCardCount();
    }

    /**
     * The method to be overridden by a specific type of player.
     */
    public abstract void play();
}