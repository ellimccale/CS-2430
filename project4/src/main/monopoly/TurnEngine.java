/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        TurnEngine.java
 * Description: Plays single-player Monopoly turns under the classic rules
 *              (without money) and counts where the player lands. Handles
 *              dice movement, doubles and the three-doubles rule, the Go To
 *              Jail square, Chance and Community Chest cards (including
 *              chained cards), and leaving Jail under Strategy A or B.
 */
package main.monopoly;

import main.monopoly.Dice.Roll;

/**
 * Runs turns for one player and records a landing count for each square.
 * <p>
 * <b>Counting.</b> One landing is recorded for every dice roll that moves the
 * player, on the square where the player ends up after every effect of that
 * roll is resolved (Go To Jail, cards, and card chains). Two cases record a
 * landing without a move: a third consecutive double (the player goes straight
 * to Jail) and a failed Strategy B attempt to roll doubles in Jail (the turn
 * ends in Jail). Square 30 is never counted, because landing there always ends
 * on square 10. Every landing increments both {@code counts} and
 * {@code totalMoves}, so the counts always add up to {@code totalMoves}.
 * <p>
 * <b>Call structure.</b> {@link #takeTurn()} handles a turn in Jail with
 * {@code handleJailTurn()} if needed, then plays a normal turn with
 * {@code playNormalTurn()}. Each roll that moves the player goes through
 * {@code moveAndResolve()}, which uses {@code resolveSquare()} and
 * {@code applyCard()} to apply the square's effect before recording the
 * landing.
 * <p>
 * <b>Jail strategies.</b> All the differences between Strategy A and Strategy B
 * are in {@code handleJailTurn()}.
 */
public final class TurnEngine {

	private final Board board;
	private final Dice dice;
	private final Deck chance;
	private final Deck communityChest;
	private final JailStrategy strategy;

	private final Player player = new Player();
	private final long[] counts = new long[Board.SIZE];

	private long totalMoves;

	/**
	 * Creates a turn engine for one simulation run. The dice and both decks should
	 * share the same seeded {@link java.util.Random} so the run can be reproduced.
	 *
	 * @param board          the board
	 * @param dice           the dice
	 * @param chance         the Chance deck
	 * @param communityChest the Community Chest deck
	 * @param strategy       how the player leaves Jail
	 */
	// @formatter:off
	public TurnEngine(
		Board board,
		Dice dice,
		Deck chance,
		Deck communityChest,
		JailStrategy strategy
	) {
		this.board = board;
		this.dice = dice;
		this.chance = chance;
		this.communityChest = communityChest;
		this.strategy = strategy;
	}
	// @formatter:on

	/**
	 * Plays one complete turn.
	 * <p>
	 * If the player is in Jail, the jail strategy runs first. When it frees the
	 * player without moving them (card, paid fine), the player takes a normal turn.
	 * When the turn is already over (stayed in Jail, or escaped by rolling doubles
	 * and moved), nothing more happens.
	 */
	public void takeTurn() {
		if (this.player.isInJail() && !handleJailTurn()) {
			return;
		}

		playNormalTurn();
	}

	/**
	 * Plays a turn for a player who is not in Jail.
	 * <p>
	 * Rolls and moves, and rolls again after doubles. A third consecutive double
	 * sends the player to Jail without moving them. Landing in Jail by any route
	 * (Go To Jail square, card, or third double) ends the turn even after doubles.
	 */
	private void playNormalTurn() {
		int doubles = 0;

		while (true) {
			Roll roll = this.dice.roll();

			// Third double in one turn: straight to Jail, no move.
			if (roll.isDoubles()) {
				doubles++;

				if (doubles == 3) {
					this.player.sendToJail();
					recordLanding();
					return;
				}
			}

			moveAndResolve(roll.total());

			// Going to Jail ends the turn, even after doubles.
			// Only doubles earn another roll.
			if (this.player.isInJail() || !roll.isDoubles()) {
				return;
			}
		}
	}

