package cards;

import java.util.Optional;

public class Deck extends CardCollection {
    // Creates a standard 52-card deck, face down and in order.
    public Deck() {
        for (String suit : Card.SUITS) {
            for (String rank : Card.RANKS) {
                add(new Card(rank, suit, false));
            }
        }
    }

    public Deck(String[] cardValues) {
        this(cardValues, false);
    }

    public Deck(String[] cardValues, boolean faceUp) {
        if (cardValues == null || cardValues.length == 0) {
            throw new IllegalArgumentException("Card values must be non-null and non-empty");
        }
        for (String value : cardValues) {
            add(new Card(value, faceUp));
        }
    }

    public void shuffle() {
        shuffleCards();
    }

    public Optional<Card> drawCard() {
        return removeLastCard();
    }
}
