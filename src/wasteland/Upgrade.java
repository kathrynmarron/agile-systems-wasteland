package wasteland;

import java.util.Scanner;

/**
 * this class handles the property upgrade process for players wanting to
 * upgrade properties
 * 
 * @author Kathryn
 */
public class Upgrade {

	/**
	 * this starts the upgrade process for the current player
	 * 
	 * @param scanner
	 * @param currentPlayer
	 */
	public static void startUpgrade(Scanner scanner, Player currentPlayer) {

		// check if player owns any properties
		if (currentPlayer.getOwnedProperty().isEmpty()) {
			System.out.println(Colour.RED.getCode() + "ERROR! " + currentPlayer.getColour().getCode()
					+ currentPlayer.getPlayerName() + Colour.RESET.getCode()
					+ " doesn't own any properties to upgrade!");
			scanner.nextLine();
			return;
		}

		// display owned properties
		displayOwnedProperties(currentPlayer);

		// select property to upgrade
		Property chosenProperty = selectPropertyToUpgrade(scanner, currentPlayer);
		if (chosenProperty == null) {
			System.out.println(Colour.BOLD.getCode() + "Upgrade cancelled");
			return;
		}


		// processes upgrade
		confirmAndProcessTheUpgrade(scanner, currentPlayer, chosenProperty);
	}

	/**
	 * this method displays all properties owned by the current player
	 * 
	 * @param currentPlayer
	 */
	public static void displayOwnedProperties(Player currentPlayer) {
		System.out.println(currentPlayer.getColour().getCode() + currentPlayer.getPlayerName() + Colour.RESET.getCode()
				+ "'s owned properties:" + Colour.RESET.getCode());
		System.out.println("----------------------------------");

		//maybe order this based on board index?
		for (Property property : currentPlayer.getOwnedProperty()) {
			System.out.println("Property: " + property.getAreaNameWithColour());
			if (!ownsAllPropertiesInAField(currentPlayer, property.getField())) {
				System.out.println("UN-UPGRADABLE" + Colour.GREY.getCode());
			} else if (maxUpgradedCheck(property)) {
				System.out.println("ALREADY MAX UPGRADED" + Colour.GREY.getCode());
			}
			System.out.println("Field: " + property.getField());
			System.out.println("Current Upgrade Level: " + property.getUpgradeStatus());
			System.out.println("Maximum Upgrade Level: " + property.getMaxUpgrades());
			System.out.println("Current Rent Cost: " + property.getRentCost());
			System.out.println("Upgrade Cost: " + property.getUpgradeCost() + Colour.RESET.getCode());
			System.out.println("----------------------------------");
		}
	}

	/**
	 * this method will ask the player to select a property to upgrade and confirm
	 * 
	 * @param scanner
	 * @param currentPlayer
	 * @return
	 */
	public static Property selectPropertyToUpgrade(Scanner scanner, Player currentPlayer) {
		while (true) {
			System.out.println(currentPlayer.getPlayerName()
					+ ", enter the name of the property you want to upgrade: (Type cancel if you want to exit to Main Menu)");
			String input = scanner.nextLine();

			if (input.equalsIgnoreCase("cancel")) {
				return null;
			}

			// input matches name of property
			Property selectedProperty = null;
			for (Property property : currentPlayer.getOwnedProperty()) {
				if (property.getAreaName().equalsIgnoreCase(input)) {
					selectedProperty = property;
					break;
				}
			}

			if (selectedProperty == null) {
				System.out.println("You've entered an invalid property name or you don't own that property!");
				continue;
			}

			System.out.println(currentPlayer.getPlayerName() + ", you selected: " + selectedProperty.getAreaNameWithColour());

			// check all properties in a field
			if (!ownsAllPropertiesInAField(currentPlayer, selectedProperty.getField())) {
				System.out.println(currentPlayer.getColour().getCode() + currentPlayer.getPlayerName()
						+ Colour.RESET.getCode() + "... You must own all properties in the "
						+ selectedProperty.getField() + " field before you can upgrade!");
				scanner.nextLine();
				return null;
			}
			
			// check if property has reached max upgrades
			if (maxUpgradedCheck(selectedProperty)) {
				System.out.println(
						currentPlayer.getPlayerName() + "... Your property has reached maximum upgrades. You're already a God of this land!");
				scanner.nextLine();
				return null;
			}

			return selectedProperty;
			/*while (true) { //removing the duplicate 'are you sure' prompts
				System.out.println("Do you want to confirm upgrade? (yes/no)");
				String confirm = scanner.nextLine().trim().toLowerCase();

				if (confirm.equals("yes")) {
					return selectedProperty;
				} else if (confirm.equals("no")) {
					return null;
				}

				System.out.println(Colour.RED.getCode() + "ERROR! " + Colour.RESET.getCode()
						+ " Invalid input. Please type either 'yes' or 'no");
			}*/
		}
	}
	
