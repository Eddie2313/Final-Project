package cards;

import java.util.List;

public class Card {
    static final List<String> RANKS = List.of(
        "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"
    );
    static final List<String> SUITS = List.of(
        "Clubs", "Diamonds", "Hearts", "Spades"
    );

    private final String rank;
    private final String suit;
    private boolean faceUp;

    public Card(String rank, String suit) {
        this(rank, suit, true);
    }

    public Card(String rank, String suit, boolean faceUp) {
        if (rank == null || !RANKS.contains(rank)) {
            throw new IllegalArgumentException("Invalid rank: " + rank);
        }
        if (suit == null || !SUITS.contains(suit)) {
            throw new IllegalArgumentException("Invalid suit: " + suit);
        }
        this.rank = rank;
        this.suit = suit;
        this.faceUp = faceUp;
    }

    /** Creates a custom card with a value and no suit. */
    public Card(String value, boolean faceUp) {
        if (value == null) {
            throw new IllegalArgumentException("Card value cannot be null");
        }
        this.rank = value;
        this.suit = null;
        this.faceUp = faceUp;
    }

    public Card(String value) {
        this(value, true);
    }

    public String rank() {
        return rank;
    }

    /** Returns the suit, or null for custom cards. */
    public String suit() {
        return suit;
    }

    /** Returns the rank or custom value. */
    public String value() {
        return rank;
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    public void setFaceUp(boolean faceUp) {
        this.faceUp = faceUp;
    }

    public void flip() {
        setFaceUp(!faceUp);
    }

    /** Compares ranks or custom values, ignoring suits and visibility. */
    public boolean matches(Card other) {
        return other != null && rank.equals(other.rank);
    }

    @Override
    public String toString() {
        if (!faceUp) {
            return "Hidden";
        }
        return suit == null ? rank : rank + " of " + suit;
    }
}