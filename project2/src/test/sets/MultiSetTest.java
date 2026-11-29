/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 2 – Summer 2026
 * File:        MultiSetTest.java
 * Description: Unit tests for the MultiSet class.
 */
package test.sets;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.sets.MultiSet;

class MultiSetTest {

	// -------------------------------------------------------------------------
	// Element shorthand
	// -------------------------------------------------------------------------

	private static final String BYU = "Brigham Young University";
	private static final String EAGLE = "Eagle Gate College";
	private static final String SLCC = "Salt Lake Community College";
	private static final String SNOW = "Snow College";
	private static final String WEST = "Westminster University";

	// -------------------------------------------------------------------------
	// Fixtures
	// -------------------------------------------------------------------------

	private final MultiSet a = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
	private final MultiSet b = new MultiSet(BYU, SNOW, SNOW, WEST);
	private final MultiSet e = new MultiSet();

	// -------------------------------------------------------------------------
	// Constructor
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should count duplicate names of the same element passed to the constructor")
	void counts_duplicate_names_of_same_element() {
		MultiSet a = new MultiSet(SNOW, SNOW);

		String expected = "[0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0]";
		String actual = a.toCountString();
		assertEquals(expected, actual);
	}

	@ParameterizedTest
	@ValueSource(strings = { "Utah", "Stanford University", " ", "" })
	@DisplayName("should throw an exception when an element not belonging to the universal set is passed to the constructor")
	void throws_illegal_argument_exception_for_invalid_name(String name) {
		assertThrows(IllegalArgumentException.class, () -> new MultiSet(name));
	}

	@ParameterizedTest
	@ValueSource(strings = { "SALT LAKE COMMUNITY COLLEGE", " salt Lake community COLLEGE " })
	@DisplayName("should ignore string casing and trim whitespace on otherwise valid elements passed to the constructor")
	void ignores_string_casing_and_trims_whitespace_on_valid_elements(String name) {
		MultiSet expected = new MultiSet(SLCC);
		MultiSet actual = new MultiSet(name);
		assertEquals(expected, actual);
	}

