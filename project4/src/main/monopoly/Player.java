/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Player.java
 * Description: The state of the single simulated player: board position,
 *              whether they are in Jail, how many doubles attempts they
 *              have used in Jail, and which Get Out of Jail Free cards
 *              they hold.
 */
package main.monopoly;

import static main.monopoly.MonopolyData.GO;
import static main.monopoly.MonopolyData.JAIL;

/**
 * The simulated player's state.
 */
public final class Player {

	private int position;
	private boolean inJail;
	private int jailTurns;
	private boolean hasChanceJailCard;
	private boolean hasChestJailCard;

	public Player() {
		this.position = GO;
		this.inJail = false;
		this.jailTurns = 0;
		this.hasChanceJailCard = false;
		this.hasChestJailCard = false;
	}

	/**
	 * Returns the player's current square.
	 *
	 * @return board position, 0 to 39
	 */
	public int getPosition() {
		return this.position;
	}

	/**
	 * Moves the player to a square. Used for dice and card movement. Use
	 * {@link #sendToJail()} instead when the player goes to Jail.
	 *
	 * @param position board position, 0 to 39
	 */
	public void setPosition(int position) {
		this.position = position;
	}

	/**
	 * Reports whether the player is in Jail, as opposed to just visiting square 10.
	 *
	 * @return {@code true} if the player is in Jail
	 */
	public boolean isInJail() {
		return this.inJail;
	}

	/**
	 * Returns the number of failed doubles attempts in the current stay in Jail.
	 * Strategy B pays and leaves once this reaches 3.
	 *
	 * @return failed attempts so far, 0 to 3
	 */
	public int getJailTurns() {
		return this.jailTurns;
	}

	/**
	 * Puts the player in Jail: moves them to square 10, marks them as in Jail, and
	 * resets the attempt count.
	 */
	public void sendToJail() {
		this.position = JAIL;
		this.inJail = true;
		this.jailTurns = 0;
	}

	/**
	 * Takes the player out of Jail. The player stays on square 10 and moves on with
	 * their next roll. Resets the attempt count.
	 */
	public void releaseFromJail() {
		this.inJail = false;
		this.jailTurns = 0;
	}

	/**
	 * Records one failed attempt to roll doubles in Jail (Strategy B only).
	 */
	public void addFailedJailAttempt() {
		this.jailTurns++;
	}

	/**
	 * Gives the player a Get Out of Jail Free card they just drew. Only the flag
	 * for that card's deck is set; a card already held from the other deck is kept.
	 *
	 * @param fromChance {@code true} if the card came from the Chance deck,
	 *                   {@code false} if it came from Community Chest
	 */
	public void receiveJailCard(boolean fromChance) {
		if (fromChance) {
			this.hasChanceJailCard = true;
			return;
		}

		this.hasChestJailCard = true;
	}

	/**
	 * Reports whether the player holds at least one Get Out of Jail Free card.
	 *
	 * @return {@code true} if either card is held
	 */
	public boolean hasJailCard() {
		return this.hasChanceJailCard || this.hasChestJailCard;
	}

	/**
	 * Uses one held Get Out of Jail Free card, preferring the Chance card if both
	 * are held. The caller returns the card to the matching deck with
	 * {@link Deck#returnJailCard()}.
	 *
	 * @return {@code true} if the Chance card was used, {@code false} if the
	 *         Community Chest card was used
	 * @throws IllegalStateException if the player holds no card, which would mean
	 *                               the turn engine has a bug
	 */
	public boolean useJailCard() {
		if (!hasJailCard()) {
			throw new IllegalStateException("This player does not hold a Get Out of Jail Free card");
		}

		if (this.hasChanceJailCard) {
			this.hasChanceJailCard = false;
			return true;
		}

		this.hasChestJailCard = false;
		return false;
	}

}