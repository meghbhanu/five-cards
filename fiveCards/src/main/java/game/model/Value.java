package game.model;

public enum Value {
    ACE   (1,1),
    TWO   (2,2),
    THREE (3,3),
    FOUR  (4,4),
    FIVE  (5,5),
    SIX   (6,6),
    SEVEN (7,7),
    EIGHT (8,8),
    NINE  (9,9),
    TEN   (10,10),
    JACK  (11,10),
    QUEEN (12,10),
    KING  (13,10);

    private final int rank;   // position — used for sequence validation
    private final int score;  // point value — used for hand total

    Value(int rank, int score) {
        this.rank = rank;
        this.score = score;
    }

    public int getRank()  { return rank; }
    public int getScore() { return score; }
}
