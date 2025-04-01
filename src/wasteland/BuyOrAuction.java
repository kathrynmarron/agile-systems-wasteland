/**
 * 
 */
package wasteland;

import java.util.Scanner;

/** @author James	
 * @author Thomas
 * @author Claire
 * 
 */
public class BuyOrAuction {


	public static void playerChoiceProperty (Scanner scanner, Tile tile, Player player) {
		Property someProperty = null;
		if (tile instanceof Property) {
		    someProperty = (Property) tile;  
		}
		
		if (player.getCurrentBalance()<someProperty.getAreaCost()) {//if the player cant afford it, automatically goes to auction
			System.out.println();
			System.out.println(player.getPlayerName() + " cannot afford this property... Going to auction...");
			System.out.println();
			auctionProperty(player, someProperty, scanner);
		}else {
			System.out.println(someProperty.getAreaName() + " is available for purchase, would you like to buy this for $" + someProperty.getAreaCost() + "?");
			player.printCurrentBalance();
			boolean menu = true;
			
			do {
				String answer = scanner.nextLine();
				switch (answer) {
				
				case "yes", "Yes", "YES":
					buyProperty(player, someProperty);
				menu = false;
				break;
				case "no", "No", "NO":
					auctionProperty(player, someProperty, scanner);
				menu = false;
				break;
				
				default:
					System.out.println("Invalid answer - (Yes/No)");
					break;
				}
			}
			while (menu);
		}
		
		
	}

	/**
	 * method to buy property and add to players list of properties
	 * 
	 * @param player
	 * @param property
	 */
	public static void buyProperty(Player player, Property property) {

		player.removePlayerBalance(property.getAreaCost());
		player.getOwnedProperty().add(property);
		property.setOwner(player);
		property.setPurchasable(false);
		
		System.out.println();
		System.out.println(player.getPlayerName() + " has purchased " + property.getAreaName() + " for $" + property.getAreaCost());
		System.out.println(player.getPlayerName() + "'s new balance is : $" + player.getCurrentBalance());
		System.out.println();
		System.out.println("Press ENTER to continue...");
	}

	/**
	 * @author Thomas
	 * @author Claire
	 * method to auction property to other players
	 * @param auctioningPlayer
	 * @param property
	 * @param scanner
	 */
	public static void auctionProperty(Player auctioningPlayer, Property property, Scanner scanner) {
		for (Player player : Controller.players) {
			if (player.getPlayerName().equals(auctioningPlayer.getPlayerName())) {
				continue;
			} else {
				//check that player can afford otherwise skip
				if (player.getCurrentBalance() < property.getAreaCost()) {
					System.out.println(player.getPlayerName() + " cannot afford this property... skipping...");
					continue;
				}
				System.out.println(player.getPlayerName() + " would you like to buy this property?");
				player.printCurrentBalance();
				String answer = scanner.nextLine().toLowerCase().trim();
				if (answer.equals("yes")) {
					buyProperty(player, property);
					return;
				} else {
					continue;
				}
			}
		}
		System.out.println();
		System.out.println("No one has bought " + property.getAreaName() + " returning to gameplay...");
		System.out.println();
		System.out.println("Press ENTER to resume");
	}
	
	

}