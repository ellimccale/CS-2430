/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Board.java
 * Description: Represents the 40-square classic Monopoly board.
 */
package main.monopoly;

import static main.monopoly.MonopolyData.BOARD_SQUARES;
import static main.monopoly.MonopolyData.SQUARE_TYPES;

/**
 * The Monopoly board as a fixed ring of 40 squares, numbered 0 (Go) through 39
 * (Boardwalk).
 */
public final class Board {

	public static final int SIZE = 40;

	/**
	 * Creates the board and checks that the square data in {@link MonopolyData} has
	 * exactly one name and one type for each of the 40 squares.
	 *
	 * @throws IllegalStateException if {@code BOARD_SQUARES} or
	 *                               {@code SQUARE_TYPES} does not have exactly
	 *                               {@code SIZE} entries
	 */
	public Board() {
		if (BOARD_SQUARES.length != SIZE || SQUARE_TYPES.length != SIZE) {
			throw new IllegalStateException("BOARD_SQUARES or SQUARE_TYPES constants are not the right size");
		}
	}

	/**
	 * Returns the display name of a square, for example
	 * {@code "(Red) Illinois Avenue"}.
	 *
	 * @param index board position, 0 to 39
	 * @return the square's name
	 * @throws IndexOutOfBoundsException if {@code index} is outside 0 to 39
	 */
	public String nameOf(int index) {
		if (index < 0 || index >= SIZE) {
			throw new IndexOutOfBoundsException(
					"Index " + index + " is out of bounds for BOARD_SQUARES of size " + SIZE);
		}

		return BOARD_SQUARES[index];
	}

	/**
	 * Returns the type of a square.
	 *
	 * @param index board position, 0 to 39
	 * @return the square's {@link SquareType}
	 * @throws IndexOutOfBoundsException if {@code index} is outside 0 to 39
	 */
	public SquareType typeOf(int index) {
		if (index < 0 || index >= SIZE) {
			throw new IndexOutOfBoundsException(
					"Index " + index + " is out of bounds for SQUARE_TYPES of size " + SIZE);
		}

		return SQUARE_TYPES[index];
	}

	/**
	 * Moves a number of steps around the board and returns where the player ends
	 * up, wrapping past Go in either direction.
	 * <p>
	 * Examples: {@code advance(39, 2)} returns 1 (past Go to Mediterranean Avenue);
	 * {@code advance(7, -3)} returns 4 ("Go Back 3 Spaces" from Chance to Income
	 * Tax).
	 *
	 * @param from  starting board position, 0 to 39
	 * @param steps squares to move; positive moves forward (dice rolls), negative
	 *              moves backward ("Go Back 3 Spaces")
	 * @return the new board position, 0 to 39
	 */
	public int advance(int from, int steps) {
		return Math.floorMod(from + steps, SIZE);
	}

	/**
	 * Finds the first target square the player reaches by moving forward from
	 * {@code from}. If the player is already on a target, its distance is 0 and
	 * that target is returned.
	 *
	 * @param from    starting board position, 0 to 39
	 * @param targets candidate board positions, for example
	 *                {@code MonopolyData.RAILROADS} or
	 *                {@code MonopolyData.UTILITIES}
	 * @return the board position of the nearest target going forward
	 * @throws IllegalArgumentException if {@code targets} is empty
	 */
	public int nearest(int from, int[] targets) {
		if (targets.length == 0) {
			throw new IllegalArgumentException("Targets array cannot be empty");
		}

		int smallest = Integer.MAX_VALUE;
		int result = 0;

		for (int target : targets) {
			int distance = Math.floorMod(target - from, SIZE);
			if (distance < smallest) {
				smallest = distance;
				result = target;
			}
		}

		return result;
	}

	/**
	 * Reports whether a square makes the player draw a card.
	 *
	 * @param index board position, 0 to 39
	 * @return {@code true} if the square is Chance or Community Chest
	 * @throws IndexOutOfBoundsException if {@code index} is outside 0 to 39
	 */
	public boolean isCardSquare(int index) {
		if (index < 0 || index >= SIZE) {
			throw new IndexOutOfBoundsException(
					"Index " + index + " is out of bounds for SQUARE_TYPES of size " + SIZE);
		}

		return SQUARE_TYPES[index] == SquareType.CHANCE || SQUARE_TYPES[index] == SquareType.COMMUNITY_CHEST;
	}

}