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

public class Main {

	private static Board board = new Board();

	public static void main(String[] args) {

		// Sanity check for expected returns
		System.out.println(board.nearest(7, RAILROADS)); // 15
		System.out.println(board.nearest(22, UTILITIES)); // 28
		System.out.println(board.nearest(36, RAILROADS)); // 5
		System.out.println(board.advance(39, 2)); // 1

		// Check for distinct cards
		Deck chance = Deck.chance(new Random(1));
		for (int i = 0; i < 39; i++) {
			System.out.println(chance.draw().text());
		}

	}

}
