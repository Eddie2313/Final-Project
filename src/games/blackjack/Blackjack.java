
package games.blackjack;

import games.Game;
import java.util.Scanner;

public class Blackjack extends Game {

    public Blackjack() {
        super("Blackjack");
    }

    @Override
    public void play(Scanner in) {
        BlackjackRound round = new BlackjackRound();

        System.out.println("\n========== BLACKJACK ==========");

        // end round if initial blackjack is dealt
        if (round.isFinished()) {
            System.out.println("An initial Blackjack was dealt!");
            return;
        }

        while (!round.isFinished()) {
            displayHands(round);

            System.out.println("\n1. Hit");
            System.out.println("2. Stand");
            System.out.print("Choose an action: ");

            String choice = in.nextLine().trim();

            switch (choice) {
                case "1":
                    round.hit();
                    break;

                case "2":
                    round.stand();
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        System.out.println("\n========== FINAL HANDS ==========");
        displayHands(round);

        switch (round.getResult()) {
            case "Win":
                System.out.println("\nYou win!");
                addWin();
                break;

            case "Loss":
                System.out.println("\nYou lose!");
                break;

            case "Tie":
                System.out.println("\nIt's a tie!");
                break;
        }

        System.out.println("\nReturning to the lobby...");
    }

    // Displays the current hands and their totals.
    private void displayHands(BlackjackRound round) {
        System.out.println("\nDealer's hand: " + round.getDealerCards());
        System.out.println("Dealer's total: " + round.getDealerTotal());

        System.out.println("\nYour hand: " + round.getPlayerCards());
        System.out.println("Your total: " + round.getPlayerTotal());
    }
}
