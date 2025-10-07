package casino.manager;

import java.util.Scanner;

import casino.data.Player;

public interface GameSelections {
	/**
	 * Creates a new instance of a game for the player and links the current scanner
	 * @param player player to play the game
	 * @param input the scanner to be used by this specific game
	 * @return a new game instance (effectively a new "table" for a game)
	 */
	Game create(Player player, Scanner input);
}
