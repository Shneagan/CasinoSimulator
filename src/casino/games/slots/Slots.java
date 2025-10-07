package casino.games.slots;

import java.util.Random;
import java.util.Scanner;

import casino.data.Player;
import casino.manager.Game;

public class Slots extends Game {
	
	private Random random;
	private String[] symbols = {"Cherry", "Lemon", "Bell", "Seven"};

	public Slots(Player player, Scanner input) {
		super(player, input);
		random = new Random();
	}

	@Override
	public void rules() {
        System.out.println("--- Slots Rules ---");
        System.out.println("You place a bet and spin 3 reels.");
        System.out.println("Matching symbols win payouts:");
        System.out.println("3 of a kind: 5x bet, 2 of a kind: 2x bet, no match: lose bet");
        System.out.println("--------------------");
	}

	@Override
	public void play() {
		double betAmount = bet();
		
		String[] slotCols = new String[3];
		for (int i = 0; i < 3; i++) {
			slotCols[i] = symbols[random.nextInt(symbols.length)];
		}
		System.out.println("Spinning!");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
        System.out.println("Results: [" + slotCols[0] + " | " + slotCols[1] + " | " + slotCols[2] + "]");
        
        int matches = countMatches(slotCols);        
        if (matches == 3) {
        	System.out.println("Three of a kind! You win $" + String.format("%.2f", betAmount * 5));
        	player.addBalance(betAmount * 5);
        }
        else if (matches == 2) {
            System.out.println("Two of a kind! You win $" + String.format("%.2f", betAmount * 2));
            player.addBalance(betAmount * 2);
        }
        else {
        	System.out.println("No matches! You lose $" + String.format("%.2f", betAmount));
        }
        
	}
	
    private int countMatches(String[] columns) {
    	if (columns[0].equals(columns[1]) && columns[1].equals(columns[2])) {
    		return 3;
    	}
    	if (columns[0].equals(columns[1]) || columns[0].equals(columns[2]) || columns[2].equals(columns[1])) {
    		return 2;
    	}
    	return 0;
    }
	
}
