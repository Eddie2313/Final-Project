package cards;

import java.util.ArrayList;

/*
The purpose of this class is to allow Deck and Hand
to have an ArrayList (bascially a C++ std::vector)
that only exposes certain methods. For example, a
player wouldn't be able to pick a card out of the
middle of the deck, so get() is left out.
*/
abstract class CardCollection {
	protected final ArrayList<Card> cards = new ArrayList<>();

	public void add(Card card) {
		this.cards.add(card);
	}

	public boolean remove(Card card) {
		return this.cards.remove(card);
	}

	public int size() {
		return this.cards.size();
	}

	public boolean isEmpty() {
		return this.cards.isEmpty();
	}

	public void clear() {
		this.cards.clear();
	}
}