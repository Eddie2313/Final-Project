package games.memorymatch;

import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;

class gridBoard {
    public gridBoard() { }
    public char[][] start(int rows, int cols) {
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
        return grid;
    }
}

class gridPrinter {
    public gridPrinter() { }
    public void printGrid(char[][] grid, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class memoryMatch {
    public static void main(String[] args) {
        System.out.println("Welcome to Memory Match!");
        boolean keepOnKeepingOn = true;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println();
            System.out.println();
            System.out.println("Enter the amount of cards you want to play with.");
            System.out.println("A random grid will be generated, and you will have 3 seconds to memorize the cards before they are hidden.");
            System.out.println("You will then be prompted to enter the coordinates of the cards you want to flip over.");
            System.out.println("Best of luck!");
            System.out.println("Choose the amount of cards (even number between 4 and 26), or 0 to quit:");
            int numCards = scanner.nextInt();
            if (numCards == 0) {
                System.out.println("Ba-bye!");
                keepOnKeepingOn = false;
                continue;
            } else if (numCards < 4 || numCards > 26 || numCards % 2 != 0) {
                System.out.println("Please choose an even number between 4 and 26! Exit and try again.");
                continue;
            }
            gridBoard board = new gridBoard();
            int rows, cols;
            char[][] grid;
            if (numCards % 4 == 0 && 4 <= numCards / 4) {
                grid = board.start(4, numCards / 4);
                rows = 4;
                cols = numCards / 4;
            } else if (numCards % 3 == 0 && 3 <= numCards / 3) {
                grid = board.start(3, numCards / 3);
                rows = 3;
                cols = numCards / 3;
            } else {
                grid = board.start(2, numCards / 2);
                rows = 2;
                cols = numCards / 2;
            }
            gridPrinter printer = new gridPrinter();
            printer.printGrid(grid, rows, cols);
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
            System.out.println();
            System.out.println();
            int score = 0;
            int attempts = 0;
            char[][] blankGrid = new char[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    blankGrid[i][j] = '*';
                }
            }
            do {
                System.out.println("Attempt " + (attempts + 1) + ":");
                System.out.println("Current score: " + score + " / " + (numCards / 2));
                System.out.println();
                System.out.println();
                printer.printGrid(blankGrid, rows, cols);
                System.out.println();
                System.out.println();
                System.out.println("Row of first card (1-" + rows + "):");
                int x1 = scanner.nextInt() - 1;
                if (x1 < 0 || x1 >= rows) {
                    System.out.println("Invalid row. Please enter a number between 1 and " + rows + ".");
                    System.out.println();
                    System.out.println();
                    continue;
                }
                System.out.println();
                System.out.println("Column of first card (1-" + cols + "):");
                int y1 = scanner.nextInt() - 1;
                if (y1 < 0 || y1 >= cols) {
                    System.out.println("Invalid column. Please enter a number between 1 and " + cols + ".");
                    System.out.println();
                    System.out.println();
                    continue;
                }
                blankGrid[x1][y1] = grid[x1][y1];
                System.out.println();
                System.out.println();
                printer.printGrid(blankGrid, rows, cols);
                System.out.println();
                System.out.println();
                System.out.println("Row of second card (1-" + rows + "):");
                int x2 = scanner.nextInt() - 1;
                if (x2 < 0 || x2 >= rows) {
                    System.out.println("Invalid row. Please enter a number between 1 and " + rows + ".");
                    System.out.println();
                    System.out.println();
                    continue;
                }
                System.out.println();
                System.out.println("Column of second card (1-" + cols + "):");
                int y2 = scanner.nextInt() - 1;
                if (y2 < 0 || y2 >= cols) {
                    System.out.println("Invalid column. Please enter a number between 1 and " + cols + ".");
                    System.out.println();
                    System.out.println();
                    continue;
                }
                blankGrid[x2][y2] = grid[x2][y2];
                System.out.println();
                System.out.println();
                printer.printGrid(blankGrid, rows, cols);
                System.out.println();
                System.out.println();
                if (grid[x1][y1] == grid[x2][y2]) {
                    System.out.println("You found a match!");
                    score++;
                } else {
                    System.out.println("Not a match.");
                    blankGrid[x1][y1] = '*';
                blankGrid[x2][y2] = '*';
                }
                attempts++;
            } while (score < numCards / 2);
            System.out.println("You win! It took you " + attempts + " attempts to find all matches.");
            if (attempts == numCards / 2) {
            System.out.println("Perfect score!");
            }
        } while (keepOnKeepingOn == true);
        scanner.close();
    }
}