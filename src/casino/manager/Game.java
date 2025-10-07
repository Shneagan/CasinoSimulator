package casino.manager;

import java.util.Scanner;

import casino.data.Player;

public abstract class Game {
	protected Player player;
	protected Scanner input;
	
	/**
	 * Constructs a new game for a specific player
	 * @param player the player that will play the game
	 */
	public Game(Player player, Scanner input) {
		if (player == null) {
			throw new IllegalArgumentException("player must not be null");
		}
		this.player = player;
		this.input = input;
	}
	
	/** Displays the rules for the particular game */
	public abstract void rules();
	
	/** Initiates play of the particular game */
	public abstract void play();
	
	protected double bet() {
		double betAmount = 0;
		boolean validBet = false;
		while (!validBet) {
			System.out.print("Please enter your bet. Balance: " + String.format("%.2f", player.getBalance()) + ": ");
			while (!input.hasNextDouble()) {
				System.out.println("Invalid bet, please try again.");
				input.nextLine();
				System.out.print("Please enter your bet. Balance: " + String.format("%.2f", player.getBalance()) + ": ");
				input.next();
			}
			betAmount = input.nextDouble();
			input.nextLine();
			if (player.placeBet(betAmount)) {
				validBet = true;
			}
		}
		return betAmount;

	}
}
