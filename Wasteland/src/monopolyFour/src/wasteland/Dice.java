package monopolyFour.src.wasteland;

import java.util.Random;

/**
 * @author Thomas
 * Contains methods for rolling d6's
 */
public class Dice {
	private static final int MAX_ROLL = 6;
	private static final int MIN_ROLL = 1;

//	/**
//	 * Main method testing other methods
//	 * 
//	 * @param args 
//	 */
//	public static void main(String[] args) {
//		System.out.println(rollDice());
//		System.out.println(rollTwoDiceAndAdd());
//	}

	/**
	 * roll a single d6
	 * 
	 * @return
	 */
	public static int rollDSix() {
		int diceRoll;

		Random random = new Random();

		// Generates number between MIN_ROLL and MAX_ROLL (inclusive)
		diceRoll = random.nextInt(MAX_ROLL - MIN_ROLL + 1) + MIN_ROLL;

		// System.out.println(diceRoll);
		return diceRoll;
	}

	/**
	 * roll twp d6 and combine
	 * 
	 * @return
	 */
	public static int rollTwoDSix() {
		int rollOne, rollTwo;

		rollOne = rollDSix();
		rollTwo = rollDSix();
		System.out.println("Rolled " + rollOne + " + " + rollTwo);

		return rollOne + rollTwo;

	}
}
