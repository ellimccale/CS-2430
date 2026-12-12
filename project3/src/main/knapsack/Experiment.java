/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        Experiment.java
 * Description: Defines a single science experiment that can be selected for
 *              the shuttle payload, including its weight and rating.
 */
package main.knapsack;

/**
 * A science experiment that can be selected for the shuttle payload.
 *
 * @param number the experiment's number in the assignment table, starting at 1
 * @param name   the experiment's display name
 * @param weight the experiment's weight in kilograms; expected to be positive
 * @param rating the experiment's rating, where higher is better
 */
public record Experiment(int number, String name, int weight, int rating) {

	/**
	 * Calculates how much rating this experiment provides per kilogram.
	 *
	 * @return the rating divided by the weight
	 */
	public double ratio() {
		return (double) rating / weight;
	}

}