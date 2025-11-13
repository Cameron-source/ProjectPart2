package crazyeights;

import java.util.ArrayList;
import java.util.List;

public class CrazyEightsGame {
    private final List<Player> players = new ArrayList<>();
    private final Deck deck = new Deck();

    public void run() {
        deck.buildStandard52();
        deck.shuffle();
        players.add(new Player("Anand"));
        players.add(new Player("Bobby"));
        players.add(new Player("Chuck"));
        players.add(new Player("David"));
        dealInitial(5);
        showAllHands();
        Card top = deck.dealOne();
        System.out.println("Top of discard pile: " + top);
        System.out.println("Cards remaining in deck: " + deck.size());
    }

    private void dealInitial(int perPlayer) {
        for (int i = 0; i < perPlayer; i++) {
            for (Player p : players) {
                p.receive(deck.dealOne());
            }
        }
        System.out.println("Dealt " + perPlayer + " cards to each player.\n");
    }

    private void showAllHands() {
        for (Player p : players) {
            p.printHand();
        }
    }

    public static void main(String[] args) {
        new CrazyEightsGame().run();
    }
}
