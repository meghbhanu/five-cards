package game;

import game.engine.Game;
import game.engine.GameState;
import game.player.BotPlayer;
import game.player.HumanPlayer;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the 5 Cards Game!");
        
        Game game = new Game();

        game.addPlayer(new HumanPlayer("Meghana"));
        game.addPlayer(new BotPlayer("Bot1"));
        game.addPlayer(new BotPlayer("Bot2"));

        game.ready();
        game.start();

        while(game.getState() != GameState.GAME_OVER) {
            game.playTurn();
        }
    }     // false
}
