package game.model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Optional;

public class DiscardPile {
    private final Deque<List<Card>> pile;

    public DiscardPile() {
        pile = new ArrayDeque<>();
    }

    public void addCards(List<Card> cards) {
        if( cards == null || cards.isEmpty() ) {
            throw new IllegalArgumentException("Cannot add null or empty list of cards");
        }
        pile.push(new ArrayList<>(cards));
    }

    public List<Card> takeTopCards() {
        if( pile.isEmpty() ) {
            throw new IllegalStateException("Cannot take cards from an empty discard pile");
        }
        return pile.pop();
    }

    public Card takeTopCard(int index) {
        if( pile.isEmpty() ) {
            throw new IllegalStateException("Cannot take a card from an empty discard pile");
        }
        List<Card> topCards = pile.peek();
        if( index < 0 || index >= topCards.size() ) {
            throw new IllegalArgumentException("Invalid discard pile index: " + index);
        }
        Card card = topCards.remove(index);
        if( topCards.isEmpty() ) {
            pile.pop();
        }
        return card;
    }

    public Optional<List<Card>> peekTopCards() {
        if( pile.isEmpty() ) {
            return Optional.empty();
        }        
        return Optional.of(pile.peek());
    }

    public boolean isEmpty() {
        return pile.isEmpty();
    }

    public void clear() {
        pile.clear();
    }
}