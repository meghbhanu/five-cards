package game.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Hand implements Iterable<Card> {
    private final List<Card> cards;

    public Hand() {
        this.cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        if( card == null ) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        cards.add(card);
    }

    public void removeCards(List<Card> toRemove) {
        if(!cards.containsAll(toRemove)) {
            throw new IllegalArgumentException("Hand does not contain all specified cards");
        }
        cards.removeAll(toRemove);
    }

    public int getScore() {
        return cards.stream().mapToInt(Card::getScore).sum();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int size() {
        return cards.size();
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(cards);
    }

    @Override
    public Iterator<Card> iterator() {
        return cards.iterator();
    }

    public boolean isValidSingle(List<Card> move) {
        return move.size() == 1 && cards.containsAll(move);
    }

    public boolean isValidTwins(List<Card> move) {
        if (move.size() != 2) return false;
        if (!cards.containsAll(move)) return false;
        Card first = move.get(0);
        Card second = move.get(1);
        return first.getValue() == second.getValue();
    }

    public boolean isValidSequence(List<Card> move) {
        if (move.size() < 3) return false;
        if (!cards.containsAll(move)) return false;

        Suit suit = move.get(0).getSuit();
        boolean sameSuit = move.stream().allMatch(c -> c.getSuit() == suit);
        if (!sameSuit) return false;

        List<Card> sorted = move.stream()
                .sorted((a, b) -> a.getRank() - b.getRank())
                .collect(Collectors.toList());

        for (int i = 1; i < sorted.size(); i++) {
            if (sorted.get(i).getRank() != sorted.get(i - 1).getRank() + 1) {
                return false;
            }
        }
        return true;
    }

    public boolean isValidMove(List<Card> move) {
        return isValidSingle(move) || isValidTwins(move) || isValidSequence(move);
    }

    @Override
    public String toString() {
        return cards.stream()
                .map(Card::toString)
                .collect(Collectors.joining(", ", "[", "]"));
    }
}