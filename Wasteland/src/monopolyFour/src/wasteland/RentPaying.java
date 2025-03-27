/**
 * 
 */
package monopolyFour.src.wasteland;

/**
 * 
 */
public class RentPaying {

	
	public static void payRent (Player player, Property property) {
		
		if (property.getOwner().equals(player)) {
			System.out.println(player.getPlayerName() + " already owns this tile, moving on!");
			
		} else {
			System.out.println(property.getOwner().getPlayerName() + " owns this property! \nYou must pay rent of " + property.getRentCost());
			player.removePlayerBalance(property.getRentCost());
			property.getOwner().addPlayerBalance(property.getRentCost());
			System.out.println(player.getPlayerName() + "'s balance is : " + player.getCurrentBalance());
			System.out.println(property.getOwner().getPlayerName() + "'s balance is : " + property.getOwner().getCurrentBalance());
			
			
			
			
			
		}
	}
}
