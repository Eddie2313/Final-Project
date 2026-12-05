package games.memorymatch;

import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;

class gridBoard {
    public gridBoard() { }
    public void start(int rows, int cols) {
        System.out.println();
        System.out.println();
        int matchNum = rows * cols / 2;
        ArrayList<Character> cardList = new ArrayList<>();
        cardList.add('A');
        cardList.add('A');
        for (int i = 1; i < matchNum && i < 9; i++) {
            cardList.add((char) (Character.forDigit(i + 1, 10)));
            cardList.add((char) (Character.forDigit(i + 1, 10)));
        }
        if (matchNum >= 9) {
            cardList.add('9');
            cardList.add('9');
        }
        if (matchNum >= 10) {
            cardList.add('X');
            cardList.add('X');
        }
        if (matchNum >= 11) {
            cardList.add('J');
            cardList.add('J');
        }
        if (matchNum >= 12) {
            cardList.add('Q');
            cardList.add('Q');
        }
        if (matchNum == 13) {
            cardList.add('K');
            cardList.add('K');
        }
        Collections.shuffle(cardList);
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = cardList.get(i * cols + j);
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
        System.out.println("3");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("2");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("1");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
        System.out.println();
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Time's up!");
    }
}

public class memoryMatch {
    public static void main(String[] args) {
        System.out.println();
        System.out.println();
        System.out.println("Welcome to Memory Match! Enter the amount of cards you want to play with.");
        System.out.println("A random grid will be generated, and you will have 3 seconds to memorize the cards before they are hidden.");
        System.out.println("You will then be prompted to enter the coordinates of the cards you want to flip over.");
        System.out.println("Best of luck!");
        System.out.println("Choose the amount of cards (even number between 4 and 26):");
        Scanner scanner = new Scanner(System.in);
        int numCards = scanner.nextInt();
        if (numCards < 4 || numCards > 26 || numCards % 2 != 0) {
            System.out.println("Please choose an even number between 4 and 26! Exit and try again.");
            scanner.close();
            return;
        }
        scanner.close();
        gridBoard board = new gridBoard();
        if (numCards % 4 == 0 && 4 <= numCards / 4) {
            board.start(4, numCards / 4);
        } else if (numCards % 3 == 0 && 3 <= numCards / 3) {
            board.start(3, numCards / 3);
        } else {
            board.start(2, numCards / 2);
        }
        int score = 0;
        do {
            //game logic
        } while (score < numCards / 2);
    }
}