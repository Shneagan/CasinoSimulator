package casino.ui;

import java.util.Scanner;

import casino.data.Player;
import casino.games.blackjack.BlackJack;
import casino.games.slots.Slots;
import casino.manager.GameManager;

public class CasinoApp {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Welcome to the Casino!");
		System.out.print("Who is playing today?");
		String playerName = input.nextLine().trim();
		
		System.out.print("How much money are you bringing in today?");
		double balance = input.nextDouble();
		
		Player player = new Player(playerName, balance);
		
		GameManager games = new GameManager(player);
		
		games.registerGame("Blackjack", BlackJack::new);
		games.registerGame("Slots", Slots::new);
		
		games.run();
		
		System.out.println("Thanks for visiting!");
        System.out.println("Final balance: $" + String.format("%.2f", player.getBalance()));
        input.close();
	}
}
