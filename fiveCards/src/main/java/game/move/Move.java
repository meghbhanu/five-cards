package game.move;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import java.util.List;

public interface Move {
    boolean isValid(Hand hand);

    void execute(Hand hand, DiscardPile discardPile);

    List<Card> getCards();

    String describe();
}
