/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Card.java
 * Description: A single Chance or Community Chest card: its printed text
 *              and the effect it has on the player's position or jail
 *              status.
 */
package main.monopoly;

/**
 * One Chance or Community Chest card.
 *
 * @param text             the card's printed text
 * @param targets          board positions or a step count that describe the
 *                         card's movement
 * @param getOutOfJailFree {@code true} if the player keeps this card to use
 *                         later instead of discarding it
 * @param sendToJail       {@code true} if this card sends the player to Jail
 */
// @formatter:off
public record Card(
	String text,
	int[] targets,
	boolean getOutOfJailFree,
	boolean sendToJail
) {}
// @formatter:on
