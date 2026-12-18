/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Main.java
 * Description: TBD
 */
package main;

import static main.monopoly.MonopolyData.RAILROADS;
import static main.monopoly.MonopolyData.UTILITIES;

import java.util.Random;

import main.monopoly.Board;
import main.monopoly.Deck;
import main.monopoly.Dice;
import main.monopoly.JailStrategy;
import main.monopoly.TurnEngine;

public class Main {

	private static Board board = new Board();

	public static void main(String[] args) {

		// Sanity check for expected returns
		System.out.println(board.nearest(7, RAILROADS)); // 15
		System.out.println(board.nearest(22, UTILITIES)); // 28
		System.out.println(board.nearest(36, RAILROADS)); // 5
		System.out.println(board.advance(39, 2)); // 1
		System.out.println("-".repeat(72));

		// Check for distinct cards
		Deck chance = Deck.chance(new Random(1));
		for (int i = 0; i < 39; i++) {
			System.out.println(chance.draw().text());
		}
		System.out.println("-".repeat(72));

		// Check the engine
		for (JailStrategy strategy : JailStrategy.values()) {
			Random random = new Random(2430);
			TurnEngine engine = new TurnEngine(board, new Dice(random), Deck.chance(random),
					Deck.communityChest(random), strategy);

			int turns = 1_000_000;
			for (int i = 0; i < turns; i++) {
				engine.takeTurn();
			}

			long[] counts = engine.getCounts();
			long sum = 0;
			for (long c : counts) {
				sum += c;
			}

			System.out.println("----- " + strategy + " -----");
			System.out.println("Counts add up to totalMoves: " + (sum == engine.getTotalMoves()));
			System.out.println("Go To Jail (30) count is 0:  " + (counts[30] == 0));
			for (int i = 0; i < Board.SIZE; i++) {
				System.out.printf("%2d %-34s %6.3f%%%n", i, board.nameOf(i),
						100.0 * counts[i] / engine.getTotalMoves());
			}
		}

	}

}
