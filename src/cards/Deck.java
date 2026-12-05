package cards;

import java.util.Collections;

public class Deck extends CardCollection {
	
	
	public Deck(String[] cardValues) {	// Constructor to default cards being face-down
        this(cardValues, false);
    }
    
    public Deck(String[] cardValues, boolean faceUp) {	// Constructor with explicit faceUp parameter
        if (cardValues == null) {
			throw new IllegalArgumentException(
				"Card value array cannot be null"
			);
		}
        
        if (cardValues.length == 0) {
			throw new IllegalArgumentException(
				"Card value array cannot be empty"
			);
		}
        
        for (String cardValue : cardValues) {
            cards.add(new Card(cardValue, faceUp));
        }
    }

	public void shuffle() {
        Collections.shuffle(this.cards);
    }
}