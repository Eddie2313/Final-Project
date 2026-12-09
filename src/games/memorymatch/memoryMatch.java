package games.memorymatch;

import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;
import games.Game;

class gridBoard {
    public gridBoard() { }

    public char[][] createGrid(int rows, int cols) {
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

    public char[][] createBlankGrid(char[][] grid, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = '*';
                }
            }
        return grid;
    }
}

class Printer {
    public Printer() { }

    public void printIntro() {
        System.out.println();
        System.out.println();
        System.out.println("Enter the amount of cards you want to play with.");
        System.out.println("A random grid will be generated, and you will have 3 seconds to memorize the cards before they are hidden.");
        System.out.println("You will then be prompted to enter the coordinates of the cards you want to flip over.");
        System.out.println("Best of luck!");
        System.out.println("Choose the amount of cards (even number between 4 and 26), or -1 at any time to quit:");
    }

    public void exitMessage() {
        System.out.println();
        System.out.println();
        System.out.println("Exiting Memory Match. Good game!");
    }

    public void printGrid(char[][] grid, int rows, int cols) {
        System.out.println();
        System.out.println();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
    }

    public void printCountdown() {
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
    }

    public void invalidRow(int rows) {
        System.out.println("Invalid row. Please enter a number between 1 and " + rows + ", or -1 to quit.");
    }

    public void invalidCol(int cols) {
        System.out.println("Invalid column. Please enter a number between 1 and " + cols + ", or -1 to quit.");
    }

    public void invalidCard() {
        System.out.println("Card already revealed. Please select a different card.");
    }
}

public class memoryMatch extends Game {
    public memoryMatch() {
        super("Memory Match");
    }

    public void play(Scanner in) {
        System.out.println("Welcome to Memory Match!");
        boolean keepOnKeepingOn = true;
        do {
            Printer printer = new Printer();
            printer.printIntro();
            int numCards = in.nextInt();
            if (numCards == -1) {
                printer.exitMessage();
                keepOnKeepingOn = false;
                continue;
            } else if (numCards < 4 || numCards > 26 || numCards % 2 != 0) {
                System.out.println("Please choose an even number between 4 and 26! Rebooting...");
                continue;
            }
            gridBoard board = new gridBoard();
            int rows, cols;
            char[][] grid;
            if (numCards % 4 == 0 && 4 <= numCards / 4) {
                grid = board.createGrid(4, numCards / 4);
                rows = 4;
                cols = numCards / 4;
            } else if (numCards % 3 == 0 && 3 <= numCards / 3) {
                grid = board.createGrid(3, numCards / 3);
                rows = 3;
                cols = numCards / 3;
            } else {
                grid = board.createGrid(2, numCards / 2);
                rows = 2;
                cols = numCards / 2;
            }
            printer.printGrid(grid, rows, cols);
            printer.printCountdown();
            int score = 0;
            int attempts = 0;
            char[][] blankGrid = new char[rows][cols];
            board.createBlankGrid(blankGrid, rows, cols);
            do {
                System.out.println("Attempt " + (attempts + 1) + ":");
                System.out.println("Current score: " + score + " / " + (numCards / 2));
                printer.printGrid(blankGrid, rows, cols);
                int x1 = -1, y1 = -1, x2 = -1, y2 = -1;
                boolean validInput = false;
                while (!validInput) {
                    System.out.println("Row of first card (1-" + rows + "):");
                    x1 = in.nextInt() - 1;
                    if (x1 == -2) {
                        printer.exitMessage();
                        keepOnKeepingOn = false;
                        return;
                    } else if (x1 < 0 || x1 >= rows) {
                        printer.invalidRow(rows);
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    System.out.println();
                    System.out.println("Column of first card (1-" + cols + "):");
                    y1 = in.nextInt() - 1;
                    if (y1 < 0 || y1 >= cols) {
                        printer.invalidCol(cols);
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    if (blankGrid[x1][y1] != '*') {
                        printer.invalidCard();
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    validInput = true;
                }
                blankGrid[x1][y1] = grid[x1][y1];
                printer.printGrid(blankGrid, rows, cols);
                validInput = false;
                while (!validInput) {
                    System.out.println("Row of second card (1-" + rows + "):");
                    x2 = in.nextInt() - 1;
                    if (x2 < 0 || x2 >= rows) {
                        printer.invalidRow(rows);
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    System.out.println();
                    System.out.println("Column of second card (1-" + cols + "):");
                    y2 = in.nextInt() - 1;
                    if (y2 < 0 || y2 >= cols) {
                        printer.invalidCol(cols);
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    if (blankGrid[x2][y2] != '*') {
                        printer.invalidCard();
                        printer.printGrid(blankGrid, rows, cols);
                        continue;
                    }
                    validInput = true;
                }
                blankGrid[x2][y2] = grid[x2][y2];
                printer.printGrid(blankGrid, rows, cols);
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
            addWin();
            System.out.println("You win! It took you " + attempts + " attempts to find all matches.");
            if (attempts == numCards / 2) {
            System.out.println("Perfect score!");
            }
        } while (keepOnKeepingOn == true);
    }
}
