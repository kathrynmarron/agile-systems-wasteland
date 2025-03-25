/**@author Claire Gadd-Hayward
 * 
 */
package WastelandV2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import apocalypse.PlayerOLD;

/**
 * This class handles the trading between players
 */
public class Trade {
	

	/**
	 * @param args
	 */
	/*public static void main(String[] args) {
		ArrayList<String> inputList = new ArrayList<String>();
	    ArrayList<Player> players = new  ArrayList<Player>();
	    
	    Scanner scanner = new Scanner(System.in);
        //showMenu(scanner); // Call the showMenu method
        //scanner.close();
    	Player player1 = new Player("Steve", 100, 1, 5);
    	Player player2 = new Player("Thomas", 100, 2, 5);
    	players.add(player1);
    	players.add(player2);
    	
    	//add properties
    	Property property1 = new Property("bob", 100, "wowowow", 50, true, Field.FOOD_PRODUCTION, 50, 50, 0, 50, 0);
    	//Property property1 = new Property("Overgrown farmland", 100, 100, null, SCREENSIZE, SCREENSIZE, SCREENSIZE);
    	
    	Trade.Trade(scanner, player1);
	}*/
	
	
	
	
	/**
	 * Start the trade between the current player and the others using the publicly accessed players list from mainmenu
	 * @param scanner - scannner
	 * @param currentPlayer - the player whose turn it currently is
	 */
	public static void Trade(Scanner scanner, Player currentPlayer) {
		System.out.println("\n-------------");
		System.out.println("Which player do you want to trade with?");
		ArrayList<Player> tradePlayers = new ArrayList<Player>(); 
		// display list of players here
		int count = 1;
		for (Player player : MainMenu.players) {
			if (player.equals(currentPlayer)) { //if the current player then skip
				continue;
			}
			System.out.println(count + ". " + player.getPlayerName());
			tradePlayers.add(player); //add to a new arraylist of players currently being traded with
			count++;
		}
		System.out.println(count + ". Cancel Trade");

		// menu
		boolean valid = true;
		Player chosenPlayer = null;
		do {
			
			String answer = scanner.nextLine();
			if (answer.equals(String.valueOf(count))) { // if the value is of the exit
				System.out.println("QUITTING....");
				break;
			} else if (answer.equals("1")) {
				chosenPlayer = tradePlayers.get(0);
				valid = true;
			} else if (answer.equals("2") && MainMenu.players.size() > 2) { // three player game
				chosenPlayer = tradePlayers.get(1);
				valid = true;
			} else if (answer.equals("3") && MainMenu.players.size() > 3) {// four player game
				chosenPlayer = tradePlayers.get(2);
				valid = true;
			} else {
				valid = false;
				System.out.println("INVALID INPUT.... PLEASE TRY AGAIN....\n");
			}

		} while (!valid);
		// call choose property with count
		chooseProperty(scanner, chosenPlayer, currentPlayer);

	}

	/**
	 * method to choose the property to trade for
	 * @param scanner
	 * @param chosenPlayer - player that has been chosen to trade with
	 * @param currentPlayer - player whose turn it currently is
	 */
	public static void chooseProperty(Scanner scanner, Player chosenPlayer, Player currentPlayer) {
		System.out.println("\n-------------");
		System.out.println(chosenPlayer.getPlayerName() + " owns: ");
		
		// find all properties owned by x player
		// if none then cry i guess
		int count = 0;
		for (Property property: chosenPlayer.getProperties()) {
			System.out.println(count + ". " + property.getAreaName() + ", $" + property.getAreaCost());
		}
	
		// for now i will just..
		//Property property1 = new Property("bob", 100, "wowowow", 50, true, Field.FOOD_PRODUCTION, 50, 50, 0, 50, 0);
		//System.out.println("1. " + property1.getAreaName() + ", $" + property1.getAreaCost());

		// menu
		Property chosenProperty = null;
		boolean valid = true;
		int choice;
		do {
			try {
				choice = Integer.parseInt(scanner.nextLine());
				
				// if choice in length of the valid property array
				if (choice <= chosenPlayer.getProperties().size()) {
					valid = true;
					chosenProperty = chosenPlayer.getProperties().get(choice-1);
					
				}else {
					valid = false;
				}
				
				
			} catch (Exception e) {
				System.out.println("Error with input. Please retry. Input number.");
				valid = false;
			}
			

		} while (!valid);

		returnTrade(scanner, chosenPlayer, currentPlayer, chosenProperty);
	}
	
	/**
	 * Method where the current player chooses what to trade in exchange for their chosen property
	 * @param scanner
	 * @param chosenPlayer - the player they wish to trade with
	 * @param currentPlayer - the player whose turn it currently is
	 * @param chosenProperty - the property they have chosen to trade for
	 */
	public static void returnTrade(Scanner scanner, Player chosenPlayer, Player currentPlayer, Property chosenProperty) {
		int offeredCurrency = 0;
		boolean valid = true;
		do { //loop through menu while not valid input + not finished
			System.out.println("\n-------------");
			System.out.println("You chose : " + chosenProperty.getAreaName());
			System.out.println("How much do you wish to offer?");
			
			
			try { //parse the int value of currency offered
				offeredCurrency = Integer.parseInt(scanner.nextLine());
				valid = true;
			}catch (Exception e) {
				valid = false;
				System.out.println("Please offer a valid integer value! Try again...");
				continue;
			}
			
		}while(!valid);
		
		acceptTrade(chosenPlayer, scanner, currentPlayer, chosenProperty, offeredCurrency);
	}

	/**
	 * Method to asked if the trade is accepted and adjust players' values
	 * @param chosenPlayer - player that has been chosen to trade with
	 * @param scanner
	 * @param currentPlayer - player whose turn it is currently
	 * @param chosenProperty - the property that was chosen to be traded for
	 * @param offeredCurrency  - the amount the current player has offered in exchange for the property
	 */
	public static void acceptTrade(Player chosenPlayer, Scanner scanner, Player currentPlayer, Property chosenProperty, int offeredCurrency) {
		System.out.println("\n-------------");
		System.out.println(chosenPlayer.getPlayerName() + ", " + currentPlayer.getPlayerName() + " is offering to trade your property " + chosenProperty.getAreaName() + " for $" + offeredCurrency);
		System.out.println("Do you wish to accept this trade?");
		System.out.println("1. Yes");
		System.out.println("2. No");

		boolean valid = true;
		do {
			switch (scanner.nextLine()) {
			case "1", "ONE":
				valid = true;
				System.out.println("\nWonderful!");
				System.out.println(currentPlayer.getPlayerName() + " gets " + chosenProperty.getAreaName());
				System.out.println(chosenPlayer.getPlayerName() + " gets $" + offeredCurrency);
				
				//update the player with the new values
				currentPlayer.removePlayerBalance(offeredCurrency);
				currentPlayer.addProperty(chosenProperty);
				chosenPlayer.removeProperty(chosenProperty);
				chosenPlayer.addPlayerBalance(offeredCurrency);
				break;
			case "2", "TWO":
				valid = true;
				System.out.println("\nTrade cancelled...");
			break;
			default:
				valid = false;
				System.out.println("\nPlease enter either 1 or 2...");
				break;
			}
		} while (!valid);
		
		System.out.println("\nPress ENTER to continue with " + currentPlayer.getPlayerName() + "'s turn...");
		scanner.nextLine();
		System.out.println("End.");

	}

}
