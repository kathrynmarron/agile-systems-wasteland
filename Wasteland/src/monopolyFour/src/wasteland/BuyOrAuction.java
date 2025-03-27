/**
 * 
 */
package monopolyFour.src.wasteland;

import java.util.Scanner;

/** @author jbkeo
 * @author Thomas
 * @author Clurr
 * 
 */
public class BuyOrAuction {


	public static void playerChoiceProperty (Scanner scanner, Tile tile, Player player) {
		Property someProperty = null;
		if (tile instanceof Property) {
		    someProperty = (Property) tile;  // ✅ Safe cast
		}
		
		System.out.println(someProperty.getAreaName() + " is available for purchase, would you like to but this for " + someProperty.getAreaCost() + "?");
		System.out.println(player.getPlayerName() + "'s balance is : " + player.getCurrentBalance());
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
		
		System.out.println(player.getPlayerName() + " has purchased " + property.getAreaName() + " for " + property.getAreaCost());
	}

	// method to auction property to other players

	public static void auctionProperty(Player auctioningPlayer, Property property, Scanner scanner) {
		for (Player player : MainMenu.players) {
			if (player.getPlayerName().equals(auctioningPlayer.getPlayerName())) {
				continue;
			} else {
				System.out.println(player.getPlayerName() + " would you like to buy this property?");
				System.out.println(player.getPlayerName() + "'s balance is : " + player.getCurrentBalance());
				String answer = scanner.nextLine().toLowerCase().trim();
				if (answer.equals("yes")) {
					System.out.println(player.getPlayerName() + " has purchased " + property.getAreaName() + " for " + property.getAreaCost());
					player.removePlayerBalance(property.getAreaCost());
					player.getOwnedProperty().add(property);
				} else {
					continue;
				}
			}
		}
	}

}