/**
 * 
 */
package Wasteland;

import java.util.Scanner;

/**
 * 
 */
public class BuyOrAuction {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	/**
	 * method to buy property and add to players list of properties
	 * 
	 * @param player
	 * @param property
	 */
	public static void buyProperty(Player player, Property property) {
		player.removePlayerBalance(property.getAreaCost());
		player.playerProperties.add(property);
	}

	/**
	 * method to auction property to other players
	 */
	public static void auctionProperty(Player auctioningPlayer, Property property, Scanner scanner) {
		for (Player player : MainMenu.players) {
			if (player.getPlayerName().equals(auctioningPlayer.getPlayerName())) {
				continue;
			} else {
				System.out.println(
						player.getColour() + player.getPlayerName() + Colour.RESET + " would you like to buy this property?");
				String answer = scanner.nextLine().toLowerCase().trim();
				if (answer.equals("yes")) {
					player.removePlayerBalance(property.getAreaCost());
					player.playerProperties.add(property);
				} else {
					continue;
				}
			}
		}
	}

}
