/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        MonopolyData.java
 * Description: Fixed reference data for the simulation: the 40 board
 *              squares (names and types), key board positions, and the
 *              16 Chance and 16 Community Chest cards with their movement
 *              and jail effects. Based on the 2018 U.S. classic Monopoly
 *              rules and card list.
 */
package main.monopoly;

/**
 * Constant data describing the Monopoly board and card decks.
 */
public final class MonopolyData {

	public static final int GO = 0;
	public static final int JAIL = 10;

	public static final int[] RAILROADS = { 5, 15, 25, 35 };
	public static final int[] UTILITIES = { 12, 28 };

	/**
	 * Display name of each square, indexed by board position (0–39). Street
	 * properties are prefixed with their color group.
	 */
	// @formatter:off
	public static final String[] BOARD_SQUARES = {
		"Go",                              // 0
		"(Purple) Mediterranean Avenue",   // 1
		"Community Chest",                 // 2
		"(Purple) Baltic Avenue",          // 3
		"Income Tax",                      // 4
		"Reading Railroad",                // 5
		"(Light Blue) Oriental Avenue",    // 6
		"Chance",                          // 7
		"(Light Blue) Vermont Avenue",     // 8
		"(Light Blue) Connecticut Avenue", // 9
		"Jail",                            // 10
		"(Pink) St. Charles Place",        // 11
		"Electric Company",                // 12
		"(Pink) States Avenue",            // 13
		"(Pink) Virginia Avenue",          // 14
		"Pennsylvania Railroad",           // 15
		"(Orange) St. James Place",        // 16
		"Community Chest",                 // 17
		"(Orange) Tennessee Avenue",       // 18
		"(Orange) New York Avenue",        // 19
		"Free Parking",                    // 20
		"(Red) Kentucky Avenue",           // 21
		"Chance",                          // 22
		"(Red) Indiana Avenue",            // 23
		"(Red) Illinois Avenue",           // 24
		"B&O Railroad",                    // 25
		"(Yellow) Atlantic Avenue",        // 26
		"(Yellow) Ventnor Avenue",         // 27
		"Water Works",                     // 28
		"(Yellow) Marvin Gardens",         // 29
		"Go To Jail",                      // 30
		"(Green) Pacific Avenue",          // 31
		"(Green) North Carolina Avenue",   // 32
		"Community Chest",                 // 33
		"(Green) Pennsylvania Avenue",     // 34
		"Short Line",                      // 35
		"Chance",                          // 36
		"(Blue) Park Place",               // 37
		"Luxury Tax",                      // 38
		"(Blue) Boardwalk"                 // 39
	};
	// @formatter:on

	/**
	 * Type of each square, indexed by board position (0–39). Lines up with
	 * {@link #BOARD_SQUARES}.
	 */
	// @formatter:off
	public static final SquareType[] SQUARE_TYPES = {
		SquareType.GO,              // 0
		SquareType.PROPERTY,        // 1
		SquareType.COMMUNITY_CHEST, // 2
		SquareType.PROPERTY,        // 3
		SquareType.TAX,             // 4
		SquareType.RAILROAD,        // 5
		SquareType.PROPERTY,        // 6
		SquareType.CHANCE,          // 7
		SquareType.PROPERTY,        // 8
		SquareType.PROPERTY,        // 9
		SquareType.JAIL,            // 10
		SquareType.PROPERTY,        // 11
		SquareType.UTILITY,         // 12
		SquareType.PROPERTY,        // 13
		SquareType.PROPERTY,        // 14
		SquareType.RAILROAD,        // 15
		SquareType.PROPERTY,        // 16
		SquareType.COMMUNITY_CHEST, // 17
		SquareType.PROPERTY,        // 18
		SquareType.PROPERTY,        // 19
		SquareType.FREE_PARKING,    // 20
		SquareType.PROPERTY,        // 21
		SquareType.CHANCE,          // 22
		SquareType.PROPERTY,        // 23
		SquareType.PROPERTY,        // 24
		SquareType.RAILROAD,        // 25
		SquareType.PROPERTY,        // 26
		SquareType.PROPERTY,        // 27
		SquareType.UTILITY,         // 28
		SquareType.PROPERTY,        // 29
		SquareType.GO_TO_JAIL,      // 30
		SquareType.PROPERTY,        // 31
		SquareType.PROPERTY,        // 32
		SquareType.COMMUNITY_CHEST, // 33
		SquareType.PROPERTY,        // 34
		SquareType.RAILROAD,        // 35
		SquareType.CHANCE,          // 36
		SquareType.PROPERTY,        // 37
		SquareType.TAX,             // 38
		SquareType.PROPERTY         // 39
	};
	// @formatter:on

	/** Printed text of each Chance card, indexed by card number (0–15). */
	// @formatter:off
	public static final String[] CHANCE_TEXT = {
		"Advance to Boardwalk", // 0
		"Advance to Go (Collect $200)", // 1
		"Advance to Illinois Avenue. If you pass Go, collect $200", // 2
		"Advance to St. Charles Place. If you pass Go, collect $200", // 3
		"Advance to the nearest Railroad. If unowned, you may buy it from the Bank. If owned, pay owner twice the rental to which they are otherwise entitled", // 4
		"Advance to the nearest Railroad. If unowned, you may buy it from the Bank. If owned, pay owner twice the rental to which they are otherwise entitled", // 5
		"Advance token to nearest Utility. If unowned, you may buy it from the Bank. If owned, throw dice and pay owner a total ten times amount thrown.", // 6
		"Bank pays you dividend of $50", // 7
		"Get Out of Jail Free", // 8
		"Go Back 3 Spaces", // 9
		"Go to Jail. Go directly to Jail, do not pass Go, do not collect $200", // 10
		"Make general repairs on all your property. For each house pay $25. For each hotel pay $100", // 11
		"Speeding fine $15", // 12
		"Take a trip to Reading Railroad. If you pass Go, collect $200", // 13
		"You have been elected Chairman of the Board. Pay each player $50", // 14
		"Your building loan matures. Collect $150" // 15
	};
	// @formatter:on

