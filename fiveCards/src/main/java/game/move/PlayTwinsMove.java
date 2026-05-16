package game.move;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import java.util.List;

public class PlayTwinsMove implements Move {
    private final List<Card> cards;

    public PlayTwinsMove(Card first, Card second) {
        this.cards = List.of(first, second);
    }

    @Override
    public boolean isValid(Hand hand) {
        return hand.isValidTwins(cards);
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
        return "Play twins: " + cards.get(0).getValue() + "(" + 
        cards.get(0).getSuit() + " & " + cards.get(1).getSuit() + ")";
    }
    
}
