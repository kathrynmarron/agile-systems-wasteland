package wasteland;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The MainMenu class is responsible for presenting the main menu of the
 * wasteland game, handling player input for the number of players, gathering
 * the names of players, and determining the player order based on dice rolls.
 * 
 * @author Thomas
 * @author James
 * @author Claire
 * @author Kathryn
 * 
 */
public class Controller {

	// LISTS
	public static ArrayList<Player> players = new ArrayList<>();
	public static ArrayList<Tile> board = Reader.board;
	
	//shapes
	public static final String STAR = "\u2605";

	/**
	 * main method for MainMenu class
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		showMenu(scanner); // Call the showMenu method

		pause(3);

		runTurn(players, scanner);

		scanner.close();
	}

	/**
	 * Displays the main menu, asks for the number of players, gathers player names,
	 * rolls dice for each player, and determines the player order.
	 *
	 * @param scanner The Scanner object for user input.
	 */
	public static void showMenu(Scanner scanner) {
		int playerCount = 0;
		boolean validInput = false;

		List<String> badWords = List.of("smelly", "stupid"); // Open for future expansion

		// Start loading animation
		LoadingAnimation animation = new LoadingAnimation();
		Thread thread = new Thread(animation);
		thread.start();

		try {
			Thread.sleep(5000); // Simulate loading time
			animation.stop(); // Stop animation
			System.out.print("\rLoading complete!\n");
			printBreak();
			System.out.printf("%sWelcome to Wasteland!%s", Colour.BOLD.getCode(), Colour.RESET.getCode());
			System.out.printf("\n%sPrepare to rebuild the world.%s\n", Colour.BOLD.getCode(), Colour.RESET.getCode());
			printBreak();
			System.out.printf("\n%sHow many players do you have today? (2-4)%s\n", Colour.BOLD.getCode(), Colour.RESET.getCode());

			// Get the number of players
			while (!validInput) {
				String input = scanner.nextLine().trim();
				try {
					playerCount = Integer.parseInt(input);
					if (playerCount >= 2 && playerCount <= 4) {
						validInput = true;
					} else {
						System.out.println(
								Colour.RED.getCode() + "Invalid player choice - player count must be between 2-4 players.\n" + Colour.RESET.getCode());
					}
				} catch (NumberFormatException numberException) {
					System.out.println(Colour.RED.getCode() + "Invalid input. Please enter a number between 2 and 4.\n" + Colour.RESET.getCode());
				}
			}

			// Get player names and create Player objects
			for (int playerIndex = 1; playerIndex <= playerCount; playerIndex++) {
				boolean validName = false;

				while (!validName) {
					System.out.println("Enter name for player " + playerIndex + ": ");
					String name = scanner.nextLine().trim();

					if (name.isEmpty()) {
						System.out.println(Colour.RED.getCode() + "Name cannot be blank! Please enter a valid name." + Colour.RESET.getCode());
					} else if (name.length() > 20) {
						System.out.println(Colour.RED.getCode() + "Name too long (maxiumum 20 characters). Please enter a valid name." + Colour.RESET.getCode());
					} else if (players.stream().anyMatch(player -> player.getPlayerName().equalsIgnoreCase(name))) {
						System.out.println(Colour.RED.getCode() + "Duplicate name entered! Please enter a unique name." + Colour.RESET.getCode());
					} else if (badWords.stream().anyMatch(name.toLowerCase()::contains)) {
						System.out.println(Colour.RED.getCode() + "Inappropriate name entered! Please enter a different name." + Colour.RESET.getCode());
					} else {

						boolean validColour = false;
						Colour colour = null;

						while (!validColour) {

							System.out.println("Next up - pick a colour from " + Colour.RED.getCode() + " RED " + Colour.RESET.getCode() + Colour.GREEN.getCode()
									+ " GREEN " + Colour.RESET.getCode() + Colour.CYAN.getCode() + " CYAN " + Colour.RESET.getCode()
									+ Colour.YELLOW.getCode() + " YELLOW" + Colour.RESET.getCode());
							String answer = scanner.nextLine();

							switch (answer.toLowerCase()) {

							case "red":
								colour = Colour.RED;
								validColour = dupeColours(colour);
								break;
							case "cyan":
								colour = Colour.CYAN;
								validColour = dupeColours(colour);
								break;
							case "green":
								colour = Colour.GREEN;
								validColour = dupeColours(colour);
								break;
							case "yellow":
								colour = Colour.YELLOW;
								validColour = dupeColours(colour);
								break;
							default:
								System.out.println("Invalid colour - please pick from the above list!");
								answer = scanner.nextLine();

							}
						}
						// Create a new Player object
						Player player = new Player(name, 0, playerIndex, 0, colour); // Starting balance = 100, location
																						// index =
						// 0
						player.setPlayerStartingBalance();
						players.add(player);
						validName = true;
					}
				}
			}

			// Roll dice for each player to determine order
			System.out.println("\n" + Colour.BOLD.getCode() + "Let's roll the dice to determine the player order!" + Colour.RESET.getCode());
			for (Player player : players) {
				System.out.println();
				System.out.println(player.getPlayerName() + ", press ENTER to roll the dice...");
				scanner.nextLine(); // Wait for player to press Enter
				int roll = Dice.roll2Dice(); // Roll two dice
				player.setPlayerIndex(roll); // Temporarily use playerIndex to store the roll
				System.out.println(player.getPlayerName() + " rolled a " + roll + "!");
			}

			// Sort players by their dice rolls (descending order)
			players.sort((player1, player2) -> Integer.compare(player2.getPlayerIndex(), player1.getPlayerIndex()));

			// Assign final player order
			for (int playerOrder = 0; playerOrder < players.size(); playerOrder++) {
				players.get(playerOrder).setPlayerIndex(playerOrder + 1); // Set player index based on sorted order
			}

			// Display the player order
			System.out.println("\n" + Colour.BOLD.getCode() + "Player Order:" + Colour.RESET.getCode());
			for (Player player : players) {
				System.out.println("Player " + player.getPlayerIndex() + ": " + player.getPlayerName());
			}

			System.out.println(Colour.GREEN.getCode() + "\nGreat! Let's get started!" + Colour.RESET.getCode());
		} catch (InterruptedException interruptedException) {
			Thread.currentThread().interrupt();
			animation.stop();
			System.out.println(Colour.RED.getCode() + "Loading interrupted! Please try again." + Colour.RESET.getCode());
		}
	}

