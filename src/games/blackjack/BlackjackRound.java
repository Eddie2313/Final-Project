
package games.blackjack;

import cards.Card;
import cards.Deck;

public class BlackjackRound {

    private static final int DEALER_STAND = 17;

    private final Deck deck;
    private final BlackjackHand playerHand;
    private final BlackjackHand dealerHand;

    private boolean finished;
    private String result;

    // create and start a new round.
    public BlackjackRound() {
        deck = new Deck();
        playerHand = new BlackjackHand();
        dealerHand = new BlackjackHand();

        finished = false;
        result = "";

        deck.shuffle();

        dealCard(playerHand, true);
        dealCard(dealerHand, true);
        dealCard(playerHand, true);
        dealCard(dealerHand, false);

        // check for an initial Blackjack
        if (playerHand.getTotal() == 21 ||
            dealerHand.getTotal() == 21) {
            revealDealerCards();
            determineResult();
        }
    }

    // draws a card and adds it to the hand
    private void dealCard(BlackjackHand hand, boolean faceUp) {
        Card card = deck.drawCard().orElseThrow();

        card.setFaceUp(faceUp);
        hand.add(card);
    }

    // draws another card for player
    public void hit() {
        if (finished) {
            return;
        }

        dealCard(playerHand, true);

        if (playerHand.isBust()) {
            revealDealerCards();
            determineResult();
        } else if (playerHand.getTotal() == 21) {
            stand();
        }
    }

    // ends player's turn and lets the dealer play
    public void stand() {
        if (finished) {
            return;
        }

        revealDealerCards();

        while (dealerHand.getTotal() < DEALER_STAND) {
            dealCard(dealerHand, true);
        }

        determineResult();
    }

    // reveal all of the dealer's cards
    private void revealDealerCards() {
        for (Card card : dealerHand.cards()) {
            card.setFaceUp(true);
        }
    }

    // determines the winner of the round
    private void determineResult() {
        int playerTotal = playerHand.getTotal();
        int dealerTotal = dealerHand.getTotal();

        if (playerHand.isBust()) {
            result = "Loss";
        } else if (dealerHand.isBust()) {
            result = "Win";
        } else if (playerTotal > dealerTotal) {
            result = "Win";
        } else if (playerTotal < dealerTotal) {
            result = "Loss";
        } else {
            result = "Tie";
        }

        finished = true;
    }

    public String getPlayerCards() {
        return playerHand.cards().toString();
    }

    public String getDealerCards() {
        return dealerHand.cards().toString();
    }

    public int getPlayerTotal() {
        return playerHand.getTotal();
    }

    public int getDealerTotal() {
        BlackjackHand visibleHand = new BlackjackHand();

        for (Card card : dealerHand.cards()) {
            if (card.isFaceUp()) {
                visibleHand.add(card);
            }
        }

        return visibleHand.getTotal();
    }

    public boolean isFinished() {
        return finished;
    }

    public String getResult() {
        return result;
    }
}
