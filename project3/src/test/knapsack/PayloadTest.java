/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        PayloadTest.java
 * Description: Unit tests for Payload.
 */
package test.knapsack;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.knapsack.Experiment;
import main.knapsack.Payload;

class PayloadTest {

	// -------------------------------------------------------------------------
	// Fixtures
	// -------------------------------------------------------------------------

	// @formatter:off
	private final List<Experiment> experiments = List.of(
		new Experiment(1, "Test Experiment A", 10, 2),
		new Experiment(2, "Test Experiment B", 20, 1),
		new Experiment(3, "Test Experiment C", 30, 5)
	);
	// @formatter:on

	// -------------------------------------------------------------------------
	// Constructor
	// -------------------------------------------------------------------------

	// @formatter:off

	@Test
	@DisplayName("should throw an exception for a payload 1 kg over capacity")
	void throws_exception_for_payload_one_kg_over_capacity() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> new Payload(experiments, 59));
		assertTrue(e.getMessage().contains("exceeds"));
	}

	@Test
	@DisplayName("should throw an exception for a payload with negative capacity")
	void throws_exception_for_payload_with_negative_capacity() {
		IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
				() -> new Payload(List.of(), -1));
		assertTrue(e.getMessage().contains("negative"));
	}

	// @formatter:on

	@Test
	@DisplayName("should throw an exception for a null payload")
	void throws_exception_for_null_payload() {
		assertThrows(NullPointerException.class, () -> new Payload(null, 0));
	}

	@Test
	@DisplayName("should allow total weight to exactly equal capacity")
	void allows_total_weight_to_equal_capacity() {
		assertDoesNotThrow(() -> new Payload(experiments, 60));
	}

	@Test
	@DisplayName("should allow an empty payload with capacity of zero")
	void allows_empty_payload_with_zero_capacity() {
		assertDoesNotThrow(() -> new Payload(List.of(), 0));
	}

	@Test
	@DisplayName("should sort experiments by number if passed in out of order")
	// @formatter:off
	void sorts_experiments_by_number_if_passed_out_of_order() {
		Payload expected = new Payload(experiments, 100);
		Payload actual = new Payload(List.of(
			new Experiment(3, "Test Experiment C", 30, 5),
			new Experiment(2, "Test Experiment B", 20, 1),
			new Experiment(1, "Test Experiment A", 10, 2)
		), 100);

		assertEquals(expected, actual);
	}
	// @formatter:on

	@Test
	@DisplayName("should not change when the original list is modified")
	void does_not_change_when_original_list_is_modified() {
		List<Experiment> source = new ArrayList<>(experiments);
		Payload payload = new Payload(source, 100);

		source.add(new Experiment(4, "Test Experiment D", 5, 1));

		assertEquals(3, payload.experiments().size());
	}

	@Test
	@DisplayName("should not allow its experiment list to be modified")
	void experiment_list_cannot_be_modified() {
		Payload payload = new Payload(experiments, 100);
		Experiment extra = new Experiment(4, "Test Experiment D", 5, 1);

		assertThrows(UnsupportedOperationException.class, () -> payload.experiments().add(extra));
	}

	// -------------------------------------------------------------------------
	// Methods
	// -------------------------------------------------------------------------

	// @formatter:off

	@Test
	@DisplayName("should return the expected total weight and total rating for a normal payload")
	void returns_expected_total_weight_and_total_rating_for_normal_payload() {
		Payload payload = new Payload(experiments, 100);
		assertAll(() -> assertEquals(60, payload.totalWeight()),
				() -> assertEquals(8, payload.totalRating()));
	}

	@Test
	@DisplayName("should return a total weight of 0 and a total rating of 0 for an empty payload")
	void returns_zero_total_weight_and_total_rating_for_empty_payload() {
		Payload payload = new Payload(List.of(), 0);
		assertAll(() -> assertEquals(0, payload.totalWeight()),
				() -> assertEquals(0, payload.totalRating()));
	}

	// @formatter:on

}