	/**
	 * will run game until one player remaining
	 * 
	 * @param players
	 * @author Thomas
	 */
	public static void runTurn(List<Player> players, Scanner scanner) {

		boolean keepPlaying = true;
		while (keepPlaying) {
			for (Player player : players) {
				if (!player.isPlaying()) {//check if player is in the 'removed players' list
					continue;
				}
				if (!keepPlaying) {
					continue;
				}
				int count = 0;
				for (Player playerInGame : players) {
					if (playerInGame.isPlaying()) {
						count++;
					}
				}
				
				if(count <2) {
					keepPlaying = false;
					continue;
				}

				printBreak();
				System.out.println("\nDisplaying Game Board\n");
				printBreak();
				pause(1);
				System.out.println("\n");
				Reader.displayBoard(board);
				pause(1);
				keepPlaying = displayPlayerChoices(player, scanner);
			}
			
		}
	}

	/**
	 * will display user options for turn
	 * 
	 * @param player
	 * @param scanner
	 * @author Thomas
	 * @return 
	 */
	public static boolean displayPlayerChoices(Player player, Scanner scanner) {
		String playerChoice;

		while (true) {
			printBreak();
			System.out.println("\n" + Colour.BOLD.getCode() + player.getColour().getCode() + player.getPlayerName().toUpperCase()
					+ "'S TURN" + Colour.RESET.getCode() + "\n");
			printBreak();
			player.printCurrentBalance();
			printBreak();
			System.out.println("What would you like to do:");
			System.out.println("1. Move " + Colour.RED.getCode() + "(WARNING: Moving will end turn)" + Colour.RESET.getCode());
			System.out.println("2. Trade");
			System.out.println("3. Upgrade");
			System.out.println("4. View Board");
			System.out.println("5. Quit");
			System.out.println();

			playerChoice = scanner.nextLine().toLowerCase().trim();

			switch (playerChoice) {

			case "1", "one", "move":
				System.out.println("Rolling dice...");

//			System.out.println("Before Moving" + player.getPlayerName());
//			System.out.println(player.getCurrentLocationIndex());

				player.setCurrentLocationIndex(Board.movePlayer(player.getCurrentLocationIndex(), player));
				printBreak();
				System.out.println(player.getColour().getCode() + player.getPlayerName() + Colour.RESET.getCode()+ " has landed on "
						+ board.get(player.getCurrentLocationIndex()).getAreaNameWithColour());
				board.get(player.getCurrentLocationIndex()).displayInfo();
				printBreak();

				Tile currentTile = board.get(player.getCurrentLocationIndex());

				if (board.get(player.getCurrentLocationIndex()).isPurchasable() && currentTile instanceof Property) {
					BuyOrAuction.playerChoiceProperty(scanner, currentTile, player);
				} else if (currentTile instanceof Property) {
					RentPaying.payRent(player, (Property) currentTile);
				} else

					System.out.println("Press ENTER to continue");
				scanner.nextLine();
				return true;

			case "2", "two", "trade":
				System.out.println("Trading...");
				Trade.TradeStart(scanner, player);
				System.out.println("Press ENTER to continue");
				scanner.nextLine();
				break;
			case "3", "three", "upgrade":
				System.out.println("Upgrading...");
				Upgrade.startUpgrade(scanner, player);
				System.out.println("Press ENTER to continue");
				scanner.nextLine();
				break;
			case "4", "four", "viewboard":
				DisplayMap.displayMap();
				System.out.println("Press ENTER to continue");
				scanner.nextLine();
				break;
			case "5", "five", "save&quit", "saveandquit", "quit", "exit":
					return removePlayer(player); 
					
			default:
				System.out.println(Colour.RED.getCode() + "Invalid entry - Please retry" + Colour.RESET.getCode());
				break;
			}
		}
	}
	
