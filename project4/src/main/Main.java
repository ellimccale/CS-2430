/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 4 – Summer 2026
 * File:        Main.java
 * Description: TBD
 */
package main;

import main.monopoly.Board;

import static main.monopoly.MonopolyData.*;

public class Main {

	private static Board board = new Board();

	public static void main(String[] args) {

		// Sanity check for expected returns
		System.out.println(board.nearest(7, RAILROADS)); // 15
		System.out.println(board.nearest(22, UTILITIES)); // 28
		System.out.println(board.nearest(36, RAILROADS)); // 5
		System.out.println(board.advance(39, 2)); // 1

	}

}
