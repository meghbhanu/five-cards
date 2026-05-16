package game.player;

import game.model.*;
import game.move.*;
import java.util.*;

public class BotPlayer extends Player {
    public BotPlayer(String name) {
        super(name);
    }

    @Override
    public Move selectMove(DiscardPile discardPile) {
        // Simple strategy: try to play the highest scoring valid move
        List<Move> possibleMoves = new ArrayList<>();
        
        // Check for valid single card moves
        for( Card card : hand.getCards() ) {
            Move singleMove = new PlaySingleMove(card);
            if( singleMove.isValid(hand) ) {
                possibleMoves.add(singleMove);
            }
        }

        // Check for valid twins moves
        List<Card> cards = hand.getCards();
        for( int i = 0; i < cards.size(); i++ ) {
            for( int j = i + 1; j < cards.size(); j++ ) {
                Move twinsMove = new PlayTwinsMove(cards.get(i), cards.get(j));
                if( twinsMove.isValid(hand) ) {
                    possibleMoves.add(twinsMove);
                }
            }
        }

        // Check for valid sequence moves (triples)
        for( int i = 0; i < cards.size(); i++ ) {
            for( int j = i + 1; j < cards.size(); j++ ) {
                for( int k = j + 1; k < cards.size(); k++ ) {
                    Move sequenceMove = new PlaySequenceMove(List.of(cards.get(i), cards.get(j), cards.get(k)));
                    if( sequenceMove.isValid(hand) ) {
                        possibleMoves.add(sequenceMove);
                    }
                }
            }
        }

        // If no valid moves, return null (or could implement a discard move)
        if( possibleMoves.isEmpty() ) {
            return null;
        }

        // Select the move with the highest score
        return possibleMoves.stream()
            .max(Comparator.comparingInt(move -> move.getCards().stream().mapToInt(Card::getScore).sum()))
            .orElse(null);
    }

    @Override
    public boolean wantsDiscardPileCard(DiscardPile discardPile) {
        if( discardPile.isEmpty() ) {
            return false;
        }

        Optional<List<Card>> top = discardPile.peekTopCards();
        int myHighest = hand.getCards().stream().mapToInt(Card::getScore).max().orElse(0);
        int topHighest = top.get().stream().mapToInt(Card::getScore).max().orElse(0);
        return topHighest < myHighest;
    }

    @Override
    public Card chooseDiscardPileCard(DiscardPile discardPile) {
        List<Card> topCards = discardPile.peekTopCards()
            .orElseThrow(() -> new IllegalStateException("Discard pile is empty"));

        int bestIndex = 0;
        int bestScore = Integer.MAX_VALUE;
        for (int i = 0; i < topCards.size(); i++) {
            int score = topCards.get(i).getScore();
            if (score < bestScore) {
                bestScore = score;
                bestIndex = i;
            }
        }
        return discardPile.takeTopCard(bestIndex);
    }

    @Override
    public boolean wantsToDeclare() {
        // Simple strategy: declare if score is below a certain threshold
        return hand.getScore() < 15;
    }
}
