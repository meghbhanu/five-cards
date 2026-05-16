package game.engine;

public enum GameState {
    WAITING,
    READY,
    PLAYING,
    ROUND_OVER,
    GAME_OVER;

    public boolean canTransitionTo(GameState next) {
        return switch (this) {
            case WAITING -> next == READY;
            case READY -> next == PLAYING;
            case PLAYING -> next == ROUND_OVER;
            case ROUND_OVER -> next == READY || next == GAME_OVER;
            case GAME_OVER -> false; // No transitions allowed from GAME_OVER
        };
    }
}
