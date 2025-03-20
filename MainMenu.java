/**
 * 
 */
package apocalypse;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * the MainMenu class is responsible for presenting the main menu of the Apoc-opoly game,
 * handling player input for the number of players, and gathering the names of players.
 * it ensures that the number of players is between 2 and 4, and that player names are unique
 * and do not contain inappropriate words.
 */
public class MainMenu {

	private static final String LOADING_TEXT = "Loading";
	private static final String RED = "\u001B[31m"; // Red
	private static final String YELLOW = "\u001B[33m"; // Yellow
	private static final String GREEN = "\u001B[32m"; // Green
	private static final String BLUE = "\u001B[34m"; // Blue
	private static final String GRAY = "\u001B[37m"; // Gray (Light gray)
	private static final String RESET = "\u001B[0m"; // Reset colour
	private static final String BOLD = "\u001B[1m"; // Bold

	/**
	 * main method for menu class which initialises the game by displaying the menu, 
	 * gathering player input, and displaying a greeting message
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int playerCount = showMenu(scanner);
		// method to get player names
		List<String> playersNames = setPlayerNames(playerCount, scanner);
		System.out.println(GREEN + "Great! " + playerCount + " players selected. Let's get started!" + RESET);

		scanner.close();

	}

	/** 
	 * this method will display the main menu, asking the user for the number of players. 
	 * it ensures that the input is between 2 and 4 players and handles any invalid inputs
	 * @param scanner
	 * @return player amount
	 */
	public static int showMenu(Scanner scanner) {
		boolean menu = true;
		int playerCount = 0;

		// start loading animation
		LoadingAnimation animation = new LoadingAnimation();
		Thread thread = new Thread(animation);
		thread.start();

		try {
			Thread.sleep(5000); // simulate loading time
			animation.stop(); // stop animation
			System.out.print("\rLoading complete!	\n");

			System.out.printf("\n%sWelcome to Apoc-opoly!%s", BOLD, RESET);
			System.out.printf("\n%sPrepare to rebuild the world.%s", BOLD, RESET);
			System.out.printf("\n%sHow many players do you have today? (2-4)%s\n", BOLD, RESET);
			
			while (menu) {
				String answer = scanner.nextLine().trim();

				switch (answer.toLowerCase()) {
				case "two", "2":
					playerCount = 2;
					menu = false;
					break;
				case "three", "3":
					playerCount = 3;
					menu = false;
					break;
				case "four", "4":
					playerCount = 4;
					menu = false;
					break;
				default:
					System.out.println(RED + "Invalid player choice - player count must be between 2-4 players.\n" + RESET);
					break;
				}
			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		return playerCount;
	}

	/**
	 * set player names method and prompts the user to enter names for all players.
	 * it ensures that names are unique and do not contain inappropriate words
	 * @param count
	 * @param scanner
	 * @return all players names
	 */
	public static List<String> setPlayerNames(int count, Scanner scanner) {
		List<String> playersNames = new ArrayList<>();
		List<String> badWords = List.of("fuck", "shit", "bastard", "cunt", "bitch", "asshole"); // open for future expansion
		for (int i = 1; i <= count; i++) {
			boolean validName = false;

			while (!validName) {
				System.out.println("Enter name for player " + i + ": ");
				String name = scanner.nextLine().trim(); // name is declared and assigned

				//check for duplicate
				if (playersNames.contains(name)) {
					System.out.println(RED + "Dupliate name entered! Please enter a unique name" + RESET);
					continue;
				}
				
				//check for bad words
				boolean containsBadWord =badWords.stream().anyMatch(name.toLowerCase():: contains);
				if (containsBadWord) {
					System.out.println(RED + "Inappropriate name entered! Please enter a different name" + RESET);
					continue;
				}
				
				//if name passes both checks...add
				playersNames.add(name);
				validName = true;
				
			}
		}

		return playersNames;
		
	}
}