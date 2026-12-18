# Project 4 — Monopoly Simulation

CS 2430: Discrete Structures — Programming Project 4, Summer 2026

Simulates a single player moving around a classic Monopoly board (2018 U.S.
rules, without money) to measure how often each of the 40 squares is landed
on. The simulation covers dice movement, doubles and the three-doubles rule,
the Go To Jail square, the 16 Chance and 16 Community Chest cards (including
cards that move the player onto another card square), and two strategies for
leaving Jail: Strategy A pays immediately, and Strategy B tries for doubles
for up to three turns before paying. Get Out of Jail Free cards are held
while unused and returned to their deck once used.

## Status

This project is incomplete. Implemented:

- Board, square types, and position math (wraparound, nearest railroad or utility)
- Chance and Community Chest decks with a draw pile, discard pile, and reshuffle
- Turn engine with doubles, Go To Jail, card resolution, and both jail strategies
- A sanity-check run in `Main` (see below)

Not implemented:

- Batch runner (10 simulations per strategy at n = 1,000, 10,000, 100,000, and 1,000,000)
- CSV output of the 80 datasets to `/data`
- Comparative summary output
- Formal report and screencast

## Requirements

- Java 21 or newer (the code uses records and qualified enum constants in
  `switch` case labels)
- No external dependencies

## Build and Run

From `/project4`:

	javac -d out src/main/Main.java src/main/monopoly/*.java
	java -cp out main.Main

No command-line arguments.

`Main` plays 1,000,000 turns under each jail strategy, using a fixed seed
(2430) so runs are reproducible. For each strategy it prints two checks — the
landing counts add up to the total number of landings, and Go To Jail
(square 30) is never counted — followed by the landing percentage of every
square. Output goes to the console only; no files are written yet.

To capture the console output:

	java -cp out main.Main > console.txt

In Eclipse: right-click `Main.java` -> Run As -> Java Application.

## Design Notes

- Squares are numbered 0 (Go) through 39 (Boardwalk). A board position, an
  index into the square arrays, and an index into the landing counts are the
  same number.
- One landing is recorded per dice roll that moves the player, on the square
  where the player ends up after all effects of that roll are resolved.
  Landing on Go To Jail counts as Jail (10). A third consecutive double and a
  failed Strategy B attempt to roll doubles in Jail each record one landing
  on Jail.
- Decks follow the project specification (discard pile reshuffled when the
  draw pile is empty) rather than the 2018 rule of returning each card to the
  bottom of the deck.
- Strategy B leaves Jail by paying on the 4th turn, as the specification
  describes, rather than paying after the 3rd failed roll and moving by it as
  the official rules do.
- The dice and both decks share one seeded `java.util.Random` per run, so the
  same seed reproduces the same run.

## Tests

No unit tests were written for this project. The engine was checked by
reading through each rule path and by the sanity-check run in `Main`.

## Files

	src/main/Main.java                    entry point; runs the sanity check for both strategies
	src/main/monopoly/MonopolyData.java   board squares, square types, and card data
	                                      (initial version provided by my project partner)
	src/main/monopoly/SquareType.java     kinds of board squares
	src/main/monopoly/Board.java          square lookups and position math
	src/main/monopoly/Card.java           one Chance or Community Chest card
	src/main/monopoly/Deck.java           draw pile, discard pile, reshuffle, Get Out of Jail Free tracking
	src/main/monopoly/Dice.java           two seeded six-sided dice
	src/main/monopoly/Player.java         position, jail status, held Get Out of Jail Free cards
	src/main/monopoly/JailStrategy.java   Strategy A (immediate exit) and Strategy B (try for doubles)
	src/main/monopoly/TurnEngine.java     plays turns and records landing counts
	docs/                                 design notes