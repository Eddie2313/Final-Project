package games.blackjack;

import cards.Card;
import cards.Hand;

public class BlackjackHand extends Hand {

    private static final int BLACKJACK_LIMIT = 21;

    // returns the value of an individual card
    private static int getCardValue(Card card) {
        String rank = card.rank();

        switch (rank) {
            case "Ace":
                return 11;

            case "Jack":
            case "Queen":
            case "King":
                return 10;

            default:
                return Integer.parseInt(rank);
        }
    }

    // calculate total value of hand
    public int getTotal() {
        int total = 0;
        int aces = 0;

        for (Card card : cards()) {
            total += getCardValue(card);

            if (card.rank().equals("Ace")) {
                aces++;
            }
        }

        // change aces value from 11 to 1 if over 21
        while (total > BLACKJACK_LIMIT && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    // check if hand total is over 21 to bust
    public boolean isBust() {
        return getTotal() > BLACKJACK_LIMIT;
    }
}
