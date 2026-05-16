package game.move;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import java.util.List;

public class DeclareMove implements Move {
    @Override
    public boolean isValid(Hand hand) {
        return true; // Always valid, but Round will check canDeclare
    }

    @Override
    public void execute(Hand hand, DiscardPile discardPile) {
        // Declare doesn't change hand or discard pile
    }

    @Override
    public List<Card> getCards() {
        return List.of(); // No cards involved
    }

    @Override
    public String describe() {
        return "Declare";
    }
}