	/**
	 * removes the player and checks if there are at least 2 players left or it will end the game + do congrats
	 * @param player
	 * @return true if there are at least two players, false if there is only one player remaining (game should end)
	 */
	public static boolean removePlayer(Player player) {
		System.out.println();
		System.out.println(Colour.RED.getCode() + "Removing player from game..." + Colour.RESET.getCode());
		System.out.println();
		
		//set player is playing to false
		//check if theres only one player remaining
		player.setPlaying(false);
		
		int count = 0;
		for (Player playerInGame : players) {
			if (playerInGame.isPlaying()) {
				count++;
			}
		}
		
		if(count <2) {
			System.out.println("Only one player remaining!!");
			System.out.println();
			System.out.println(Colour.YELLOW.getCode() + STAR +  " CONGRATULATIONS "+ STAR + Colour.RESET.getCode());
			for (Player playerInGame : players) {
				if (playerInGame.isPlaying()) {
					System.out.println(playerInGame.getPlayerName() + " is the winner!");
				}
			}
			
			System.out.println();
			System.out.println(Colour.YELLOW.getCode() + "The world will forever remember your name!" + Colour.RESET.getCode());
			return false;
		}else {//resume game
			System.out.println("Press ENTER to continue game");
			return true;
			
		}
	}

	/**
	 * will pause display for passed no. of seconds int waitTime = num of second
	 * 
	 * @param waitTime - number of seconds
	 */
	public static void pause(int waitTime) {
		try {
			Thread.sleep(waitTime * 500);
		} catch (InterruptedException interruptedException) {
			interruptedException.printStackTrace();
		}
	}

	/**
	 * checks to see if colour has already been chosen
	 * @param colour
	 * @return
	 */
	public static boolean dupeColours(Colour colour) {

		for (Player players : players) {

			if (colour.equals(players.getColour())) {
				System.out.println("Sorry you picked a colour that has been chosen");
				return false;
			}
		}
		return true;
	}

	/**
	 * prints a line break
	 */
	public static void printBreak() {
		System.out.println("-------------------------");
	}
}
