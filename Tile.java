/**
 * 
 */
package stp_abstract;

/**
 * creation of abstract class to handle areas and
 * @author matthew
 */
public abstract class Tile {
	
	//initialising variables - protected variables mean that child classes can call these, meaning getters aren't required
	protected String areaName;
	protected static boolean purchasable;
	
	
	//constructor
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


	//display all info method - abstract to be overriden 
	public abstract void displayInfo();
		
	
	}
	
	