	/**
	 * Handles a turn that starts in Jail, following the jail strategy.
	 * <p>
	 * In order:
	 * <ol>
	 * <li>Either strategy: if the player holds a Get Out of Jail Free card, use it,
	 * return it to its deck, and leave Jail.</li>
	 * <li>Strategy A: assume the fine is paid and leave Jail.</li>
	 * <li>Strategy B, after 3 failed attempts: assume the fine is paid and leave
	 * Jail on this (4th) turn.</li>
	 * <li>Strategy B, otherwise: roll. Doubles leave Jail and move by that roll,
	 * with no extra roll. No doubles count as a failed attempt, and the turn ends
	 * in Jail (recorded as a landing on square 10).</li>
	 * </ol>
	 *
	 * @return {@code true} if the player is free and should now take a normal turn;
	 *         {@code false} if the turn is already over
	 */
	private boolean handleJailTurn() {
		// Either strategy: use a held card first.
		if (this.player.hasJailCard()) {
			boolean isChance = this.player.useJailCard();

			if (isChance) {
				this.chance.returnJailCard();
			} else {
				this.communityChest.returnJailCard();
			}

			this.player.releaseFromJail();
			return true;
		}

		// Strategy A: pay and leave right away.
		// Strategy B from here on. After 3 failed attempts, pay and leave.
		if ((this.strategy == JailStrategy.A_IMMEDIATE) || (this.player.getJailTurns() == 3)) {
			this.player.releaseFromJail();
			return true;
		}

		// Strategy B: try for doubles.
		Roll roll = this.dice.roll();

		if (roll.isDoubles()) {
			// Escaped: move by this roll; doubles here do not give another roll.
			this.player.releaseFromJail();
			moveAndResolve(roll.total());
			return false;
		} else {
			// Failed: the turn ends in Jail.
			this.player.addFailedJailAttempt();
			recordLanding();
			return false;
		}
	}

	/**
	 * Moves the player by a dice total, applies the effects of the square they
	 * reach, and records the final square as one landing.
	 *
	 * @param steps the dice total
	 */
	private void moveAndResolve(int steps) {
		int before = this.player.getPosition();
		int next = this.board.advance(before, steps);

		this.player.setPosition(next);

		resolveSquare();
		recordLanding();
	}

	/**
	 * Applies the effect of the player's current square, repeating until the player
	 * stops on a square with nothing more to do.
	 * <ul>
	 * <li>Go To Jail: send the player to Jail and stop.</li>
	 * <li>Chance or Community Chest: draw and apply a card. If the card moved the
	 * player, check the new square on the next pass; this handles chains such as
	 * Chance 36 → "Go Back 3 Spaces" → Community Chest 33.</li>
	 * <li>Any other square: stop.</li>
	 * </ul>
	 * The loop also stops when a card sends the player to Jail or leaves them in
	 * place (money and Get Out of Jail Free cards).
	 */
	private void resolveSquare() {
		while (true) {
			int before = this.player.getPosition();
			SquareType type = board.typeOf(before);

			switch (type) {
			case SquareType.GO_TO_JAIL -> {
				this.player.sendToJail();
				return;
			}
			case SquareType.CHANCE -> applyCard(this.chance.draw(), true);
			case SquareType.COMMUNITY_CHEST -> applyCard(this.communityChest.draw(), false);
			default -> {
				return;
			}
			}

			if (this.player.isInJail() || this.player.getPosition() == before) {
				return;
			}
		}
	}

	/**
	 * Applies one card's effect to the player, in a fixed order. Go to Jail comes
	 * before the movement checks because those cards also have {@code {JAIL}} as a
	 * target. Get Out of Jail Free comes before the empty-target check because
	 * those cards also have no targets.
	 *
	 * @param card       the card just drawn
	 * @param fromChance {@code true} if the card came from the Chance deck
	 */
	private void applyCard(Card card, boolean fromChance) {
		int[] targets = card.targets();
		int position = this.player.getPosition();

		if (card.sendToJail()) {
			// Chance 10, Community Chest 5
			this.player.sendToJail();
		} else if (card.getOutOfJailFree()) {
			// Chance 8, Community Chest 4: the player keeps the card
			this.player.receiveJailCard(fromChance);
		} else if (targets.length == 0) {
			// Money card, nothing to do
		} else if (targets.length > 1) {
			// Nearest railroad (Chance 4, 5) or nearest utility (Chance 6)
			this.player.setPosition(this.board.nearest(position, targets));
		} else if (targets[0] < 0) {
			// Go Back 3 Spaces (Chance 9)
			this.player.setPosition(this.board.advance(position, targets[0]));
		} else {
			// Advance to a named square (Boardwalk, Go, Illinois, St. Charles,
			// Reading Railroad)
			this.player.setPosition(targets[0]);
		}
	}

	/**
	 * Records one landing on the player's current square.
	 */
	private void recordLanding() {
		this.counts[this.player.getPosition()]++;
		this.totalMoves++;
	}

	/**
	 * Returns a copy of the landing counts, indexed by board position. A copy is
	 * returned so a saved snapshot does not change as more turns are played.
	 *
	 * @return landing count for each of the 40 squares
	 */
	public long[] getCounts() {
		return this.counts.clone();
	}

	/**
	 * Returns the total number of landings recorded.
	 *
	 * @return total landings so far
	 */
	public long getTotalMoves() {
		return this.totalMoves;
	}

}