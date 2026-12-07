package games.poker;

import cards.Card;
import cards.Deck;
import cards.Hand;
import games.Game;

import java.util.Arrays;
import java.util.Scanner;

public class Poker extends Game {
    public Poker() {
        super("Poker");
    }

    @Override
    public void play(Scanner in) {
        Deck deck = new Deck();
        deck.shuffle();
        Hand player = new Hand();
        Hand dealer = new Hand();

        for (int i = 0; i < 2; i++) {
            Card card = deck.drawCard().orElseThrow();
            card.setFaceUp(true);
            player.add(card);
            dealer.add(deck.drawCard().orElseThrow());
        }

        Card[] board = new Card[5];
        for (int i = 0; i < board.length; i++) {
            board[i] = deck.drawCard().orElseThrow();
        }

        System.out.println("Welcome to Poker!");
        System.out.println("Make your best five-card hand from your two cards and the five shared cards.");

        String[] stages = {"Flop", "Turn", "River"};
        String[] actions = {"Reveal the turn", "Reveal the river", "Go to showdown"};
        int revealed = 0;
        for (int stage = 0; stage < stages.length; stage++) {
            int visibleCards = stage + 3;
            while (revealed < visibleCards) {
                board[revealed++].setFaceUp(true);
            }
            System.out.println("\n--- " + stages[stage] + " ---");
            printState(player, dealer, board);
            if (!readContinueOrFold(in, actions[stage])) {
                return;
            }
        }

        for (Card card : dealer.cards()) {
            card.setFaceUp(true);
        }
        System.out.println("\n--- Showdown ---");
        printState(player, dealer, board);

        PokerHandEvaluator.Score playerScore = PokerHandEvaluator.bestHand(player.cards(), board);
        PokerHandEvaluator.Score dealerScore = PokerHandEvaluator.bestHand(dealer.cards(), board);
        System.out.println("Your hand: " + playerScore.categoryName());
        System.out.println("Dealer hand: " + dealerScore.categoryName());

        int result = playerScore.compareTo(dealerScore);
        if (result > 0) {
            addWin();
            System.out.println("You win!");
        } else if (result < 0) {
            System.out.println("Dealer wins.");
        } else {
            System.out.println("It's a tie!");
        }
        System.out.println("Poker wins: " + getWins());
    }

    private static void printState(Hand player, Hand dealer, Card[] board) {
        printCards("Your cards", player.cards());
        printCards("Dealer", dealer.cards());
        printCards("Board", Arrays.asList(board));
    }

    private static void printCards(String label, Iterable<Card> cards) {
        System.out.printf("%-12s", label);
        for (Card card : cards) {
            System.out.printf(" [%s]", card);
        }
        System.out.println();
    }

    private static boolean readContinueOrFold(Scanner in, String action) {
        System.out.println("1. " + action);
        System.out.println("2. Fold");
        System.out.print("Choose an option: ");
        while (in.hasNext()) {
            String choice = in.next();
            if (choice.equals("1")) {
                return true;
            }
            if (choice.equals("2")) {
                System.out.println("You folded.");
                return false;
            }
            System.out.print("Invalid choice. Please enter 1 or 2: ");
        }
        return false;
    }
}
