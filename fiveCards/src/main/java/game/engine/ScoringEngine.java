package game.engine;

import game.player.Player;
import java.util.*;

public class ScoringEngine {
    
    private static final int PENALTY = 25;
    private static final int DECLARE_THRESHOLD = 20;


    public Map<Player, Integer> calculateScores(Player declarer, List<Player> allPlayers) {
        Map<Player, Integer> scores = new HashMap<>();
        
        int declarerScore = declarer.getHandScore();
        boolean declarerPenalised = allPlayers.stream()
            .filter(p -> p != declarer)
            .anyMatch(p -> p.getHandScore() <= declarerScore);

        if (declarerPenalised) {
            // Declarer loses: find the non-declarer with the lowest hand score — that player is the winner
            Player winner = allPlayers.stream()
                .filter(p -> p != declarer)
                .min(Comparator.comparingInt(Player::getHandScore))
                .orElse(null);

            for (Player player : allPlayers) {
                if (player == declarer) {
                    scores.put(player, PENALTY + declarerScore); // Apply penalty for declarer
                    System.out.println(player.getName() + " is penalized with " + PENALTY + " points for declaring with a score of " + declarerScore);
                } else if (player == winner) {
                    scores.put(player, 0); // Winner gets 0 points
                    System.out.println(player.getName() + " wins and is awarded 0 points.");
                } else {
                    scores.put(player, player.getHandScore());
                }
            }
        } else {
            // Declarer wins: declarer gets 0, others keep their hand scores
            for (Player player : allPlayers) {
                if (player == declarer) {
                    scores.put(player, 0);
                } else {
                    scores.put(player, player.getHandScore());
                }
            }
        }
        return scores;
    }

    public boolean canDeclare(Player player) {
        return player.getHandScore() < DECLARE_THRESHOLD;
    }
}
