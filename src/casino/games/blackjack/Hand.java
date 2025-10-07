package casino.games.blackjack;

import java.util.ArrayList;
import java.util.List;

public class Hand {

	private List<Card> cards;
	
	public Hand() {
		cards = new ArrayList<>();
	}
	
	public void addCard(Card card) {
		cards.add(card);
	}
	
	public List<Card> getCards() {
		return cards;
	}
	
	public int getTotal() {
		int total = 0;
		
		for (Card card : cards) {
			if (card.getRank() == Card.Rank.ACE) {
				if ((total + 11) > 21) {
				total += 1;
				}
				else {
					total += 11;
				}
			}
			else {
				total += card.getValue();
			}
		}
		return total;
	}
	
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : cards) {
            sb.append(card).append(", ");
        }
        if (!cards.isEmpty()) {
        	sb.setLength(sb.length() - 2);
        }
        sb.append(" (Total: ").append(getTotal()).append(")");
        return sb.toString();
    }
}
