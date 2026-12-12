/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        ExperimentTest.java
 * Description: Unit tests for the Experiment record.
 */
package test.knapsack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.knapsack.Experiment;

class ExperimentTest {

	@Test
	@DisplayName("should properly calculate the rating-to-weight ratio of an experiment")
	void calculates_rating_to_weight_ratio_of_experiment() {
		Experiment exp = new Experiment(1, "Cloud Patterns", 36, 5);
		assertEquals(5.0 / 36.0, exp.ratio(), 0.0001);
	}

}
