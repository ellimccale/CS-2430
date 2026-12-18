/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        JailStrategy.java
 * Description: The two ways a player can leave Jail that the project
 *              compares.
 */
package main.monopoly;

/**
 * How the player leaves Jail.
 * <p>
 * Both strategies use a held Get Out of Jail Free card first, on the player's
 * first turn in Jail. They differ only when the player has no card. The
 * difference is handled in one place, {@code TurnEngine.handleJailTurn()}.
 */
public enum JailStrategy {

	/**
	 * Strategy A (Immediate Exit). Use a Get Out of Jail Free card if held;
	 * otherwise assume the $50 fine is paid. Either way the player leaves Jail on
	 * their next turn and takes a normal turn, so they never spend a full turn in
	 * Jail.
	 */
	A_IMMEDIATE,

	/**
	 * Strategy B (Try for Doubles). Use a Get Out of Jail Free card if held.
	 * Otherwise try to roll doubles for up to 3 turns:
	 * <ul>
	 * <li>Doubles: leave Jail and move by that roll, with no extra roll.</li>
	 * <li>No doubles: stay in Jail.</li>
	 * </ul>
	 * After 3 failed attempts, assume the $50 fine is paid and take a normal turn
	 * on the 4th turn. The official rules instead pay after the 3rd failed roll and
	 * move by it.
	 */
	B_TRY_DOUBLES

}
