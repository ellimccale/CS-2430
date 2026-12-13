/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        GreedySolverTest.java
 * Description: Unit tests for GreedySolver.
 */
package test.knapsack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.knapsack.Experiment;
import main.knapsack.GreedySolver;

class GreedySolverTest {

	// -------------------------------------------------------------------------
	// Fixtures
	// -------------------------------------------------------------------------

	// @formatter:off
	private final List<Experiment> experiments = List.of(
		new Experiment(1, "Test Experiment A", 10, 1),
		new Experiment(2, "Test Experiment B", 20, 6),
		new Experiment(3, "Test Experiment C", 30, 7),
		new Experiment(4, "Test Experiment D", 40, 8)
	);
	// @formatter:on

	// -------------------------------------------------------------------------
	// lightestFirst method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should add the lightest experiments first")
	void adds_lightest_experiments_first() {
		List<Experiment> expected = List.of(experiments.get(0), experiments.get(1));
		List<Experiment> actual = GreedySolver.lightestFirst(experiments, 50).experiments();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should pick the experiment with the higher rating if weight is a tie")
	// @formatter:off
	void picks_higher_rating_if_weight_is_tied() {
		List<Experiment> tiedExperiments = List.of(
			new Experiment(1, "Test Experiment A", 10, 2),
			new Experiment(2, "Test Experiment B", 10, 5)
		);
		List<Experiment> expected = List.of(tiedExperiments.get(1));
		List<Experiment> actual = GreedySolver.lightestFirst(tiedExperiments, 10).experiments();
		assertEquals(expected, actual);
	}
	// @formatter:on

	// -------------------------------------------------------------------------
	// highestRatingFirst method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should skip experiments that don't fit and keep adding by rating")
	void skips_experiments_that_do_not_fit_and_continues() {
		List<Experiment> expected = List.of(experiments.get(0), experiments.get(3));
		List<Experiment> actual = GreedySolver.highestRatingFirst(experiments, 50).experiments();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should pick the lighter experiment if rating is a tie")
	// @formatter:off
	void picks_lighter_experiment_if_rating_is_tied() {
		List<Experiment> tiedExperiments = List.of(
			new Experiment(1, "Test Experiment A", 30, 5),
			new Experiment(2, "Test Experiment B", 20, 5)
		);
		List<Experiment> expected = List.of(tiedExperiments.get(1));
		List<Experiment> actual = GreedySolver.highestRatingFirst(tiedExperiments, 30).experiments();
		assertEquals(expected, actual);
	}
	// @formatter:on

	// -------------------------------------------------------------------------
	// bestRatioFirst method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should add the highest-ratio experiments first")
	void adds_highest_ratio_experiments_first() {
		List<Experiment> expected = List.of(experiments.get(1), experiments.get(2));
		List<Experiment> actual = GreedySolver.bestRatioFirst(experiments, 50).experiments();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should pick the lower-numbered experiment if ratio is a tie")
	// @formatter:off
	void picks_lower_number_if_ratio_is_tied() {
		List<Experiment> tiedExperiments = List.of(
			new Experiment(2, "Test Experiment B", 20, 4),
			new Experiment(1, "Test Experiment A", 10, 2)
		);
		List<Experiment> expected = List.of(tiedExperiments.get(1));
		List<Experiment> actual = GreedySolver.bestRatioFirst(tiedExperiments, 20).experiments();
		assertEquals(expected, actual);
	}
	// @formatter:on

	// -------------------------------------------------------------------------
	// Shared
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return an empty payload when capacity is 0")
	void returns_empty_payload_when_capacity_is_zero() {
		List<Experiment> expected = List.of();
		List<Experiment> actual = GreedySolver.lightestFirst(experiments, 0).experiments();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should select every experiment when everything fits")
	void selects_all_experiments_when_everything_fits() {
		List<Experiment> expected = experiments;
		List<Experiment> actual = GreedySolver.highestRatingFirst(expected, 500).experiments();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should throw an exception for negative capacity")
	void throws_exception_for_negative_capacity() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> GreedySolver.bestRatioFirst(experiments, -1));
		assertTrue(e.getMessage().contains("negative"));
	}

}
