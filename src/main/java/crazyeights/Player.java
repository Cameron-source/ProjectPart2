package crazyeights;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private final List<Card> hand = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public void receive(Card c) {
        if (c != null) hand.add(c);
    }

    public void printHand() {
        System.out.println(name + " has " + hand.size() + " cards:");
        for (Card c : hand) {
            System.out.println("  " + c);
        }
        System.out.println();
    }
}
