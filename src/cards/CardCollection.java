package cards;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/*
The purpose of this class is to have an
ArrayList (bascially a C++ std::vector)
that only exposes certain methods.
*/
abstract class CardCollection {
    private final List<Card> cards = new ArrayList<>();

    public final void add(Card card) {
        cards.add(Objects.requireNonNull(card, "card"));
    }

    public boolean remove(Card card) {
        return cards.remove(card);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public void clear() {
        cards.clear();
    }

    /** Returns a read-only snapshot of the collection, with the original cards. */
    public List<Card> cards() {
        return List.copyOf(cards);
    }

    protected final void shuffleCards() {
        Collections.shuffle(cards);
    }

    protected final Optional<Card> removeLastCard() {
        if (cards.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(cards.remove(cards.size() - 1));
    }
}
