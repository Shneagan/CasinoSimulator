package casino.manager;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import casino.data.Player;

public class GameManager {

	private Player player;
	private Scanner input;
	private Map<String, GameSelections> availableGames;
	
	public GameManager(Player player) {
		if (player == null) {
			throw new IllegalArgumentException("invalid player");
		}
		this.player = player;
		this.input = new Scanner(System.in);
		this.availableGames = new HashMap<>();
		
	}
	
	public void registerGame(String gameName, GameSelections factory) {
		if (gameName == null || factory == null) {
			throw new IllegalArgumentException("invalid game");
		}
		availableGames.put(gameName, factory);
	}
	
	public void run() {
		boolean done = false;
		while (!done) {
			System.out.println("\nCASINO MENU");
			int i = 1;
			for (String name : availableGames.keySet()) {
				System.out.println(i + ". " + name);
				i++;
			}
			System.out.println(i + ". Exit");
			
			System.out.print("Select a game: ");
			String selection = input.nextLine();
			
			try {
				int selectedGame = Integer.parseInt(selection);
				if (selectedGame == i) {
					done = true;
					continue;
				}
				else if (selectedGame > 0 && selectedGame < i) {
                    String gameName = availableGames.keySet().toArray(new String[0])[selectedGame - 1];
                    playGame(gameName);
				}
				else {
					System.out.println("Invalid selection");
				}
			} catch (NumberFormatException e) {
				System.out.println("Enter a valid number.");
			}
		}
	}
	
	private void playGame(String gameName) {
		GameSelections gameToPlay = availableGames.get(gameName);
		if (gameToPlay == null) {
			System.out.println("Game not available");
			return;
		}
		Game game = gameToPlay.create(player, input);
		game.rules();
		game.play();
		
	}
}
