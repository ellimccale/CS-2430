/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 2 – Summer 2026
 * File:        OrdinarySetTest.java
 * Description: Unit tests for the OrdinarySet class.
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

import main.sets.OrdinarySet;
import main.sets.UniversalSet;

class OrdinarySetTest {

	// -------------------------------------------------------------------------
	// Element shorthand
	// -------------------------------------------------------------------------

	private static final String BYU = "Brigham Young University";
	private static final String EAGLE = "Eagle Gate College";
	private static final String ENSIGN = "Ensign College";
	private static final String SLCC = "Salt Lake Community College";
	private static final String SNOW = "Snow College";
	private static final String SUU = "Southern Utah University";
	private static final String UOFU = "University of Utah";
	private static final String USU = "Utah State University";
	private static final String UTECH = "Utah Tech University";
	private static final String UVU = "Utah Valley University";
	private static final String WEBER = "Weber State University";
	private static final String WEST = "Westminster University";

	// -------------------------------------------------------------------------
	// Helpers
	// -------------------------------------------------------------------------

	private static OrdinarySet universe() {
		String[] names = new String[UniversalSet.size()];

		for (int i = 0; i < names.length; i++) {
			names[i] = UniversalSet.elementAt(i);
		}

		return new OrdinarySet(names);
	}

	@Test
	@DisplayName("should properly generate the universal set for other tests")
	void returns_expected_elements_from_universal_set() {
		assertEquals("111111111111", universe().toBitString());
	}

	// -------------------------------------------------------------------------
	// Fixtures
	// -------------------------------------------------------------------------

	private final OrdinarySet a = new OrdinarySet(BYU, SNOW);
	private final OrdinarySet b = new OrdinarySet(SNOW, WEST);
	private final OrdinarySet e = new OrdinarySet();
	private final OrdinarySet u = universe();

	// -------------------------------------------------------------------------
	// Constructor
	// -------------------------------------------------------------------------

	@ParameterizedTest
	@ValueSource(strings = { "Utah", "Stanford University", " ", "" })
	@DisplayName("should throw an exception when an element not belonging to the universal set is passed to the constructor")
	void throws_illegal_argument_exception_for_invalid_name(String name) {
		assertThrows(IllegalArgumentException.class, () -> new OrdinarySet(name));
	}

