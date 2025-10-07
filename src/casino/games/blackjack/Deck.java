package casino.games.blackjack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Deck {

	private List<Card> cards;
	private Random random;
	
	public Deck() {
		cards = new ArrayList<>();
		random = new Random();
		for (Card.Suit suit : Card.Suit.values()) {
			for (Card.Rank rank : Card.Rank.values()) {
				cards.add(new Card(suit, rank));
			}
		}
		shuffle();
	}
	
	public void shuffle() {
        for (int i = cards.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Card temp = cards.get(i);
            cards.set(i, cards.get(j));
            cards.set(j, temp);
        }
	}
	
	public Card draw() {
		if (cards.isEmpty()) {
			throw new IllegalArgumentException("Deck is empty");
		}
		return cards.remove(0);
	}
	
	public int size() {
		return cards.size();
	}
}
