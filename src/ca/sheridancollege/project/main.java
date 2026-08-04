package ca.sheridancollege.project;

public class main {
    public static void main(String[] args) {
        WarPlayer player1 = new WarPlayer("Player 1");
        WarPlayer player2 = new WarPlayer("Player 2");

        WarGame game;
        game = new WarGame("War Card Game", player1, player2);
        game.play();
    }

}