	@ParameterizedTest
	@ValueSource(strings = { "SALT LAKE COMMUNITY COLLEGE", " salt Lake community COLLEGE " })
	@DisplayName("should ignore string casing and trim whitespace on otherwise valid elements passed to the constructor")
	void ignores_string_casing_and_trims_whitespace_on_valid_elements(String name) {
		OrdinarySet expected = new OrdinarySet(SLCC);
		OrdinarySet actual = new OrdinarySet(name);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should ignore duplicate names of the same element passed to the constructor")
	void ignores_duplicate_names_of_same_element() {
		OrdinarySet expected = new OrdinarySet(SNOW);
		OrdinarySet actual = new OrdinarySet(SNOW, SNOW);
		assertEquals(expected, actual);
	}

	// -------------------------------------------------------------------------
	// complement method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the expected complement of a set with one element")
	void returns_complement_of_single_element_set() {
		OrdinarySet a = new OrdinarySet(SLCC);
		OrdinarySet expected = new OrdinarySet(BYU, EAGLE, ENSIGN, SNOW, SUU, UOFU, USU, UTECH, UVU, WEBER, WEST);
		OrdinarySet actual = a.complement();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the universal set as the complement of an empty set")
	void returns_universal_set_as_complement_of_empty_set() {
		OrdinarySet expected = universe();
		OrdinarySet actual = e.complement();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty set as the complement of the universal set")
	void returns_empty_set_as_complement_of_universal_set() {
		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = u.complement();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the original set after calling complement twice")
	void returns_original_set_on_double_complement() {
		OrdinarySet a = new OrdinarySet(BYU, SLCC, WEST);
		OrdinarySet expected = new OrdinarySet(BYU, SLCC, WEST);
		OrdinarySet actual = a.complement().complement();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify the original set after calling complement")
	void does_not_modify_original_set_after_complement() {
		OrdinarySet original = new OrdinarySet(BYU, SNOW);
		a.complement();
		assertEquals(original, a);
	}

	// -------------------------------------------------------------------------
	// union method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return all elements of both sets from the union of two sets")
	void returns_all_elements_of_both_sets_from_union_of_two_sets() {
		OrdinarySet expected = new OrdinarySet(BYU, SNOW, WEST);
		OrdinarySet actual = a.union(b);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return set A for the union of two duplicates of set A")
	void returns_set_a_for_union_of_two_duplicates_of_set_a() {
		OrdinarySet copyOfA = new OrdinarySet(BYU, SNOW);

		OrdinarySet expected = new OrdinarySet(BYU, SNOW);
		OrdinarySet actual = a.union(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return set A for the union of set A and an empty set")
	void returns_set_a_for_union_of_set_a_and_empty_set() {
		OrdinarySet expected = new OrdinarySet(BYU, SNOW);
		OrdinarySet actual = a.union(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return the same result for A union B, as B union A")
	void returns_same_result_for_a_union_b_as_b_union_a() {
		assertEquals(a.union(b), b.union(a));
	}

	@Test
	@DisplayName("should not modify either original set after calling union")
	void does_not_modify_either_original_set_after_union() {
		OrdinarySet originalA = new OrdinarySet(BYU, SNOW);
		OrdinarySet originalB = new OrdinarySet(SNOW, WEST);

		a.union(b);

		assertAll(() -> assertEquals(originalA, a, "Set A was modified"),
				() -> assertEquals(originalB, b, "Set B was modified"));
	}

	// -------------------------------------------------------------------------
	// intersection method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the single common element from the intersection of two sets")
	void returns_single_common_element_from_intersection_of_two_sets() {
		OrdinarySet expected = new OrdinarySet(SNOW);
		OrdinarySet actual = a.intersection(b);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty set from the intersection of two disjoint sets")
	void returns_empty_set_from_intersection_of_two_disjoint_sets() {
		OrdinarySet disjoint = new OrdinarySet(EAGLE, WEST);

		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = a.intersection(disjoint);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return set A from the intersection of set A and the universal set")
	void returns_set_a_from_intersection_of_set_a_and_universal_set() {
		OrdinarySet expected = new OrdinarySet(BYU, SNOW);
		OrdinarySet actual = a.intersection(u);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty set from the intersection of set A and an empty set")
	void returns_empty_set_from_intersection_of_set_a_and_empty_set() {
		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = a.intersection(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify either original set after calling intersection")
	void does_not_modify_either_original_set_after_intersection() {
		OrdinarySet originalA = new OrdinarySet(BYU, SNOW);
		OrdinarySet originalB = new OrdinarySet(SNOW, WEST);

		a.intersection(b);

		assertAll(() -> assertEquals(originalA, a, "Set A was modified"),
				() -> assertEquals(originalB, b, "Set B was modified"));
	}

	// -------------------------------------------------------------------------
	// difference method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return A - B and B - A for the difference of two overlappings sets")
	void returns_a_minus_b_and_b_minus_a_for_overlapping_sets() {
		OrdinarySet expectedAMinusB = new OrdinarySet(BYU);
		OrdinarySet expectedBMinusA = new OrdinarySet(WEST);

		// Actual result of A - B
		OrdinarySet actualAMinusB = a.difference(b);
		assertEquals(expectedAMinusB, actualAMinusB);

		// Actual result of B - A
		OrdinarySet actualBMinusA = b.difference(a);
		assertEquals(expectedBMinusA, actualBMinusA);
	}

	@Test
	@DisplayName("should return an empty set for the difference of two duplicate sets")
	void returns_empty_set_for_difference_of_two_duplicate_sets() {
		OrdinarySet copyOfA = new OrdinarySet(BYU, SNOW);

		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = a.difference(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return set A for the difference of set A and an empty set")
	void returns_set_a_for_difference_of_set_a_and_empty_set() {
		OrdinarySet expected = new OrdinarySet(BYU, SNOW);
		OrdinarySet actual = a.difference(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty set for the difference of an empty set and set A")
	void returns_empty_set_for_difference_of_empty_set_and_set_a() {
		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = e.difference(a);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify either original set after calling difference")
	void does_not_modify_either_original_set_after_difference() {
		OrdinarySet originalA = new OrdinarySet(BYU, SNOW);
		OrdinarySet originalB = new OrdinarySet(SNOW, WEST);

		a.difference(b);

		assertAll(() -> assertEquals(originalA, a, "Set A was modified"),
				() -> assertEquals(originalB, b, "Set B was modified"));
	}

	// -------------------------------------------------------------------------
	// symmetricDifference method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return the symmetric difference of two overlapping sets")
	void returns_symmetric_difference_of_two_overlapping_sets() {
		OrdinarySet expected = new OrdinarySet(BYU, WEST);

		// Should be the equivalent of using difference and union together
		OrdinarySet duActual = a.difference(b).union(b.difference(a));
		assertEquals(expected, duActual);

		// Using symmetricDifference
		OrdinarySet sdActual = a.symmetricDifference(b);
		assertEquals(expected, sdActual);

		assertEquals(duActual, sdActual);
	}

	@Test
	@DisplayName("should return an empty set for the symmetric difference of two duplicate sets")
	void returns_empty_set_for_symmetric_difference_of_two_duplicate_sets() {
		OrdinarySet copyOfA = new OrdinarySet(BYU, SNOW);

		OrdinarySet expected = new OrdinarySet();
		OrdinarySet actual = a.symmetricDifference(copyOfA);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return set A for the symmetric difference of set A and an empty set")
	void returns_set_a_for_symmetric_difference_of_set_a_and_empty_set() {
		OrdinarySet expected = new OrdinarySet(BYU, SNOW);
		OrdinarySet actual = a.symmetricDifference(e);
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should not modify either original set after calling symmetric difference")
	void does_not_modify_either_original_set_after_symmetric_difference() {
		OrdinarySet originalA = new OrdinarySet(BYU, SNOW);
		OrdinarySet originalB = new OrdinarySet(SNOW, WEST);

		a.symmetricDifference(b);

		assertAll(() -> assertEquals(originalA, a, "Set A was modified"),
				() -> assertEquals(originalB, b, "Set B was modified"));
	}

	// -------------------------------------------------------------------------
	// toBitString method
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should convert an empty set to all zeros")
	void converts_empty_set_to_all_zeros() {
		String expected = "000000000000";
		String actual = e.toBitString();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should properly handle the beginning and end indices of the set")
	void handles_beginning_and_end_indices_of_sets() {
		OrdinarySet a = new OrdinarySet(BYU, SLCC, WEST);

		String expected = "100100000001";
		String actual = a.toBitString();
		assertEquals(expected, actual);
	}

	// -------------------------------------------------------------------------
	// toString override
	// -------------------------------------------------------------------------

	@Test
	@DisplayName("should return a populated set in the expected string output order")
	void returns_populated_set_as_expected_string_output_order() {
		OrdinarySet a = new OrdinarySet(SNOW, BYU);

		String expected = "{ Brigham Young University, Snow College }";
		String actual = a.toString();
		assertEquals(expected, actual);
	}

	@Test
	@DisplayName("should return an empty set as a string of empty brackets")
	void returns_empty_set_as_string_of_empty_brackets() {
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
	@DisplayName("should be equal in both directions for sets with the same elements given in a different order")
	void equals_is_symmetric_for_same_elements_in_different_order() {
		OrdinarySet reordered = new OrdinarySet(SNOW, BYU);
		assertAll(() -> assertTrue(a.equals(reordered), "a.equals(reordered)"),
				() -> assertTrue(reordered.equals(a), "reordered.equals(a)"));
	}

	@Test
	@DisplayName("should not be equal to a set with different elements")
	void not_equal_for_different_elements() {
		assertFalse(a.equals(b));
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
	@DisplayName("should return equal hash codes for equal sets")
	void equal_sets_have_equal_hash_codes() {
		OrdinarySet reordered = new OrdinarySet(SNOW, BYU);
		assertEquals(a.hashCode(), reordered.hashCode());
	}

}