	/**
	 * @author Claire
	 * checks if a property is max upgraded already
	 * @return true if property is max upgraded already, false if not
	 */
	public static boolean maxUpgradedCheck(Property selectedProperty) {
		if (selectedProperty.getUpgradeStatus() >= selectedProperty.getMaxUpgrades()) {
			return true;
		}
		return false;
	}

	/**
	 * this method checks if player owns all properties in a given field
	 * 
	 * @param player
	 * @param field
	 * @return
	 */
	public static boolean ownsAllPropertiesInAField(Player player, Field field) {
		int ownedInField = 0;
		int totalInField = 0;

		// count properties in this field and how many the player owns
		for (Tile tile : Reader.board) {
			if (tile instanceof Property) {
				Property property = (Property) tile;
				if (property.getField() == field) {
					totalInField++;
					if (property.getOwner() != null && property.getOwner().equals(player)) {
						ownedInField++;
					}
				}
			}
		}

		return ownedInField == totalInField;
	}

	/**
	 * this method will confirm and process the property upgrade
	 * 
	 * @param scanner
	 * @param currentPlayer
	 * @param property
	 */
	public static void confirmAndProcessTheUpgrade(Scanner scanner, Player currentPlayer, Property property) {
		System.out.println(currentPlayer.getPlayerName()
				+ "'s current balance: " + currentPlayer.getCurrentBalance());
		if(property.getUpgradeStatus() == 3) {//if on the mega upgrade
			System.out.println("You're about to fully restore this area!");
		}
		System.out.println("Upgrade cost: " + property.getUpgradeCost());

		if (currentPlayer.getCurrentBalance() < property.getUpgradeCost()) {
			System.out.println(currentPlayer.getColour().getCode() + "Insufficient funds! The upgrade costs: "
					+ property.getUpgradeCost() + " but you only have: " + currentPlayer.getCurrentBalance()
					+ Colour.RESET.getCode());
			scanner.nextLine();
			return;
		}

		// confirm the upgrade
		while (true) {
			System.out.println();
			System.out.println("Do you want to upgrade... " + property.getAreaNameWithColour() + "? (yes/no)");
			String answer = scanner.nextLine();

			if (answer.equalsIgnoreCase("yes")) {
				int newUpgradeStatus = property.getUpgradeStatus() + 1;
				int newRentCost = calculateNewRent(property);

				property.setUpgradeStatus(newUpgradeStatus);
				property.setRentCost(newRentCost);
				currentPlayer.removePlayerBalance(property.getUpgradeCost());

				System.out.println();
				System.out.println("Upgrade successful!");
				if(property.getUpgradeStatus() == 4) {//if on the mega upgrade
					System.out.println(Colour.GREEN.getCode() + "CONGRATULATIONS!! You have fulled restored this area!!" + Colour.RESET.getCode());
				}
				System.out.println("New rent cost: " + newRentCost);
				System.out.println("New upgrade level : " + newUpgradeStatus);
				System.out.println("New balance: " + currentPlayer.getCurrentBalance());
				System.out.println("Upgrades left: " + (property.getMaxUpgrades() - newUpgradeStatus));
				System.out.println();
				break;
			} else if (answer.equalsIgnoreCase("no")) {
				System.out.println("Upgrade cancelled");
				return;
			} else {
				System.out.println(Colour.RED.getCode() + "ERROR! " + Colour.RESET.getCode()
						+ " INVALID INPUT! Please enter 'yes' or 'no'.");
			}

			System.out.println();
			System.out.println("Press ENTER to continue with your turn");
			scanner.nextLine();

		}

	}

	/**
	 * this method calculates the new rent cost after upgrade
	 * 
	 * @param property
	 * @return
	 */
	public static int calculateNewRent(Property property) {
		return property.getRentBaseCost() + (property.getRentCost());
	}
}