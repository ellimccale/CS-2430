/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        BruteForceSolver.java
 * Description: Finds every subset of experiments that fits within the weight
 *              capacity by checking all possible combinations, then ranks
 *              them so the optimal payload comes first.
 */
package main.knapsack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Builds valid payloads by exhaustive search. Every subset of the experiments
 * is generated, and each one that fits within the capacity is kept. Because no
 * subset is skipped, the highest-ranked result is guaranteed to be optimal.
 * This class is not meant to be instantiated.
 */
public final class BruteForceSolver {

	private static final Comparator<Payload> BY_WEIGHT = Comparator.comparingInt(Payload::totalWeight);
	private static final Comparator<Payload> BY_RATING = Comparator.comparingInt(Payload::totalRating);

	private BruteForceSolver() {
	}

	/**
	 * Finds every subset of the experiments whose total weight is within the
	 * capacity, ranked by highest rating followed by lowest weight. The first
	 * payload in the list is the optimal one.
	 *
	 * @param experiments the experiments to choose from
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @return an unmodifiable list of all valid payloads, best first
	 * @throws IllegalArgumentException if the capacity is negative
	 */
	public static List<Payload> validPayloads(List<Experiment> experiments, int capacity) {
		if (capacity < 0) {
			throw new IllegalArgumentException("Capacity cannot be negative");
		}

		List<Payload> results = new ArrayList<>();

		collect(experiments, capacity, 0, List.of(), results);

		return results.stream().sorted(BY_RATING.reversed().thenComparing(BY_WEIGHT)).toList();
	}

	/**
	 * Recursively generates every subset of the experiments from {@code index},
	 * combined with the experiments already selected. When every experiment has
	 * been decided, the selection is one complete subset, and it is added to the
	 * results if it fits within the capacity.
	 *
	 * @param experiments all experiments being searched
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @param index       the index of the next experiment to decide
	 * @param selected    the experiments included so far; not modified
	 * @param results     the list that valid payloads are added to
	 */
	private static void collect(List<Experiment> experiments, int capacity, int index, List<Experiment> selected,
			List<Payload> results) {
		if (index == experiments.size()) {
			int weight = selected.stream().mapToInt(Experiment::weight).sum();
			if (weight <= capacity) {
				results.add(new Payload(selected, capacity));
			}

			return;
		}

		// Branch 1: Skip this experiment
		collect(experiments, capacity, index + 1, selected, results);

		// Branch 2: Include this experiment
		List<Experiment> include = new ArrayList<>(selected);
		include.add(experiments.get(index));
		collect(experiments, capacity, index + 1, include, results);
	}

}