/**
 * 
 */
package stp_abstract;

/**
 * class to set up the Pass Go tile
 * @author matthew
 * 
 */
public class TheRefuge extends Tile {
	
	//initialising variables
		private int areaCost;
		private int upgradeCost;
		private String areaDescription;
		private boolean owner;
		private Field field; //comes from separate class field
		private int rentBaseCost;
		private int rentCost;
		private int upgradeStatus; //can be enum but setting as int for now
		private int maxRent;
		private int maxUpgrades;

	//constructor
		public TheRefuge (String areaName,int areaCost, String areaDescription, int upgradeCost, boolean owner, Field field, int rentBaseCost, int rentCost, int upgradeStatus, int maxRent, int maxUpgrades) {
			super(areaName, purchasable);
			this.areaCost = areaCost;
			this.upgradeCost = upgradeCost;
			this.areaDescription = areaDescription;	
			this.owner = owner;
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
	 * @return the owner
	 */
	public boolean getOwner() {
		return owner;
	}



	/**
	 * @param owner the owner to set
	 */
	public void setOwner(boolean owner) {
		this.owner = owner;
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
	 * @param sets the max upgrades
	 */
	public void setMaxUpgrades(int maxUpgrades) {
		this.maxUpgrades = maxUpgrades;
	}

	//method to display information for PassGo tile - override from tile class
	@Override
	public void displayInfo() {
		System.out.println("\n--- Property Info ---");
	    System.out.println("Property name: " + getAreaName());
	    System.out.println("Description: "+getAreaDescription());
	    System.out.println("Cost: " + getAreaCost());
	    System.out.println("Upgrade Cost: " + getUpgradeCost());
	    System.out.println("Purchasable: " + isPurchasable());
	    System.out.println("Owner: " + getOwner());
	    System.out.println("Field: " + getField());
	    System.out.println("Base Rent: " + getRentBaseCost());
	    System.out.println("Rent Cost(current): " + getRentCost());
	    System.out.println("Upgrade Status: " + getUpgradeStatus());
	    System.out.println("Max Rent: " + getMaxRent());
	    System.out.println("Max Upgrades: " + getMaxUpgrades());
	    
	}
	
	

}
