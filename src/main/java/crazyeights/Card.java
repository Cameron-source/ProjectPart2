package crazyeights;

public class Card {
    private final int rank;
    private final int suit;

    private static final String[] RANKS = {
        "", "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"
    };

    private static final String[] SUITS = { "Spades", "Hearts", "Diamonds", "Clubs" };

    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public String getRankName() { return RANKS[rank]; }
    public String getSuitName() { return SUITS[suit]; }

    @Override
    public String toString() {
        return getRankName() + " of " + getSuitName();
    }
}
