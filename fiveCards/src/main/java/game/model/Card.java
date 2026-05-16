package game.model;

import java.util.Objects;

public final class Card {
    private final Suit suit;
    private final Value value;

    private Card(Suit suit, Value value) {
        this.suit = suit;
        this.value = value;
    }

    public Suit getSuit() {
        return suit;
    }

    public Value getValue() {
        return value;
    }

    public int getScore() {
        return value.getScore();
    }

    public int getRank() {
        return value.getRank();
    }

    public static Card of(Suit suit, Value value) {
        return new Card(suit, value);
    }

    @Override
    public String toString() {
        return value.name() + " of " + suit.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Card)) return false;
        Card other = (Card) o;
        return suit == other.suit && value == other.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suit, value);
    }

}
