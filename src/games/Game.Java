package games;

import java.util.Scanner;


public abstract class Game {

    private String name;
    private int wins;

    public Game(String name) {
        this.name = name;
        this.wins = 0;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

 
    protected void addWin() {
        wins = wins + 1;
    }

    public abstract void play(Scanner in);
}
