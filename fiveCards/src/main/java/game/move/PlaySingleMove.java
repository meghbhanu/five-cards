package game.move;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import java.util.List;

public class PlaySingleMove implements Move {
    private final List<Card> cards;

    public PlaySingleMove(Card card) {
        this.cards = List.of(card);
    }

    @Override
    public boolean isValid(Hand hand) {
        return hand.isValidSingle(cards);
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
        return "Play single: " + cards.get(0);
    }
}
