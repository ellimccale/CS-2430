/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        ExperimentCatalog.java
 * Description: Stores the 12 science experiments from the assignment and the
 *              maximum payload weight.
 */
package main.knapsack;

import java.util.List;

/**
 * Data for the shuttle payload: the available experiments and the weight limit.
 * This class is not meant to be instantiated.
 */
public final class ExperimentCatalog {

	public static final int MAX_WEIGHT = 700;

	// @formatter:off
	public static final List<Experiment> EXPERIMENTS = List.of(
			new Experiment(1, "Cloud Patterns", 36, 5),
			new Experiment(2, "Solar Flares", 264, 9),
			new Experiment(3, "Solar Power", 188, 6),
			new Experiment(4, "Binary Stars", 203, 8),
			new Experiment(5, "Relativity", 104, 8),
			new Experiment(6, "Seed Viability", 7, 4),
			new Experiment(7, "Sun Spots", 90, 2),
			new Experiment(8, "Mice Tumors", 65, 8),
			new Experiment(9, "Microgravity Plant Growth", 75, 5),
			new Experiment(10, "Micrometeorites", 170, 9),
			new Experiment(11, "Cosmic Rays", 80, 7),
			new Experiment(12, "Yeast Fermentation", 27, 4));
	// @formatter:on

	private ExperimentCatalog() {
	}

}
