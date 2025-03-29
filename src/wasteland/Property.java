/**
 * 
 */
package wasteland;

/**
 *  this class handles all property tiles and their info
 * @author Matthew
 * @author Kathryn
 */
public class Property extends Tile {

	// initialising variables
	private int areaCost;
	private int upgradeCost; //the cost to upgrade property to next level
	private String areaDescription;
	private Field field; // comes from separate class field
	private int rentBaseCost; // the base rent amount
	private int rentCost; //current rent cost
	private int upgradeStatus;// can be enum but setting as int for now
	private int maxRent; //UNNECESSARY WHY IS THIS STILL HERE ??
	private int maxUpgrades; //the max number of times it can be upgraded

	// Owner variable sets player object not used in constructor - set later
	private Player owner;

//constructor(s)

	/**
	 * default constructor
	 * 
	 * @param areaName
	 * @param purchasable
	 */
	public Property(String areaName, boolean purchasable) {
		super(areaName, purchasable);
	}

	/**
	 * Constructor with arguments
	 * 
	 * @param areaName
	 * @param areaCost
	 * @param areaDescription
	 * @param upgradeCost
	 * @param owner
	 * @param field
	 * @param rentBaseCost
	 * @param rentCost
	 * @param upgradeStatus
	 * @param maxRent
	 * @param maxUpgrades
	 */
	public Property(String areaName, boolean purchasable, int areaCost, String areaDescription, int upgradeCost,
			Field field, int rentBaseCost, int rentCost, int upgradeStatus, int maxRent, int maxUpgrades) {
		super(areaName, purchasable);
		this.areaCost = areaCost;
		this.upgradeCost = upgradeCost;
		this.areaDescription = areaDescription;
		this.field = field;
		this.rentBaseCost = rentBaseCost;
		this.rentCost = rentCost;
		this.upgradeStatus = upgradeStatus;
		this.maxRent = maxRent;
		this.maxUpgrades = maxUpgrades;
	}

//getters and setters

	/**
	 * @return the areaCost
	 */
	public int getAreaCost() {
		return areaCost;
	}

	/**
	 * @param areaCost the areaCost to set
	 */
	public void setAreaCost(int areaCost) {
		this.areaCost = areaCost;
	}

	/**
	 * @return the upgradeCost
	 */
	public int getUpgradeCost() {
		return upgradeCost;
	}

	/**
	 * @param upgradeCost the upgradeCost to set
	 */
	public void setUpgradeCost(int upgradeCost) {
		this.upgradeCost = upgradeCost;
	}

	/**
	 * @return the description
	 */
	public String getAreaDescription() {
		return areaDescription;
	}

	/**
	 * @param sets the description
	 */
	public void setAreaDescription(String areaDescription) {
		this.areaDescription = areaDescription;
	}

	/**
	 * @return the field
	 */
	public Field getField() {
		return field;
	}

	/**
	 * @param field the field to set
	 */
	public void setField(Field field) {
		this.field = field;
	}

	/**
	 * @return the rentBaseCost
	 */
	public int getRentBaseCost() {
		return rentBaseCost;
	}

	/**
	 * @param rentBaseCost the rentBaseCost to set
	 */
	public void setRentBaseCost(int rentBaseCost) {
		this.rentBaseCost = rentBaseCost;
	}

	/**
	 * @return the rentCost
	 */
	public int getRentCost() {
		return rentCost;
	}

	/**
	 * @param rentCost the rentCost to set
	 */
	public void setRentCost(int rentCost) {
		this.rentCost = rentCost;
	}

	/**
	 * @return the upgradeStatus
	 */
	public int getUpgradeStatus() {
		return upgradeStatus;
	}

	/**
	 * @param upgradeStatus the upgradeStatus to set
	 */
	public void setUpgradeStatus(int upgradeStatus) {
		this.upgradeStatus = upgradeStatus;
	}

	/**
	 * @return the maxRent
	 */
	public int getMaxRent() {
		return maxRent;
	}

	/**
	 * @param sets the maxRent
	 */
	public void setMaxRent(int maxRent) {
		this.maxRent = maxRent;
	}

	/**
	 * @return the maxUpgrades
	 */
	public int getMaxUpgrades() {
		return maxUpgrades;
	}

	/**
	 * @param maxUpgrades the maxUpgrades to set
	 */
	public void setMaxUpgrades(int maxUpgrades) {
		this.maxUpgrades = maxUpgrades;
	}

	// Getters and setters for owner

	/**
	 * @return the owner
	 */
	public Player getOwner() {
		return owner;
	}

	/**
	 * @param owner the owner to set
	 */
	public void setOwner(Player owner) {
		this.owner = owner;
	}

//method to display all area information for properties
	@Override
	public void displayInfo() {
		System.out.println("\n--- Property Info ---");
		System.out.println("Property name: " + getAreaName());
		System.out.println("Description: " + getAreaDescription());
		System.out.println("Cost: " + getAreaCost());
		System.out.println("Upgrade Cost: " + getUpgradeCost());
		System.out.println("Purchasable: " + isPurchasable());
		System.out.println("Owner: " + getOwner().getPlayerName());
		System.out.println("Field: " + getField());
		System.out.println("Base Rent: " + getRentBaseCost());
		System.out.println("Rent Cost(current): " + getRentCost());
		System.out.println("Upgrade Status: " + getUpgradeStatus());
		System.out.println("Max Rent: " + getMaxRent());
		System.out.println("Max Upgrades: " + getMaxUpgrades());

	}
	
	
	@Override
	/**
	 * @author Claire
	 */
	public String getAreaNameWithColour() {
		return this.field.getColour().getCode() + getAreaName() + Colour.RESET.getCode();
	}

}
