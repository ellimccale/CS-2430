/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Deck.java
 * Description: A shuffled Chance or Community Chest deck with a draw pile
 *              and a discard pile. Cards are drawn from the top, used cards
 *              go to the discard pile, and the discard pile is reshuffled
 *              into a new draw pile when the draw pile runs out.
 */
package main.monopoly;

import static main.monopoly.MonopolyData.CHANCE_GET_OUT_OF_JAIL_FREE;
import static main.monopoly.MonopolyData.CHANCE_SEND_TO_JAIL;
import static main.monopoly.MonopolyData.CHANCE_TARGETS;
import static main.monopoly.MonopolyData.CHANCE_TEXT;
import static main.monopoly.MonopolyData.COMMUNITY_CHEST_GET_OUT_OF_JAIL_FREE;
import static main.monopoly.MonopolyData.COMMUNITY_CHEST_SEND_TO_JAIL;
import static main.monopoly.MonopolyData.COMMUNITY_CHEST_TARGETS;
import static main.monopoly.MonopolyData.COMMUNITY_CHEST_TEXT;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * One deck of Chance or Community Chest cards.
 * <p>
 * <b>Where each card is.</b> Every card is always in exactly one of three
 * places: the draw pile, the discard pile, or the player's hand. Only the Get
 * Out of Jail Free card can be in the player's hand. So the two piles together
 * always hold 16 cards, or 15 while the player holds this deck's Get Out of
 * Jail Free card.
 * <p>
 * <b>Card flow.</b>
 * <ul>
 * <li>{@link #draw()} takes the top card. A normal card goes straight to the
 * discard pile. A Get Out of Jail Free card goes to neither pile, because the
 * player now holds it.</li>
 * <li>{@link #returnCard(Card)} puts a used Get Out of Jail Free card on the
 * discard pile.</li>
 * <li>When the draw pile is empty, the discard pile becomes the new draw pile
 * and is shuffled.</li>
 * </ul>
 */
public final class Deck {

	private static final int SIZE = 16;

	private final Random random;

	private final List<Card> drawPile;
	private final List<Card> discardPile;

	private Card heldJailCard;

	/**
	 * Creates a deck from the given cards and shuffles it.
	 *
	 * @param cards  the cards in the deck
	 * @param random the simulation's seeded generator, used for this shuffle and
	 *               every reshuffle
	 */
	public Deck(List<Card> cards, Random random) {
		this.random = random;
		this.drawPile = new ArrayList<>(cards);
		this.discardPile = new ArrayList<>();

		Collections.shuffle(drawPile, this.random);
	}

	/**
	 * Creates a shuffled 16-card Chance deck from the Chance arrays in
	 * {@link MonopolyData}.
	 *
	 * @param random the simulation's seeded generator
	 * @return a new, shuffled Chance deck
	 */
	// @formatter:off
	public static Deck chance(Random random) {
		return build(
			CHANCE_TEXT,
			CHANCE_TARGETS,
			CHANCE_GET_OUT_OF_JAIL_FREE,
			CHANCE_SEND_TO_JAIL,
			random
		);
	}
	// @formatter:on

	/**
	 * Creates a shuffled 16-card Community Chest deck from the Community Chest
	 * arrays in {@link MonopolyData}.
	 *
	 * @param random the simulation's seeded generator
	 * @return a new, shuffled Community Chest deck
	 */
	// @formatter:off
	public static Deck communityChest(Random random) {
		return build(
			COMMUNITY_CHEST_TEXT,
			COMMUNITY_CHEST_TARGETS,
			COMMUNITY_CHEST_GET_OUT_OF_JAIL_FREE,
			COMMUNITY_CHEST_SEND_TO_JAIL,
			random
		);
	}
	// @formatter:on

	/**
	 * Builds a deck from four parallel arrays, where index {@code i} in each array
	 * describes the same card.
	 *
	 * @param text    printed text of each card
	 * @param targets movement data of each card
	 * @param gojf    Get Out of Jail Free flag of each card
	 * @param jail    send-to-jail flag of each card
	 * @param random  the simulation's seeded generator
	 * @return a new, shuffled deck of {@code SIZE} cards
	 */
	// @formatter:off
	private static Deck build(
		String[] text,
		int[][] targets,
		boolean[] gojf,
		boolean[] jail,
		Random random
	) {
		List<Card> cards = new ArrayList<>();

		for (int i = 0; i < SIZE; i++) {
			Card card = new Card(text[i], targets[i], gojf[i], jail[i]);
			cards.add(card);
		}

		return new Deck(cards, random);
	}
	// @formatter:on

	/**
	 * Draws the top card.
	 * <p>
	 * If the draw pile is empty, the discard pile is first moved into the draw pile
	 * and shuffled. The deck cannot run out completely: a single player holds at
	 * most one card from it, so at least 15 cards are always in the two piles.
	 *
	 * @return the card drawn
	 */
	public Card draw() {
		if (drawPile.isEmpty()) {
			drawPile.addAll(discardPile);
			Collections.shuffle(drawPile, this.random);
			discardPile.clear();
		}

		Card card = drawPile.remove(drawPile.size() - 1);

		if (!card.getOutOfJailFree()) {
			discardPile.add(card);
		} else {
			heldJailCard = card;
		}

		return card;
	}

	/**
	 * Returns a used Get Out of Jail Free card to this deck's discard pile. It goes
	 * back into play at the next reshuffle.
	 *
	 * @throws IllegalStateException if the player is not holding this deck's Get
	 *                               Out of Jail Free card, which would mean the
	 *                               turn engine and the deck disagree
	 */
	public void returnJailCard() {
		if (heldJailCard == null) {
			throw new IllegalStateException("This deck's Get Out of Jail Free card is not held by the player");
		}

		discardPile.add(heldJailCard);
		heldJailCard = null;
	}

}
