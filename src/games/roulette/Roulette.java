package games.roulette;

import java.util.Scanner;
import games.Game;

public class Roulette extends Game {
    private Wheel wheel;    // composition: a Roulette game HAS-A Wheel

    public Roulette() {
        super("Roulette");
        wheel = new Wheel();
    }

    @Override
    public void play(Scanner in) {
        System.out.println("Welcome to Roulette!");
        System.out.println("Odd numbers are RED, even numbers are BLACK.");
        boolean keepPlaying = true;

        while (keepPlaying) {
            System.out.println();
            System.out.println("Place your bet:");
            System.out.println("1. A single odd red number (1-35)");
            System.out.println("2. A single even black number (2-36)");
            System.out.println("3. Only red or only black");
            System.out.println("-1. Quit");
            int choice = in.nextInt();

            if (choice == -1) {
                System.out.println("Exiting Roulette. Thanks for playing!");
                keepPlaying = false;
                continue;
            }
            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Please pick 1, 2, 3, or -1.");
                continue;
            }

            int betValue = readBet(in, choice);

            System.out.println();
            int result = wheel.spinWithAnimation();
            System.out.println("Outcome is: " + result + " (" + Wheel.colorOf(result) + ")");

            if (didWin(choice, betValue, result)) {
                System.out.println("You win!");
                addWin();
            } else {
                System.out.println("You lose.");
            }
            System.out.println("Total wins: " + getWins());
        }
    }

    // keeps asking until the player enters a valid bet for their choice
    private int readBet(Scanner in, int choice) {
        while (true) {
            if (choice == 1) {
                System.out.println("Pick an odd number (1-35):");
                int n = in.nextInt();
                if (n >= 1 && n <= 35 && n % 2 == 1) {
                    return n;
                }
                System.out.println("That's not an odd number between 1 and 35.");
            } else if (choice == 2) {
                System.out.println("Pick an even number (2-36):");
                int n = in.nextInt();
                if (n >= 2 && n <= 36 && n % 2 == 0) {
                    return n;
                }
                System.out.println("That's not an even number between 2 and 36.");
            } else {
                System.out.println("Pick a color: 1 = RED, 2 = BLACK");
                int n = in.nextInt();
                if (n == 1 || n == 2) {
                    return n;
                }
                System.out.println("Please enter 1 or 2.");
            }
        }
    }

    private boolean didWin(int choice, int betValue, int result) {
        if (choice == 1 || choice == 2) {
            return result == betValue;
        }
        if (betValue == 1) {
            return Wheel.isRed(result);
        }
        return Wheel.isBlack(result);
    }
}
