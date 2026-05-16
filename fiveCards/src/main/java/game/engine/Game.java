package game.engine;

import game.model.Deck;
import game.model.DiscardPile;
import game.player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Game {
    
    private final List<Player> players; 
    private final ScoringEngine scoringEngine;
    private final int targetScore;

    private GameState state;
    private int currentRound;
    private Round activeRound;

    public Game() {
        this(100);
    }

    public Game(int targetScore) {
        this.players = new ArrayList<>();
        this.scoringEngine = new ScoringEngine();
        this.state = GameState.WAITING;
        this.currentRound = 0;
        this.targetScore = targetScore;
    }

    private void transitionTo(GameState next) {
        if(!state.canTransitionTo(next)) {
            throw new IllegalStateException("Invalid state transition: " + state + " -> " + next);
        }
        System.out.println("Transitioning from " + state + " to " + next);
        this.state = next;
    }

    public void addPlayer(Player player) {
        if(state != GameState.WAITING) {
            throw new IllegalStateException("Cannot add players after the game has started");
        }
        players.add(player);
        System.out.println("Added player: " + player.getName());
    }

    public void ready() {
        if(players.size() < 2)
            throw new IllegalStateException("Need at least 2 players to start the game");
        transitionTo(GameState.READY);    
    }

    public void start() {
        transitionTo(GameState.PLAYING);
        startNewRound();
    }

    private void startNewRound() {
        currentRound++;
        System.out.println("\n=== Starting Round " + currentRound + " ===");
        activeRound = new Round(players, Deck.getInstance(), new DiscardPile(), scoringEngine);
        activeRound.start();
    }

    public void playTurn() {
        if(state != GameState.PLAYING) {
            throw new IllegalStateException("Cannot play turn when game is not in PLAYING state");
        }
        activeRound.playTurn();
        if(activeRound.isOver()) {
            endRound();
        }
    }
    
    private void endRound() {
        transitionTo(GameState.ROUND_OVER);

        // Finalize scores for the round
        activeRound.finalizeScores();
        printScoreboard();

        // Eliminate players who reached or exceeded the target score
        List<Player> eliminated = new ArrayList<>();
        for (Player p : players) {
            if (p.getTotalScore() >= targetScore) {
                eliminated.add(p);
            }
        }
        if (!eliminated.isEmpty()) {
            eliminated.forEach(p -> System.out.println(p.getName() + " has been eliminated with " + p.getTotalScore() + " points."));
            players.removeAll(eliminated);
        }

        // If only one player remains, game over
        if (players.size() <= 1) {
            activeRound = null;
            if (players.size() == 1) {
                announceWinner();
            } else {
                System.out.println("All players eliminated. No winner.");
            }
            transitionTo(GameState.GAME_OVER);
            return;
        }

        // More than one player remains: ask user if they want to continue
        activeRound = null;
        System.out.println("Continue to next mini-game? (y/n)");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim().toLowerCase();
        if (!input.equals("y") && !input.equals("yes")) {
            System.out.println("Game ended by user. Final scores:");
            printScoreboard();
            announceWinner();
            transitionTo(GameState.GAME_OVER);
            return;
        }

        // Start next round
        transitionTo(GameState.READY);
        transitionTo(GameState.PLAYING);
        startNewRound();
    }

    private void printScoreboard() {
        System.out.println("\n--- Scoreboard after Round " + currentRound + " ---");
        players.stream()
            .sorted(Comparator.comparingInt(Player::getTotalScore))
            .forEach(p -> System.out.println(p.getName() + ": " + p.getTotalScore() + " points"));
        System.out.println("-----------------------------------\n");
    }

    private void announceWinner() {
        Player winner = players.stream()
            .min(Comparator.comparingInt(Player::getTotalScore))
            .orElseThrow(() -> new IllegalStateException("No players found"));

        System.out.println("Game Over! The winner is: " + winner.getName() + " with " + winner.getTotalScore() + " points!");      
    }

    public GameState getState() {
        return state;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public List<Player> getPlayers() {
        return List.copyOf(players);
    }
}
