/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Dice.java
 * Description: Rolls two six-sided dice using the simulation's seeded
 *              random number generator.
 */
package main.monopoly;

import java.util.Random;

/**
 * A pair of fair six-sided dice.
 */
public final class Dice {

	private final Random random;

	/**
	 * The result of one roll of both dice.
	 *
	 * @param die1 value of the first die, 1 to 6
	 * @param die2 value of the second die, 1 to 6
	 */
	public record Roll(int die1, int die2) {

		/**
		 * Returns the number of squares this roll moves the player.
		 *
		 * @return the sum of both dice, 2 to 12
		 */
		public int total() {
			return die1 + die2;
		}

		/**
		 * Reports whether both dice show the same value. Doubles let the player roll
		 * again, count toward the three-doubles-to-Jail rule, and release the player
		 * from Jail under Strategy B.
		 *
		 * @return {@code true} if both dice match
		 */
		public boolean isDoubles() {
			return die1 == die2;
		}

	}

	/**
	 * Creates a pair of dice that roll using the given generator.
	 *
	 * @param random the simulation's seeded generator
	 */
	public Dice(Random random) {
		this.random = random;
	}

	/**
	 * Rolls both dice.
	 * <p>
	 * Each die is rolled on its own with {@code random.nextInt(6) + 1}.
	 * {@code nextInt(6)} returns 0 to 5 with equal probability, so each face from 1
	 * to 6 is equally likely.
	 *
	 * @return the values of both dice
	 */
	public Roll roll() {
		return new Roll(random.nextInt(6) + 1, random.nextInt(6) + 1);
	}

}
