/**
 * @author Claire Gadd-Hayward
 */
package monopolyFour.src.wasteland;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays the map largely
 */
public class DisplayMap {
	private final static int MAXSIZE = 40;
	private final static int HEIGHT = 13;
	private final static int WIDTH = 24;

	// shapes 
	public static final String MEDIUMSHADE = "\u2593"; // medium shade
	public static final String LIGHTSHADE = "\u2592"; // light shade
	public static final String UPGRADE = "\u2726"; // upgrade icon.. star?
	public static final String OWNED = "\u25A0";// player owned icon filled
	public static final String PLAYER = "\u25CF"; // player icon

	static List<String> displayText = new ArrayList<String>();

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		//displayMap();
	}

	public static void displayMap() {
		//MainMenu.players; //the player list
		//MainMenu.board; //the board tiles
		//make a list of properties
		ArrayList<Property> properties = new ArrayList<Property>();
		for (Tile tile : MainMenu.board) {
			if (tile instanceof Property) {
				properties.add((Property)tile);
			}
		}
		//row, property colour, property name, colour of owner, colour of player on property currently, upgrades, base cost, rent
		resetArray();
		addLargeCardTextOnly(0, "  START: THE REFUGE", colourOnProperty(0));
		addProperty(0, properties.get(0), 1);
		addProperty(0, properties.get(1), 2);
		addProperty(0, properties.get(2), 3);
		addProperty(0, properties.get(3), 4);
		
		//row 2
		addProperty(HEIGHT, properties.get(9), 11);
		addBlankSpaceCustom( HEIGHT, 3, WIDTH, HEIGHT);
		addProperty(HEIGHT, properties.get(4),5);
		
		
		//row 3
		addProperty(HEIGHT*2, properties.get(8), 10);
		addProperty(HEIGHT*2, properties.get(7), 9);
		addProperty(HEIGHT*2, properties.get(6), 8);
		addProperty(HEIGHT*2, properties.get(5),7);
		addLargeCardTextOnly( HEIGHT*2,"      THE WASTES", colourOnProperty(6));
		
		print();
		resetArray();
	}
	
	public static void addProperty(int row, Property property, int propertyIndex) {
		addLargeCard(row, property.getField().getColour().getCode(), property.getAreaName().toUpperCase(), colourOfOwner(property), colourOnProperty(propertyIndex), upgrades(property), property.getAreaCost(), property.getRentCost());
	}
	
	/**
	 * returns string of colour of person that owns the property or NONE if no one owns the property
	 * @param property
	 * @return
	 */
	public static String colourOfOwner(Property property) {
		if (property.isPurchasable()== false) {
			return property.getOwner().getColour().getCode();
		}
		return "NONE";
	}
	
	/**
	 * NEED TO FIX THIS
	 * returns string of colour of person that is currently on the property, or NONE if no one is on the property
	 * @param propertyIndex
	 * @return
	 */
	public static String colourOnProperty(int propertyIndex) {
		for(Player player: MainMenu.players) {
			if (player.getCurrentLocationIndex() == propertyIndex) {
				return player.getColour().getCode();
			}
		}
		return "NONE";
	}
	
	/**
	 * returns int of number of upgrades currently on property
	 * @param property
	 * @return
	 */
	public static int upgrades(Property property) {
		return property.getUpgradeStatus();
	}

	/**
	 * prints the entire array, if blank then just prints line
	 * 
	 */
	public static void print() {

		for (int x = 0; x < MAXSIZE; x++) { // goes through the whole screen
			// if there is stuff in the array list to print, then print it otherwise just
			// printline
			if (x < displayText.size()) {
				System.out.println(displayText.get(x));
			} else {
				System.out.println();
			}
		}

	}

	/**
	 * resets the array so it doesnt do something weird next time
	 */
	public static void resetArray() {
		displayText.clear();
		for (int x = 0; x < MAXSIZE; x++) {
			displayText.add("");
		}
	}

	/**
	 * display card for free tiles
	 * @param row
	 * @param text
	 */
	public static void addLargeCardTextOnly(int row, String text, String playerColour) {
		StringBuilder line = new StringBuilder();

		for (int y = 0; y < HEIGHT; y++) {
			line.setLength(0);
			line.append(displayText.get(y + row));
			switch (y) {
			case 0:
			case 12: // if first line or last
				line.append(" ");
				for (int x = 0; x < WIDTH - 2; x++) {
					line.append("-");
				}
				line.append(" ");
				break;

			case 6:
				line.append("|");
				for (int x = 0; x < WIDTH - 2; x++) {
					if (!(x > (text.length() - 1))) {
						line.append(text.charAt(x));
					} else {
						line.append(" ");

					}
				}
				line.append("|");
				break;
			case 9: // player currently on tile
				line.append("|");
				for (int x = 1; x < WIDTH - 1; x++) {
					if (x == (WIDTH / 2) && !playerColour.equals("NONE")) {
						line.append(iconColour("X", playerColour));
					} else {
						line.append(" ");
					}
				}
				line.append("|");
				break;
			
			default:// empty row
				line.append("|");
				for (int x = 1; x < WIDTH - 1; x++) {
					line.append(" ");
				}
				line.append("|");
				break;
			}
			line.append(" ");
			displayText.set(row + y, line.toString());
		}
	}

	public static void addLargeCard(int row, String tileColour, String title, String ownedColour,
			String playerColour, int houses, int cost, int rent) {
		StringBuilder line = new StringBuilder();
		int width = WIDTH;
		int height = HEIGHT;

		// each row
		for (int y = 0; y < height; y++) {
			line.setLength(0);
			line.append(displayText.get(y + row));

			switch (y) {
			case 0:
			case 12: // if first line or last
				line.append(" ");
				for (int x = 0; x < width - 2; x++) {
					line.append("-");
				}
				line.append(" ");
				break;

			case 1: // if second line, forth line, thick colour line, field colour
			case 3:
				line.append("|");
				for (int x = 1; x < width - 1; x++) {
					line.append(iconColour(MEDIUMSHADE, tileColour));
				}
				line.append("|");
				break;

			case 2: // title line
				line.append(formatLine(title));
				break;

			case 4: // houses
				line.append(formatLine("Upgraded " + houses + " times"));
				break;

			case 6: // cost
				line.append(formatLine("Purchase cost: $" + cost));
				break;

			case 7: // rent value
				line.append(formatLine("Rent: $" + rent));
				break;

			case 9: // player currently on tile
				line.append("|");
				for (int x = 1; x < width - 1; x++) {
					if (x == (width / 2) && !playerColour.equals("NONE")) {
						line.append(iconColour("X", playerColour));
					} else {
						line.append(" ");
					}
				}
				line.append("|");
				break;

			case 11: // colour of player that owns tile
				line.append("|");
				for (int x = 1; x < width - 1; x++) {
					if (!ownedColour.equals("NONE")) {
						line.append(iconColour(LIGHTSHADE, ownedColour));
					} else {
						line.append(" ");
					}
				}
				line.append("|");
				break;

			default:// empty row
				line.append("|");
				for (int x = 1; x < width - 1; x++) {
					line.append(" ");
				}
				line.append("|");
				break;
			}

			line.append(" "); // extra space at the end for padding
			displayText.set(row + y, line.toString());
		}

	}
	
	/**
	 * adds a custom blank space
	 * @param row - what row to start on
	 * @param amount - how many
	 * @param length - width of the space
	 * @param height - height of the space
	 */
	public static void addBlankSpaceCustom(int row, int amount, int length, int height) {
		String line;
		for (int z = 0; z < amount; z++) {
			for (int x = row; x < row + height; x++) {
				line = displayText.get(x);
				for (int y = 0; y < length; y++) {
					line = line + " ";
				}
				line = line + " ";
				displayText.set(x, line);
			}
		}

	}

	/**
	 * format line
	 * 
	 * @param text
	 * @return
	 */
	public static String formatLine(String text) {
		StringBuilder line = new StringBuilder();

		line.append("|");
		for (int x = 0; x < WIDTH - 2; x++) {
			if (!(x > (text.length() - 1))) {
				line.append(text.charAt(x));
			} else {
				line.append(" ");
			}
		}
		line.append("|");
		return line.toString();
	}
	
	/**
	 * prints icon at a specific colour
	 * @param icon
	 * @param colour
	 * @return
	 */
	public static String iconColour(String icon, String colour) {
		String result = colour;
		result = result + icon;
		result = result + Colour.RESET.getCode();
		return result;
	}

}
