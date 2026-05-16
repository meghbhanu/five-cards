package game.player;

import game.model.Card;
import game.model.DiscardPile;
import game.model.Hand;
import game.move.Move;

public abstract class Player {
    private final String name;
    protected Hand hand;
    private int totalScore;

    public Player(String name) {
        if( name == null || name.isBlank() ) {
            throw new IllegalArgumentException("Player name cannot be null or blank");
        }
        this.name = name;
        this.hand = new Hand();
        this.totalScore = 0;
    }

    public abstract Move selectMove(DiscardPile discardPile);

    public abstract boolean wantsDiscardPileCard(DiscardPile discardPile);

    public abstract Card chooseDiscardPileCard(DiscardPile discardPile);

    public abstract boolean wantsToDeclare();

    public void receiveCard(Card card) {
        if( card == null ) {
            throw new IllegalArgumentException("Cannot receive null card");
        }
        hand.addCard(card);
    }

    public void playMove(Move move, DiscardPile discardPile) {
        if( !move.isValid(hand) ) {
            throw new IllegalArgumentException(name + " attempted an invalid move: " + move.describe());
        }
        move.execute(hand, discardPile);
    }

    public int getHandScore() {
        return hand.getScore();
    }

    public void addToTotalScore(int points) {
        this.totalScore += points;
    }

    public void resetHand() {
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public Hand getHand() {
        return hand;
    }

    public String toString() {
        return name + " (Score: " + totalScore + ", Hand: " + hand.getScore() + ")";
    }
}