	// -------------------------------------------------------------------------
	// union method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the maximum of common elements from the union of two multisets")
	void returns_maximum_common_elements_from_union_of_two_multisets() {
		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW, SNOW, WEST);
		MultiSet actual = a.union(b);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return multiset A for the union of two duplicates of multiset A")
	void returns_multiset_a_for_union_of_two_duplicates_of_multiset_a() {
		MultiSet copyOfA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);

		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet actual = a.union(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return multiset A for the union of multiset A and an empty multiset")
	void returns_multiset_a_for_union_of_multiset_a_and_empty_multiset() {
		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet actual = a.union(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the same result for A union B, as B union A")
	void returns_same_result_for_a_union_b_as_b_union_a() {
		assertEquals(a.union(b), b.union(a));
	}

	@Test
	@DisplayName("should not modify either original multiset after calling union")
	void does_not_modify_either_original_multiset_after_union() {
		MultiSet originalA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet originalB = new MultiSet(BYU, SNOW, SNOW, WEST);

		a.union(b);

		assertAll(() -> assertEquals(originalA, a, "Multiset A was modified"),
				() -> assertEquals(originalB, b, "Multiset B was modified"));
	}

	// -------------------------------------------------------------------------
	// intersection method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the minimum of common elements from the intersection of two multisets")
	void returns_minimum_common_elements_from_intersection_of_two_multisets() {
		MultiSet expected = new MultiSet(BYU, SNOW);
		MultiSet actual = a.intersection(b);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return multiset A for the intersection of two duplicates of multiset A")
	void returns_multiset_a_for_intersection_of_two_duplicates_of_multiset_a() {
		MultiSet copyOfA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);

		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet actual = a.intersection(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty multiset from the intersection of two disjoint multisets")
	void returns_empty_multiset_from_intersection_of_two_disjoint_multisets() {
		MultiSet disjoint = new MultiSet(SLCC, WEST, WEST);

		MultiSet expected = new MultiSet();
		MultiSet actual = a.intersection(disjoint);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty multiset for the intersection of multiset A and an empty multiset")
	void returns_empty_multiset_for_intersection_of_multiset_a_and_empty_multiset() {
		MultiSet expected = new MultiSet();
		MultiSet actual = a.intersection(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify either original multiset after calling intersection")
	void does_not_modify_either_original_multiset_after_intersection() {
		MultiSet originalA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet originalB = new MultiSet(BYU, SNOW, SNOW, WEST);

		a.intersection(b);

		assertAll(() -> assertEquals(originalA, a, "Multiset A was modified"),
				() -> assertEquals(originalB, b, "Multiset B was modified"));
	}

	// -------------------------------------------------------------------------
	// sum method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the expected multiplicity of the sum of two multisets")
	void returns_expected_multiplicity_for_sum_of_two_multisets() {
		MultiSet expected = new MultiSet(BYU, BYU, BYU, BYU, EAGLE, SNOW, SNOW, SNOW, WEST);
		MultiSet actual = a.sum(b);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the expected multiplicity of the sum of two duplicate multisets of A")
	void returns_expected_multiplicity_for_sum_of_two_duplicates_of_multiset_a() {
		MultiSet copyOfA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);

		MultiSet expected = new MultiSet(BYU, BYU, BYU, BYU, BYU, BYU, EAGLE, EAGLE, SNOW, SNOW);
		MultiSet actual = a.sum(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return multiset A for the sum of multiset A and an empty multiset")
	void returns_multiset_a_for_sum_of_multiset_a_and_empty_multiset() {
		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet actual = a.sum(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the same result for A + B, as B + A")
	void returns_same_result_for_a_sum_b_as_b_sum_a() {
		assertEquals(a.sum(b), b.sum(a));
	}

	@Test
	@DisplayName("should not modify either original multiset after calling sum")
	void does_not_modify_either_original_multiset_after_sum() {
		MultiSet originalA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet originalB = new MultiSet(BYU, SNOW, SNOW, WEST);

		a.sum(b);

		assertAll(() -> assertEquals(originalA, a, "Multiset A was modified"),
				() -> assertEquals(originalB, b, "Multiset B was modified"));
	}

	// -------------------------------------------------------------------------
	// difference method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return A - B and B - A for the difference of two overlapping sets, but not below 0")
	void returns_a_minus_b_and_b_minus_a_for_overlapping_multisets() {
		MultiSet expectedAMinusB = new MultiSet(BYU, BYU, EAGLE);
		MultiSet expectedBMinusA = new MultiSet(SNOW, WEST);

		// Actual result of A - B
		MultiSet actualAMinusB = a.difference(b);
		assertEquals(expectedAMinusB, actualAMinusB);

		// Actual result of B - A
		MultiSet actualBMinusA = b.difference(a);
		assertEquals(expectedBMinusA, actualBMinusA);
	}

	@Test
	@DisplayName("should return an empty multiset for the difference of two duplicate multisets")
	void returns_empty_multiset_for_difference_of_two_duplicate_multisets() {
		MultiSet copyOfA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);

		MultiSet expected = new MultiSet();
		MultiSet actual = a.difference(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return multiset A for the difference of multiset A and an empty multiset")
	void returns_multiset_a_for_difference_of_multiset_a_and_empty_multiset() {
		MultiSet expected = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet actual = a.difference(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty multiset for the difference of an empty multiset and multiset A")
	void returns_empty_multiset_for_difference_of_empty_multiset_and_multiset_a() {
		MultiSet expected = new MultiSet();
		MultiSet actual = e.difference(a);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify either original multiset after calling difference")
	void does_not_modify_either_original_multiset_after_difference() {
		MultiSet originalA = new MultiSet(BYU, BYU, BYU, EAGLE, SNOW);
		MultiSet originalB = new MultiSet(BYU, SNOW, SNOW, WEST);

		a.difference(b);

		assertAll(() -> assertEquals(originalA, a, "Multiset A was modified"),
				() -> assertEquals(originalB, b, "Multiset B was modified"));
	}

	// -------------------------------------------------------------------------
	// toCountString method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should list each element's count in universal set index order")
	void lists_element_count_in_universal_set_index_order() {
		MultiSet c = new MultiSet(BYU, BYU, BYU, BYU, EAGLE, SNOW, SNOW, SNOW, WEST);

		String expected = "[4, 1, 0, 0, 3, 0, 0, 0, 0, 0, 0, 1]";
		String actual = c.toCountString();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should convert an empty multiset to all zeros")
	void converts_empty_multiset_to_all_zeros() {
		String expected = "[0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]";
		String actual = e.toCountString();
		assertEquals(expected, actual);
	}

	// -------------------------------------------------------------------------
	// toString override
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return a populated multiset in the expected string output order")
	void returns_populated_multiset_as_expected_string_output_order() {
		MultiSet c = new MultiSet(SNOW, SNOW, BYU);

		String expected = "{ Brigham Young University, Snow College (2) }";
		String actual = c.toString();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty multiset as a string of empty brackets")
	void returns_empty_multiset_as_string_of_empty_brackets() {
		String expected = "{  }";
		String actual = e.toString();
		assertEquals(expected, actual);
	}

	// -------------------------------------------------------------------------
	// equals and hashCode overrides
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should be equal to itself")
	void equals_is_reflexive() {
		assertTrue(a.equals(a));
	}

	@Test
	@DisplayName("should be equal in both directions for multisets with the same elements given in a different order")
	void equals_is_symmetric_for_same_elements_in_different_order() {
		MultiSet reordered = new MultiSet(SNOW, BYU, EAGLE, BYU, BYU);
		assertAll(() -> assertTrue(a.equals(reordered), "a.equals(reordered)"),
				() -> assertTrue(reordered.equals(a), "reordered.equals(a)"));
	}

	@Test
	@DisplayName("should not be equal to a multiset with different elements")
	void not_equal_for_different_elements() {
		assertFalse(a.equals(b));
	}

	@Test
	@DisplayName("should not be equal to a multiset with the same elements but different counts")
	void not_equal_for_same_elements_with_different_counts() {
		MultiSet once = new MultiSet(SNOW);
		MultiSet twice = new MultiSet(SNOW, SNOW);

		assertAll(() -> assertFalse(once.equals(twice), "once.equals(twice)"),
				() -> assertFalse(twice.equals(once), "twice.equals(once)"));
	}

	@SuppressWarnings("unlikely-arg-type")
	@Test
	@DisplayName("should not be equal to an object of another type")
	void not_equal_to_other_type() {
		assertFalse(a.equals(SNOW));
	}

	@Test
	@DisplayName("should not be equal to null")
	void not_equal_to_null() {
		assertFalse(a.equals(null));
	}

	@Test
	@DisplayName("should return equal hash codes for equal multisets")
	void equal_multisets_have_equal_hash_codes() {
		MultiSet reordered = new MultiSet(SNOW, BYU, EAGLE, BYU, BYU);
		assertEquals(a.hashCode(), reordered.hashCode());
	}

}