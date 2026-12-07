package games.poker;

import cards.Card;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class PokerHandEvaluator {
    private static final List<String> RANKS = List.of(
        "2", "3", "4", "5", "6", "7", "8", "9", "10",
        "Jack", "Queen", "King", "Ace"
    );

    private PokerHandEvaluator() {}

    private static final int HIGH_CARD = 0;
    private static final int ONE_PAIR = 1;
    private static final int TWO_PAIR = 2;
    private static final int THREE_OF_A_KIND = 3;
    private static final int STRAIGHT = 4;
    private static final int FLUSH = 5;
    private static final int FULL_HOUSE = 6;
    private static final int FOUR_OF_A_KIND = 7;
    private static final int STRAIGHT_FLUSH = 8;

    private static final String[] CATEGORY_NAMES = {
        "High card", "One pair", "Two pair", "Three of a kind", "Straight",
        "Flush", "Full house", "Four of a kind", "Straight flush"
    };

    static final class Score implements Comparable<Score> {
        private final int category;
        private final List<Integer> ranks;

        private Score(int category, List<Integer> ranks) {
            this.category = category;
            this.ranks = ranks;
        }

        String categoryName() {
            return CATEGORY_NAMES[category];
        }

        @Override
        public int compareTo(Score other) {
            int comparison = Integer.compare(category, other.category);
            if (comparison != 0) {
                return comparison;
            }
            for (int i = 0; i < ranks.size(); i++) {
                comparison = Integer.compare(ranks.get(i), other.ranks.get(i));
                if (comparison != 0) {
                    return comparison;
                }
            }
            return 0;
        }
    }

    static Score bestHand(List<Card> privateCards, Card[] board) {
        if (privateCards.size() != 2 || board.length != 5) {
            throw new IllegalArgumentException("Hold'em requires two private cards and five board cards");
        }

        List<Card> seven = new ArrayList<>(privateCards);
        seven.addAll(Arrays.asList(board));
        Card[] five = new Card[5];
        Score best = null;

        // Leaving out each possible pair visits all 21 five-card choices.
        for (int first = 0; first < seven.size() - 1; first++) {
            for (int second = first + 1; second < seven.size(); second++) {
                int next = 0;
                for (int i = 0; i < seven.size(); i++) {
                    if (i != first && i != second) {
                        five[next++] = seven.get(i);
                    }
                }
                Score score = scoreFive(five);
                if (best == null || score.compareTo(best) > 0) {
                    best = score;
                }
            }
        }
        return best;
    }

    private static Score scoreFive(Card[] cards) {
        int[] counts = new int[15];
        boolean flush = true;
        String suit = cards[0].suit();
        for (Card card : cards) {
            counts[RANKS.indexOf(card.rank()) + 2]++;
            flush &= suit.equals(card.suit());
        }

        int four = 0;
        int three = 0;
        List<Integer> pairs = new ArrayList<>(2);
        List<Integer> singles = new ArrayList<>(5);
        for (int rank = 14; rank >= 2; rank--) {
            switch (counts[rank]) {
                case 4:
                    four = rank;
                    break;
                case 3:
                    three = rank;
                    break;
                case 2:
                    pairs.add(rank);
                    break;
                case 1:
                    singles.add(rank);
                    break;
            }
        }

        int straight = straightHigh(counts);
        if (flush && straight > 0) {
            return new Score(STRAIGHT_FLUSH, List.of(straight));
        }
        if (four > 0) {
            return new Score(FOUR_OF_A_KIND, List.of(four, singles.get(0)));
        }
        if (three > 0 && !pairs.isEmpty()) {
            return new Score(FULL_HOUSE, List.of(three, pairs.get(0)));
        }
        if (flush) {
            return new Score(FLUSH, List.copyOf(singles));
        }
        if (straight > 0) {
            return new Score(STRAIGHT, List.of(straight));
        }
        if (three > 0) {
            return new Score(THREE_OF_A_KIND, List.of(three, singles.get(0), singles.get(1)));
        }
        if (pairs.size() == 2) {
            return new Score(TWO_PAIR, List.of(pairs.get(0), pairs.get(1), singles.get(0)));
        }
        if (pairs.size() == 1) {
            return new Score(ONE_PAIR, List.of(pairs.get(0), singles.get(0), singles.get(1), singles.get(2)));
        }
        return new Score(HIGH_CARD, List.copyOf(singles));
    }

    private static int straightHigh(int[] counts) {
        int consecutive = 0;
        for (int rank = 14; rank >= 2; rank--) {
            consecutive = counts[rank] > 0 ? consecutive + 1 : 0;
            if (consecutive == 5) {
                return rank + 4;
            }
        }

        // Ace plays low only in A-2-3-4-5.
        if (counts[14] > 0 && counts[2] > 0 && counts[3] > 0
                && counts[4] > 0 && counts[5] > 0) {
            return 5;
        }
        return 0;
    }
}