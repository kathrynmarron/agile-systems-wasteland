/**
 * 
 */
package Apocalyspe;

/**
 * 
 */
public class Player {
	
	//These are constants for the starting balance 
	
	private final int STARTING_BALANCE = 100;
	private final int ZER0_BALANCE = 0;
	
	
	
	
	
	//Variables for the properties
	private String playerName;
	private int currentBalance;
	private int playerIndex;
	private int currentLocationIndex;
	
	//Default constructor for the player class
	public Player () {
		
	}

	//Constructor with Args for the player class
	public Player(String playerName, int currentBalance, int playerIndex, int currentLocationIndex) {
		super();
		this.playerName = playerName;
		this.currentBalance = currentBalance;
		this.playerIndex = playerIndex;
		this.currentLocationIndex = currentLocationIndex;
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


	public void setCurrentBalance(int CurrentBalance) {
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
	
	
	//Generic method for adding funds from the player's balance
	public void addPlayerBalance(int balanceToAdd) {
		currentBalance = currentBalance + balanceToAdd;
		
	}
	
	
	//Generic method for removing balance from a player's balance
	public void removePlayerBalance(int balanceToRemove) {
		currentBalance = currentBalance - balanceToRemove;
	}
	
	
	//Generic method for setting the balance
	public void setPlayerStartingBalance() {
		currentBalance = STARTING_BALANCE;
	}
	
	//Checks if the player has hit 0 in their balance
	public boolean isMoneyNotZero() {
		if (currentBalance <= ZER0_BALANCE) {
			return true;
		}
		return false;
		
	}

}
