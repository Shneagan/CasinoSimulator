package casino.games.blackjack;

import java.util.Scanner;

import casino.data.Player;
import casino.manager.Game;

public class BlackJack extends Game {



	private Deck deck;
	private Hand playerHand;
	private Hand dealerHand;
	
	public BlackJack(Player player, Scanner input) {
		super(player, input);
		this.deck = new Deck();
	}
	
    public String getName() {
        return "Blackjack";
    }

	@Override
	public void rules() {
        System.out.println("--- Blackjack Rules ---");
        System.out.println("Try to get as close to 21 as possible without going over.");
        System.out.println("Dealer hits until reaching 17.");
        System.out.println("Aces are worth 1 or 11.");
        System.out.println("------------------------");
	}

	@Override
	public void play() {
		double betAmount = bet();
		playerHand = new Hand();
		dealerHand = new Hand();
		
		//Dealer deals initial cards
		playerHand.addCard(deck.draw());
		dealerHand.addCard(deck.draw());
		playerHand.addCard(deck.draw());
		dealerHand.addCard(deck.draw());
		
		System.out.println("Your cards " + playerHand);
		System.out.println("Dealers cards: " + dealerHand.getCards().get(0));
		
		boolean bust = false;
		while (true) {
			System.out.print("Do you want to Hit or Stand (H/S): ");
			String selection = input.nextLine().trim().toUpperCase();
			if (selection.equals("H")) {
				Card newCard = deck.draw();
				playerHand.addCard(newCard);
				System.out.println("You drew " + newCard.toString());
				System.out.println("Your hand: " + playerHand.toString());
				if (playerHand.getTotal() > 21) {
					System.out.println("BUST! You lose!");
					bust = true;
					break;
				}
			}
			else if (selection.equals("S")) {
				break;
			} else {
				System.out.println("Invalid input");
			}
		}
		
	    boolean dealerBust = false;
	    if (!bust) {
	        System.out.println("\nDealer's hand: " + dealerHand.toString());
	        while (dealerHand.getTotal() < 17) {
	            Card newCard = deck.draw();
	            dealerHand.addCard(newCard);
	            System.out.println("Dealer draws: " + newCard.toString());
	            System.out.println("Dealers hand: " + dealerHand.toString());
	            if (dealerHand.getTotal() > 21) {
	                System.out.println("Dealer busts!");
	                dealerBust = true;
	                break;
	            }
	        }
	    }
	    
	    int playerFinalTotal = playerHand.getTotal();
	    int dealerFinalTotal = dealerHand.getTotal();
	    if (bust) {
	    	System.out.println("You lose $" + String.format("%.2f", betAmount));
	    }
	    else if (dealerBust || dealerFinalTotal < playerFinalTotal) {
	    	System.out.println("You win! You earn $" + String.format("%.2f", betAmount * 2));
	    	player.addBalance(betAmount * 2);
	    }
	    else if (dealerFinalTotal > playerFinalTotal) {
	    	System.out.println("Dealer wins! You lose $" + String.format("%.2f", betAmount));
	    }
	    else {
	    	System.out.println("Your bet is returned");
	    	player.addBalance(betAmount);
	    }
	    
	    System.out.println("Your new balance: $" + String.format("%.2f", player.getBalance()));
	}
    
    
}
