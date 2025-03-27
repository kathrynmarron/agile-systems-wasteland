/**
 * 
 */
package monopolyFour.src.wasteland;

/**
 * creation of abstract class to handle areas and
 * 
 * @author matthew
 */
public abstract class Tile {

	// initialising variables - protected variables mean that child classes can call
	// these, meaning getters aren't required
	private String areaName;
	private boolean purchasable;

	/** Abstract constructor with args 
	 * 
	 * @param areaName
	 * @param purchasable
	 */
	public Tile(String areaName, boolean purchasable) {
		this.areaName = areaName;
		this.purchasable = purchasable;
	}

	/**
	 * @return the purchasable
	 */
	public boolean isPurchasable() {
		return purchasable;
	}

	/**
	 * @param getting area name
	 */
	public String getAreaName() {
		return areaName;
	}
	
	/**
	 * @author Claire
	 * returns a string of the area name with colour and reset already applied
	 * @return
	 */
	public String getAreaNameWithColour() {
		return Colour.BOLD.getCode() + areaName + Colour.RESET.getCode();
	}

	/**
	 * @param areaName the areaName to set
	 */
	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	/**
	 * @param purchasable the purchasable to set
	 */
	public void setPurchasable(boolean purchasable) {
		this.purchasable = purchasable;
	}

	// display all info method - abstract to be overriden
	public abstract void displayInfo();

}
