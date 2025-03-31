package wasteland;

import java.util.Random;

/**
 * @author Thomas
 * Contains methods for rolling dice of custom no of sides
 */
public class Dice {
	private static final int MAX_ROLL = 4;
	private static final int MIN_ROLL = 1;

	/**
	 * roll a single dice of custom sides
	 * 
	 * @return
	 */
	public static int diceRoll() {
		int diceRoll;

		Random random = new Random();

		// Generates number between MIN_ROLL and MAX_ROLL (inclusive)
		diceRoll = random.nextInt(MAX_ROLL - MIN_ROLL + 1) + MIN_ROLL;

		// System.out.println(diceRoll);
		return diceRoll;
	}

	/**
	 * roll two dice and combine
	 * 
	 * @return
	 */
	public static int roll2Dice() {
		int rollOne, rollTwo;

		rollOne = diceRoll();
		rollTwo = diceRoll();
		System.out.println("Rolled " + rollOne + " + " + rollTwo);

		return rollOne + rollTwo;

	}
}
