package cards;

public class Card {
    private final String value;
    private boolean isFaceUp;

    public Card(String value, boolean faceUp)
    {
        if (value == null) { throw new IllegalArgumentException("Card value cannot be null"); }
        
        this.value = value;
        this.isFaceUp = faceUp;
    }
    
    public Card(String value)
    {
        if (value == null) { throw new IllegalArgumentException("Card value cannot be null"); }
        
        this.value = value;
        this.isFaceUp = true;
    }

    public String value() {
		return this.value;
	}

    public boolean isFaceUp() {
        return this.isFaceUp;
    }

    public void flip() {
        this.isFaceUp = !this.isFaceUp();
    }
    
    public boolean matches(Card other) {
        return this.value.equals(other.value);
    }
    
    @Override
    public String toString() {
		return (this.isFaceUp ? this.value : "Hidden");
    }
}