/**
 * 
 */
package monopolyFour.src.wasteland;

/**
 * @author James
 * class for checking and paying rent
 */
public class RentPaying {

	/**
	 * takes the player and property and checks if they own it, taking rent accordingly if not
	 * @param player
	 * @param property
	 */
	public static void payRent (Player player, Property property) { 
		
		if (property.getOwner().equals(player)) {
			System.out.println(player.getPlayerName() + " already owns this tile, moving on!");
			
		} else {
			System.out.println(property.getOwner().getPlayerName() + " owns this property!");
			System.out.println(player.getPlayerName() + " must pay rent of $" + property.getRentCost());
			
			//adjust balances
			player.removePlayerBalance(property.getRentCost());
			property.getOwner().addPlayerBalance(property.getRentCost());
			
			//inform player that balances have been adjusted
			System.out.println();
			System.out.println(player.getPlayerName() + "'s new balance is : $" + player.getCurrentBalance());
			System.out.println(property.getOwner().getPlayerName() + "'s new balance is : $" + property.getOwner().getCurrentBalance());
			System.out.println();
			System.out.println("Press ENTER to continue...");
			System.out.println();
			
			
			
			
		}
	}
}
