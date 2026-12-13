/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        BruteForceSolverTest.java
 * Description: Unit tests for BruteForceSolver.
 */
package test.knapsack;

import static main.knapsack.ExperimentCatalog.EXPERIMENTS;
import static main.knapsack.ExperimentCatalog.MAX_WEIGHT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.knapsack.BruteForceSolver;
import main.knapsack.Experiment;
import main.knapsack.GreedySolver;
import main.knapsack.Payload;

class BruteForceSolverTest {

	// -------------------------------------------------------------------------
	// Fixtures
	// -------------------------------------------------------------------------

	// @formatter:off
	private final List<Experiment> experiments = List.of(
		new Experiment(1, "Test Experiment A", 10, 3),
		new Experiment(2, "Test Experiment B", 20, 5),
		new Experiment(3, "Test Experiment C", 30, 5)
	);

	private final List<Payload> payloads = List.of(
		new Payload(List.of(experiments.get(0), experiments.get(1)), 40),
		new Payload(List.of(experiments.get(0), experiments.get(2)), 40),
		new Payload(List.of(experiments.get(1)), 40),
		new Payload(List.of(experiments.get(2)), 40),
		new Payload(List.of(experiments.get(0)), 40),
		new Payload(List.of(), 40)
	);
	// @formatter:on

	// -------------------------------------------------------------------------
	// validPayloads method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return all valid payloads ranked best first")
	void returns_valid_payloads_ranked_best_first() {
		List<Payload> expected = payloads;
		List<Payload> actual = BruteForceSolver.validPayloads(experiments, 40);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the optimal payload as the first result")
	void returns_optimal_payload_as_first_result() {
		Payload expected = payloads.get(0);
		Payload actual = BruteForceSolver.validPayloads(experiments, 40).get(0);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return only the empty payload when capacity is 0")
	void returns_only_empty_payload_when_capacity_is_zero() {
		List<Payload> expected = List.of(new Payload(List.of(), 0));
		List<Payload> actual = BruteForceSolver.validPayloads(experiments, 0);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return all 8 subsets ranked best first when everything fits")
	// @formatter:off
	void returns_all_subsets_when_everything_fits() {
		List<Payload> expected = List.of(
			new Payload(List.of(experiments.get(0), experiments.get(1), experiments.get(2)), 70),
			new Payload(List.of(experiments.get(1), experiments.get(2)), 70),
			new Payload(List.of(experiments.get(0), experiments.get(1)), 70),
			new Payload(List.of(experiments.get(0), experiments.get(2)), 70),
			new Payload(List.of(experiments.get(1)), 70),
			new Payload(List.of(experiments.get(2)), 70),
			new Payload(List.of(experiments.get(0)), 70),
			new Payload(List.of(), 70)
		);
		List<Payload> actual = BruteForceSolver.validPayloads(experiments, 70);
		assertEquals(expected, actual);
	}
	// @formatter:on

	@Test
	@DisplayName("should find a rating at least as high as each greedy strategy's")
	void optimal_rating_is_at_least_each_greedy_rating() {
		int optimal = BruteForceSolver.validPayloads(EXPERIMENTS, MAX_WEIGHT).get(0).totalRating();
		assertTrue(optimal >= GreedySolver.lightestFirst(EXPERIMENTS, MAX_WEIGHT).totalRating());
		assertTrue(optimal >= GreedySolver.highestRatingFirst(EXPERIMENTS, MAX_WEIGHT).totalRating());
		assertTrue(optimal >= GreedySolver.bestRatioFirst(EXPERIMENTS, MAX_WEIGHT).totalRating());
	}

	@Test
	@DisplayName("should throw an exception for negative capacity")
	void throws_exception_for_negative_capacity() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> BruteForceSolver.validPayloads(experiments, -1));
		assertTrue(e.getMessage().contains("negative"));
	}

}