	/**
	 * Movement for each Chance card, indexed by card number (0–15).
	 */
	// @formatter:off
	public static final int[][] CHANCE_TARGETS = {
		{ 39 },    // 0 Advance to Boardwalk
		{ GO },    // 1 Advance to Go
		{ 24 },    // 2 Advance to Illinois Avenue
		{ 11 },    // 3 Advance to St. Charles Place
		RAILROADS, // 4 nearest Railroad
		RAILROADS, // 5 nearest Railroad
		UTILITIES, // 6 nearest Utility
		{},        // 7 Bank pays you dividend
		{},        // 8 Get Out of Jail Free
		{ -3 },    // 9 Go Back 3 Spaces
		{ JAIL },  // 10 Go to Jail
		{},        // 11 Make general repairs
		{},        // 12 Speeding fine
		{ 5 },     // 13 Take a trip to Reading Railroad
		{},        // 14 Chairman of the Board
		{}         // 15 Building loan matures
	};
	// @formatter:on

	/**
	 * {@code true} for the Chance card the player keeps instead of discarding. It
	 * stays out of the deck while held and goes to the discard pile when used.
	 */
	// @formatter:off
	public static final boolean[] CHANCE_GET_OUT_OF_JAIL_FREE = {
		false, // 0
		false, // 1
		false, // 2
		false, // 3
		false, // 4
		false, // 5
		false, // 6
		false, // 7
		true,  // 8 Get Out of Jail Free
		false, // 9
		false, // 10
		false, // 11
		false, // 12
		false, // 13
		false, // 14
		false  // 15
	};
	// @formatter:on

	/**
	 * {@code true} for the Chance card that puts the player in Jail. Check this
	 * before applying the card's target.
	 */
	// @formatter:off
	public static final boolean[] CHANCE_SEND_TO_JAIL = {
		false, // 0
		false, // 1
		false, // 2
		false, // 3
		false, // 4
		false, // 5
		false, // 6
		false, // 7
		false, // 8
		false, // 9
		true,  // 10 Go to Jail
		false, // 11
		false, // 12
		false, // 13
		false, // 14
		false  // 15
	};
	// @formatter:on

	/**
	 * Printed text of each Community Chest card, indexed by card number (0–15).
	 */
	// @formatter:off
	public static final String[] COMMUNITY_CHEST_TEXT = {
		"Advance to Go (Collect $200)", // 0
		"Bank error in your favor. Collect $200", // 1
		"Doctor's fee. Pay $50", // 2
		"From sale of stock you get $50", // 3
		"Get Out of Jail Free", // 4
		"Go to Jail. Go directly to jail, do not pass Go, do not collect $200", // 5
		"Holiday fund matures. Receive $100", // 6
		"Income tax refund. Collect $20", // 7
		"It is your birthday. Collect $10 from every player", // 8
		"Life insurance matures. Collect $100", // 9
		"Pay hospital fees of $100", // 10
		"Pay school fees of $50", // 11
		"Receive $25 consultancy fee", // 12
		"You are assessed for street repair. $40 per house. $115 per hotel", // 13
		"You have won second prize in a beauty contest. Collect $10", // 14
		"You inherit $100" // 15
	};
	// @formatter:on

	/**
	 * Movement for each Community Chest card, indexed by card number (0–15). Only
	 * "Advance to Go" and "Go to Jail" move the player.
	 */
	// @formatter:off
	public static final int[][] COMMUNITY_CHEST_TARGETS = {
		{ GO },   // 0 Advance to Go
		{},       // 1 Bank error in your favor
		{},       // 2 Doctor's fee
		{},       // 3 From sale of stock
		{},       // 4 Get Out of Jail Free
		{ JAIL }, // 5 Go to Jail
		{},       // 6 Holiday fund matures
		{},       // 7 Income tax refund
		{},       // 8 It is your birthday
		{},       // 9 Life insurance matures
		{},       // 10 Pay hospital fees
		{},       // 11 Pay school fees
		{},       // 12 Receive $25 consultancy fee
		{},       // 13 Street repair assessment
		{},       // 14 Second prize in a beauty contest
		{}        // 15 You inherit $100
	};
	// @formatter:on

	/**
	 * {@code true} for the Community Chest card the player keeps instead of
	 * discarding. It stays out of the deck while held and goes to the discard pile
	 * when used.
	 */
	// @formatter:off
	public static final boolean[] COMMUNITY_CHEST_GET_OUT_OF_JAIL_FREE = {
		false, // 0
		false, // 1
		false, // 2
		false, // 3
		true,  // 4 Get Out of Jail Free
		false, // 5
		false, // 6
		false, // 7
		false, // 8
		false, // 9
		false, // 10
		false, // 11
		false, // 12
		false, // 13
		false, // 14
		false  // 15
	};
	// @formatter:on

	/**
	 * {@code true} for the Community Chest card that puts the player in Jail. Check
	 * this before applying the card's target.
	 */
	// @formatter:off
	public static final boolean[] COMMUNITY_CHEST_SEND_TO_JAIL = {
		false, // 0
		false, // 1
		false, // 2
		false, // 3
		false, // 4
		true,  // 5 Go to Jail
		false, // 6
		false, // 7
		false, // 8
		false, // 9
		false, // 10
		false, // 11
		false, // 12
		false, // 13
		false, // 14
		false  // 15
	};
	// @formatter:on
}
