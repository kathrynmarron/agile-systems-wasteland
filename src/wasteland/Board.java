/**
 * 
 */
package monopolyFour.src.wasteland;



/**
 *  
 */
public class Board {
	private static final int MAX_BOARD_SIZE = 12;
	private static final int PASS_GO_VALUE = 10;
	private static final int MAX_UPGRADE_LEVEL = 3;

	/**
	 * display info on tile
	 */
	public static void displayAreaInfo(Property property) {
		property.displayInfo();;

	}

	/**
	 * buy area method
	 */
	public static void buyArea(Player player, Property property) {
		//property.setOwner(player.getPlayerName());
		player.removePlayerBalance(property.getAreaCost());

	}

	/**
	 * auction areas method
	 */
	public static void auctionArea() {

	}

	/**
	 * pay rent method
	 */
	public static void rent(boolean rentToBePaid, Player player, Property property) {
		if (rentToBePaid) {
			player.removePlayerBalance(property.getRentCost());
		}
	}

	/**
	 * will upgrade area if possible
	 */
	public static int areaUpgrade(int upgradeLevel, Player player, Property property) {
		int newUpgradeLevel;
		// Player player = new Player();
		if (upgradeLevel < MAX_UPGRADE_LEVEL) {
			newUpgradeLevel = upgradeLevel + 1;

			player.removePlayerBalance(property.getUpgradeCost());
		}
		newUpgradeLevel = upgradeLevel;

		return newUpgradeLevel;
	}

	/**
	 * takes current player position add dice roll and displays new position
	 * 
	 * @param startingPosition
	 * @return
	 */
	public static int movePlayer(int startingPosition, Player player) {

		int newPosition, movement;

		movement = Dice.rollTwoDSix();
		// System.out.println(movement);
		newPosition = startingPosition + movement;

		if (newPosition >= MAX_BOARD_SIZE) {
			newPosition = newPosition - MAX_BOARD_SIZE;
			player.addPlayerBalance(PASS_GO_VALUE);
			System.out.println();
			System.out.println(Colour.BOLD.getCode() +  player.getPlayerName() + " has passed through The Refuge! $" + PASS_GO_VALUE + " added to balance!" + Colour.RESET.getCode());
			System.out.println();
		}

		// System.out.println(newPosition);
		return newPosition;
	}
}
