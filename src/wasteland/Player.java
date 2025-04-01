/**
 * 
 */
package wasteland;

import java.util.ArrayList;


/**
 * @author James
 * @author Matthew
 * concrete base class for player 
 */
public class Player {

	// constants for the starting balance

	private final int STARTING_BALANCE = 100;
	private final int ZER0_BALANCE = 0;
	
	private ArrayList <Property> ownedProperty;
	
	

	// variables for the properties
	private String playerName;
	private int currentBalance;
	private int playerIndex;
	private int currentLocationIndex;
	private Colour colour;
	
	private boolean playing = true;

	/**
	 * default constructor for the player class
	 */
	
	public Player() {

	}

	
	/**
	 * constructor with args for the player class
	 * @param playerName
	 * @param currentBalance
	 * @param playerIndex
	 * @param currentLocationIndex
	 */
	public Player(String playerName, int currentBalance, int playerIndex, int currentLocationIndex, Colour colour) {
		super();
		this.playerName = playerName;
		this.currentBalance = currentBalance;
		this.playerIndex = playerIndex;
		this.currentLocationIndex = currentLocationIndex;
		this.ownedProperty = new ArrayList<>();
		this.colour = colour;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public int getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(int currentBalance) {
		this.currentBalance = currentBalance;
	}

	public int getPlayerIndex() {
		return playerIndex;
	}

	public void setPlayerIndex(int playerIndex) {
		this.playerIndex = playerIndex;
	}

	public int getCurrentLocationIndex() {
		return currentLocationIndex;
	}

	public void setCurrentLocationIndex(int currentLocationIndex) {
		this.currentLocationIndex = currentLocationIndex;
	}
	


	/**
	 * @return the playing
	 */
	public boolean isPlaying() {
		return playing;
	}


	/**
	 * @param playing the playing to set
	 */
	public void setPlaying(boolean playing) {
		this.playing = playing;
	}


	// generic method for adding funds from the player's balance
	public void addPlayerBalance(int balanceToAdd) {
		currentBalance = currentBalance + balanceToAdd;

	}
	
	/**
	 * 
	 * @param property
	 */
	public void addProperty(Property property){
		this.ownedProperty.add(property);
	}
	
	
	/**
	 * 
	 * @param property
	 */
	public void removeProperty(Property property){
		this.ownedProperty.remove(property);
	}

	
	/**
	 * @return the ownedProperty
	 */
	public ArrayList<Property> getOwnedProperty() {
		return ownedProperty;
	}


	/**
	 * @param sets the owned properties
	 */
	public void setOwnedProperty(ArrayList<Property> ownedProperty) {
		this.ownedProperty = ownedProperty;
	}


	/**
	 * generic method for removing balance from a player's balance
	 * @param balanceToRemove
	 */
	public void removePlayerBalance(int balanceToRemove) {
		currentBalance = currentBalance - balanceToRemove;
		moneyIsZero();
	}

	/**
	 * 
	 */
	public void setPlayerStartingBalance() {
		currentBalance = STARTING_BALANCE;
	}
	
	/**
	 * check if balance has gone below zero and call bankruptcy
	 */
	public void moneyIsZero() {
		if (currentBalance < ZER0_BALANCE) {
			bankruptcy();
		}
	}
	
	// Method to explain bankruptcy
    public void bankruptcy() {
    	int returnValue = 0;
    	
    	if(currentBalance <= ZER0_BALANCE && ownedProperty.size() != 0) {
    		System.out.println(playerName +" is bankrupt - your assets are being liquidated!");
    		for(Property property : ownedProperty) {
    			property.setUpgradeStatus(0);
    			property.setPurchasable(true);
    			property.setOwner(null); //might need testing of this....??
    			returnValue += property.getAreaCost()/2;
    		}
    		ownedProperty.clear();
    		currentBalance = returnValue;
    		moneyIsZero();
 
    	} else if (currentBalance <= ZER0_BALANCE && ownedProperty.size()==0) {
    		System.out.println(Colour.RED.getCode() + playerName +" is bankrupt - you are out!" + Colour.RESET.getCode());
    		//remember to remove player from the player index
    		
    		//Come back to this!
    		Controller.removePlayer(this);
    	}

    }


	public Colour getColour() {
		return colour;
	}


	public void setColour(Colour colour) {
		this.colour = colour;
	}
	
	/**
	 * @author Claire
	 * prints to console players current balance
	 * @param player whose currency is to be displayed
	 */
	public void printCurrentBalance() {
		System.out.println(this.getPlayerName() + "'s current balance is : $" + this.getCurrentBalance());
	}

	

}