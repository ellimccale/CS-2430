/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        Payload.java
 * Description: Represents a group of experiments selected for the shuttle,
 *              with their total weight and rating.
 */
package main.knapsack;

import java.util.Comparator;
import java.util.List;

/**
 * A selection of experiments that fits within a weight capacity. A Payload
 * whose total weight exceeds its capacity cannot be created.
 * <p>
 * Experiments are stored in order of experiment number, so two payloads with
 * the same experiments are equal no matter what order they were selected in.
 *
 * @param experiments the selected experiments; copied and sorted by experiment
 *                    number
 * @param capacity    the maximum total weight allowed, in kilograms
 */
public record Payload(List<Experiment> experiments, int capacity) {

	/**
	 * Creates a payload from the given experiments. The list is copied and sorted
	 * by experiment number.
	 *
	 * @param experiments the selected experiments, in any order
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @throws IllegalArgumentException if the capacity is negative, or if the total
	 *                                  weight of the experiments is greater than
	 *                                  the capacity
	 * @throws NullPointerException     if the list or any experiment in it is null
	 */
	public Payload {
		experiments = experiments.stream().sorted(Comparator.comparingInt(Experiment::number)).toList();

		if (capacity < 0) {
			throw new IllegalArgumentException("Capacity cannot be negative");
		}

		int weight = experiments.stream().mapToInt(Experiment::weight).sum();
		if (weight > capacity) {
			throw new IllegalArgumentException(weight + " kg exceeds the capacity of " + capacity + " kg");
		}
	}

	/**
	 * Calculates the total weight of all experiments in this payload.
	 *
	 * @return the total weight in kilograms, or 0 if the payload is empty
	 */
	public int totalWeight() {
		return experiments.stream().mapToInt(Experiment::weight).sum();
	}

	/**
	 * Calculates the total rating of all experiments in this payload.
	 *
	 * @return the total rating, or 0 if the payload is empty
	 */
	public int totalRating() {
		return experiments.stream().mapToInt(Experiment::rating).sum();
	}

}