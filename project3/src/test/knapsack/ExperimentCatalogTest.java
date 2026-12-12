/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        ExperimentCatalogTest.java
 * Description: Unit tests for ExperimentCatalog.
 */
package test.knapsack;

import static main.knapsack.ExperimentCatalog.EXPERIMENTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.knapsack.Experiment;

class ExperimentCatalogTest {

	@Test
	@DisplayName("should contain 12 experiments")
	void contains_twelve_experiments() {
		assertEquals(12, EXPERIMENTS.size());
	}

	@Test
	@DisplayName("should not allow the list to be modified")
	void list_cannot_be_modified() {
		Experiment extra = new Experiment(13, "Extra", 1, 1);
		assertThrows(UnsupportedOperationException.class, () -> EXPERIMENTS.add(extra));
	}

	@Test
	@DisplayName("should list experiments 1 through 12 in order")
	void lists_experiments_one_through_twelve_in_order() {
		for (int i = 1; i <= 12; i++) {
			assertEquals(i, EXPERIMENTS.get(i - 1).number(), "Experiment at index " + (i - 1));
		}
	}

	@Test
	@DisplayName("should have a total weight of 1,309")
	void has_total_weight_of_1309() {
		int expected = 1309;
		int actual = EXPERIMENTS.stream().mapToInt(Experiment::weight).sum();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should have a total rating of 75")
	void has_total_rating_of_75() {
		int expected = 75;
		int actual = EXPERIMENTS.stream().mapToInt(Experiment::rating).sum();
		assertEquals(expected, actual);
	}

}