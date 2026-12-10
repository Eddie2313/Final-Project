package lobby;
import java.util.Scanner;
import games.blackjack.Blackjack;
import games.memorymatch.memoryMatch;
import games.roulette.Roulette;
import games.poker.Poker;

public class lobby {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean keepPlaying = true;
        while (keepPlaying) {
            System.out.println("Welcome to the Game Lobby!");
            System.out.println("\nPlease select a game to play:");
            System.out.println("1. Blackjack");
            System.out.println("2. Memory Match");
            System.out.println("3. Poker");
            System.out.println("4. Roulette");
            System.out.println("5. Exit");
            System.out.print("\nEnter choice: ");
            int choice = in.nextInt();
            System.out.println();
            System.out.println();
            switch (choice) {
                case 1:
                    in.nextLine();
                    Blackjack blackjackGame = new Blackjack();
                    blackjackGame.play(in);
                    break;
                case 2:
                    memoryMatch memoryMatchGame = new memoryMatch();
                    memoryMatchGame.play(in);
                    break;
                case 3:
                    Poker pokerGame = new Poker();
                    pokerGame.play(in);
                    break;
                case 4:
                    Roulette roulette = new Roulette();
                    roulette.play(in);
                    break;
                case 5:
                    System.out.println("Exiting the Game Lobby. Goodbye!");
                    keepPlaying = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
            System.out.println();
            System.out.println();
            System.out.println("Returning to the Game Lobby...");
            System.out.println();
            System.out.println();
        }
        in.close();
    }
}
