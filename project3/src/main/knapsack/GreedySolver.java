/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        GreedySolver.java
 * Description: Implements the three greedy strategies for selecting shuttle
 *              experiments: lightest first, highest rating first, and best
 *              rating-to-weight ratio first.
 */
package main.knapsack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Builds payloads using greedy strategies. Each strategy sorts the experiments
 * then adds them in that order, skipping any experiment that would exceed the
 * capacity. This class is not meant to be instantiated.
 */
public final class GreedySolver {

	private static final Comparator<Experiment> BY_NUMBER = Comparator.comparingInt(Experiment::number);
	private static final Comparator<Experiment> BY_WEIGHT = Comparator.comparingInt(Experiment::weight);
	private static final Comparator<Experiment> BY_RATING = Comparator.comparingInt(Experiment::rating);
	private static final Comparator<Experiment> BY_RATIO = Comparator.comparingDouble(Experiment::ratio);

	private GreedySolver() {
	}

	/**
	 * Builds a payload by adding the lightest experiments first. If two experiments
	 * weigh the same, the one with the higher rating is ranked higher, with a
	 * fallback comparison for the ID number of the experiment.
	 *
	 * @param experiments the experiments to choose from
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @return the selected payload
	 * @throws IllegalArgumentException if the capacity is negative
	 */
	public static Payload lightestFirst(List<Experiment> experiments, int capacity) {
		return selectInOrder(experiments, capacity,
				BY_WEIGHT.thenComparing(BY_RATING.reversed()).thenComparing(BY_NUMBER));
	}

	/**
	 * Builds a payload by adding the highest-rated experiments first. If two
	 * experiments have the same rating, the lighter one is considered first, with a
	 * fallback comparison for the ID number of the experiment.
	 *
	 * @param experiments the experiments to choose from
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @return the selected payload
	 * @throws IllegalArgumentException if the capacity is negative
	 */
	public static Payload highestRatingFirst(List<Experiment> experiments, int capacity) {
		return selectInOrder(experiments, capacity,
				BY_RATING.reversed().thenComparing(BY_WEIGHT).thenComparing(BY_NUMBER));
	}

	/**
	 * Builds a payload by adding the experiments with the highest rating-to-weight
	 * ratio first. If two experiments have the same ratio, the one with the lower
	 * experiment ID is considered first.
	 *
	 * @param experiments the experiments to choose from
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @return the selected payload
	 * @throws IllegalArgumentException if the capacity is negative
	 */
	public static Payload bestRatioFirst(List<Experiment> experiments, int capacity) {
		return selectInOrder(experiments, capacity, BY_RATIO.reversed().thenComparing(BY_NUMBER));
	}

	/**
	 * Selects experiments in the given order. Each experiment is added if it fits
	 * in the remaining capacity; otherwise it is skipped and the next one is
	 * checked, since a lighter experiment later in the order may still fit.
	 *
	 * @param experiments the experiments to choose from; creates a sorted copy
	 * @param capacity    the maximum total weight allowed, in kilograms
	 * @param order       the order in which experiments are considered
	 * @return the selected payload
	 * @throws IllegalArgumentException if the capacity is negative
	 */
	private static Payload selectInOrder(List<Experiment> experiments, int capacity, Comparator<Experiment> order) {
		List<Experiment> sortedExperiments = experiments.stream().sorted(order).toList();
		List<Experiment> selectedExperiments = new ArrayList<>();

		int totalWeight = 0;

		for (Experiment experiment : sortedExperiments) {
			int weight = experiment.weight();

			if (totalWeight + weight > capacity) {
				continue;
			}

			totalWeight += weight;
			selectedExperiments.add(experiment);
		}

		return new Payload(selectedExperiments, capacity);
	}

}