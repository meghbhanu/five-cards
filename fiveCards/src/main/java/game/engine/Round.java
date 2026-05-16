package game.engine;

import game.model.Card;
import game.model.Deck;
import game.model.DiscardPile;
import game.move.DeclareMove;
import game.move.Move;
import game.player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Round {
    private final List<Player> players;
    private final Deck deck;
    private final DiscardPile discardPile;
    private final ScoringEngine scoringEngine;

    private Player declarer;
    private boolean roundOver;
    private int currentPlayerIndex;

    public Round(List<Player> players, Deck deck, DiscardPile discardPile, ScoringEngine scoringEngine) {
        this.players = new ArrayList<>(players);
        this.deck = deck;
        this.discardPile = discardPile;
        this.scoringEngine = scoringEngine;
        this.roundOver = false;
        this.currentPlayerIndex = 0;
    }

    public void start() {
        // Initial deal
        deck.reset();
        for( int i = 0; i < 5; i++) {
            for (Player player : players) {
                player.receiveCard(deck.deal());
            }
        }
        Card topCard = deck.deal();
        discardPile.addCards(List.of(topCard));
        System.out.println("Round started. Players have been dealt their cards.");
    }

    public void playTurn() {
        if(roundOver) return;

        Player current = players.get(currentPlayerIndex);
        System.out.println("\n---- " + current.getName() + "'s turn ----");
        System.out.println("Current hand: " + current.getHandScore());

        if (scoringEngine.canDeclare(current) && current.wantsToDeclare()) {
            declarer = current;
            roundOver = true;
            System.out.println(current.getName() + " has declared!");
            return;
        }

        Move move = current.selectMove(discardPile);

        if (move instanceof DeclareMove) {
            if (!scoringEngine.canDeclare(current)) {
                throw new IllegalStateException(current.getName() + " cannot declare with hand score " + current.getHandScore());
            }
            declarer = current;
            roundOver = true;
            System.out.println(current.getName() + " has declared!");
            return;
        }

        if(!discardPile.isEmpty() && current.wantsDiscardPileCard(discardPile)) {
            Card taken = current.chooseDiscardPileCard(discardPile);
            current.receiveCard(taken);
            System.out.println(current.getName() + " took from discard pile: " + taken);
        } else if(!deck.isEmpty()) {
            Card drawn = deck.deal();
            current.receiveCard(drawn);
            System.out.println(current.getName() + " drew a card from the deck.");
        } else {
            System.out.println("Deck is empty, no card drawn.");
        }

        current.playMove(move, discardPile);
        System.out.println(current.getName() + " played: " + move.describe());

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public void finalizeScores() {
        if(!roundOver) {
            throw new IllegalStateException("Round is not over yet. Cannot finalize scores.");
        }
        Map<Player, Integer> scores = scoringEngine.calculateScores(declarer, players);

        scores.forEach((player, points) -> {
            player.addToTotalScore(points);
            System.out.println(player.getName() + " scores " + points + " points");
        });

        players.forEach(Player::resetHand);
    }

    public boolean isOver()        { return roundOver; }
    public Player getDeclarer()    { return declarer; }
    public List<Player> getPlayers() { return List.copyOf(players); }
}
