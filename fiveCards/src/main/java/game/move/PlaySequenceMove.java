package game.move;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import java.util.List;
import java.util.stream.Collectors;

public class PlaySequenceMove implements Move {
    private final List<Card> cards;

    public PlaySequenceMove(List<Card> cards) {
        if( cards == null || cards.size() < 3 ) {
            throw new IllegalArgumentException("PlaySequenceMove requires at least 3 cards");
        }
        this.cards = List.copyOf(cards);
    }

    @Override
    public boolean isValid(Hand hand) {
        return hand.isValidSequence(cards);
    }

    @Override
    public void execute(Hand hand, DiscardPile discardPile) {
        if( !isValid(hand)) {
            throw new IllegalStateException("Invalid move: " + describe());
        }

        hand.removeCards(cards);
        discardPile.addCards(cards);
    }

    @Override
    public List<Card> getCards() {
        return cards;
    }

    @Override
    public String describe() {
        return "Play sequence: " + cards.stream()
                .map(Card::toString)
                .collect(Collectors.joining(" -> "));
    }
}
