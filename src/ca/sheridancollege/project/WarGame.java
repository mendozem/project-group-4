/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author vegan
 */
public class WarGame extends Game {

    private Deck deck;
    private WarPlayer player1;
    private WarPlayer player2;
    private Scanner input = new Scanner(System.in);

    public WarGame(String name, WarPlayer player1, WarPlayer player2) {
        super(name);
        getPlayers().add(player1);
        getPlayers().add(player2);
        this.deck = new Deck();
    }

    public void dealCards() {
        deck.createDeck();
        deck.shuffle();

        Player p1 = getPlayers().get(0);
        Player p2 = getPlayers().get(1);

        while (!deck.getCards().isEmpty()) {
            p1.receiveCard(deck.dealCard());
            if (!deck.getCards().isEmpty()) {
                p2.receiveCard(deck.dealCard());
            }
        }

    }

    @Override
    public void play() {
        dealCards();

        Player p1 = getPlayers().get(0);
        Player p2 = getPlayers().get(1);

        int round = 1;
        
        while (checkWin() == null) {
            Card card1 = p1.drawCard();
            Card card2 = p2.drawCard();

            System.out.println(p1.getName() + " plays " + card1);
            System.out.println(p2.getName() + " plays " + card2);

            int result = compare(card1, card2);

            if (result > 0) {
                p1.receiveCard(card1);
                p1.receiveCard(card2);
                System.out.println(p1.getName() + " wins the round.");
            } else if (result < 0) {
                p2.receiveCard(card1);
                p2.receiveCard(card2);
                System.out.println(p2.getName() + " wins the round.");
            } else {
                System.out.println("Tie! WAR!");
                ArrayList<Card> pot = new ArrayList<>();
                pot.add(card1);
                pot.add(card2);
                handleWar(p1, p2, pot);
            }
            System.out.println(
                p1.getName() + ": " + p1.getCardCount() + " cards");

            System.out.println(
                p2.getName() + ": " + p2.getCardCount() + " cards");

            System.out.println("Press Enter for the next round");
            input.nextLine();
            round++;
            
        }

        declareWinner();

    }

    public int compare(Card card1, Card card2) {
        return card1.getValue() - card2.getValue();

    }

    public void handleWar(Player p1, Player p2, ArrayList<Card> pot) {

        // checking if everyone has 4 cards
        if (p1.getCardCount() < 4 || p2.getCardCount() < 4) {
            resolveShortWar(p1, p2, pot);
            return;
        }

        // Each player puts down 3 cards face down in the pile
        for (int i = 0; i < 3; i++) {
            pot.add(p1.drawCard());
            pot.add(p2.drawCard());

        }

        // Each player puts down a card facing up
        Card card1 = p1.drawCard();
        Card card2 = p2.drawCard();
        pot.add(card1);
        pot.add(card2);

        System.out.println(p1.getName() + " reveals " + card1);
        System.out.println(p2.getName() + " reveals " + card2);

        int result = compare(card1, card2);

        if (result == 0) {
            System.out.println("Tied AGAIN! Another WAR!");
            handleWar(p1, p2, pot); // do it all again, same pot, bigger pile
        } else if (result > 0) {
            awardCards(p1, pot);
        } else {
            awardCards(p2, pot);
        }
    }

    // Alternate path if player doesnt have four cards
    private void resolveShortWar(Player p1, Player p2, ArrayList<Card> pot) {
        Card last1 = null;
        Card last2 = null;

        while (p1.getCardCount() > 0) {
            last1 = p1.drawCard();
            pot.add(last1);
        }
        while (p2.getCardCount() > 0) {
            last2 = p2.drawCard();
            pot.add(last2);
        }

        if (last1 == null) {
            awardCards(p2, pot);
        } else if (last2 == null) {
            awardCards(p1, pot);
        } else if (compare(last1, last2) >= 0) {
            awardCards(p1, pot);
        } else {
            awardCards(p2, pot);
        }
    }

    // Winner gets the entire pile
    private void awardCards(Player winner, ArrayList<Card> pot) {
        for (Card c : pot) {
            winner.receiveCard(c);
        }
        System.out.println(winner.getName() + " wins " + pot.size() + " cards!");
    }

    public Player checkWin() {
        Player p1 = getPlayers().get(0);
        Player p2 = getPlayers().get(1);

        if (p1.getCardCount() == 0) {
            return p2;
        }
        if (p2.getCardCount() == 0) {
            return p1;
        }
        return null;

    }

    @Override
    public void declareWinner() {
        Player winner = checkWin();
        System.out.println(winner.getName() + " wins the game ");
    }

}
