/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 2 – Summer 2026
 * File:        Main.java
 * Description: Runs the hard-coded ordinary set and multiset test cases, prints
 *              the labeled results to the console, and writes the same results
 *              to the output file.
 */
package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import main.sets.MultiSet;
import main.sets.OrdinarySet;
import main.sets.UniversalSet;

/**
 * Entry point for Programming Project 2.
 * <p>
 * Builds a report containing the universal set, the ordinary set operations,
 * and the multiset operations for multiple inputs. The report is printed to the
 * console and written to output/results.txt.
 */
public class Main {

	private static final int OUTPUT_DIVIDER_WIDTH = 72;

	private static final String DIVIDER = "=".repeat(OUTPUT_DIVIDER_WIDTH);

	private static final String NL = System.lineSeparator();

	private static final Path OUTPUT_PATH = Path.of("output", "results.txt");

	public static void main(String[] args) {
		generateResults();
	}

	/**
	 * Builds the full report, prints it to the console, and writes it to
	 * output/results.txt.
	 */
	private static void generateResults() {
		StringBuilder results = new StringBuilder();

		results.append(titleAndLegend());
		results.append(NL).append(ordinarySetCases());
		results.append(NL).append(multiSetCases());

		System.out.print(results);
		writeResults(results);
	}

	// -------------------------------------------------------------------------
	// Report sections
	// -------------------------------------------------------------------------

	/**
	 * Returns the title block with a two-column legend that maps each universal set
	 * index to its element.
	 *
	 * @return the formatted title and legend, ending with a line separator
	 */
	private static String titleAndLegend() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("CS-2430 – Programming Project 2: Set Operations"));
		sb.append(String.format("Universal set U (n = %d), in index order:%n%n", UniversalSet.size()));

		String indexCell = "%4d";
		int textCellWidth = (OUTPUT_DIVIDER_WIDTH / 2) - 4;
		String textCell = "%-" + textCellWidth + "s";

		for (int i = 0; i < UniversalSet.size(); i++) {
			sb.append(String.format(indexCell, i));
			sb.append(String.format(textCell, "  " + UniversalSet.elementAt(i)));

			if (i % 2 == 1 || i == UniversalSet.size() - 1) {
				sb.append(NL);
			}
		}

		return sb.toString();
	}

	/**
	 * Returns Part 1: three ordinary set test cases, each showing A, B, and the
	 * results of every ordinary set operation.
	 * <ol>
	 * <li>Overlapping sets: elements in A only, elements in B only, both, and
	 * neither.</li>
	 * <li>Disjoint sets: A ∩ B is empty, A − B is A, and A ⊕ B equals A ∪ B.</li>
	 * <li>Universal set and empty set: NOT(A) is empty, and every other result is
	 * either U or the empty set.</li>
	 * </ol>
	 *
	 * @return formatted Part 1 section
	 */
	private static String ordinarySetCases() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("Part 1 - Ordinary set operations"));

		// Case 1
		OrdinarySet ordinaryCaseOneA = new OrdinarySet("Salt Lake Community College", "Snow College",
				"University of Utah", "Utah Valley University");
		OrdinarySet ordinaryCaseOneB = new OrdinarySet("Brigham Young University", "Salt Lake Community College",
				"Utah Valley University", "Weber State University");
		sb.append(caseHeader("Set Case 1: Overlapping sets"));
		sb.append(ordinarySetReport(ordinaryCaseOneA, ordinaryCaseOneB)).append(NL);

		// Case 2
		OrdinarySet ordinaryCaseTwoA = new OrdinarySet("Brigham Young University", "Eagle Gate College",
				"Salt Lake Community College", "Snow College");
		OrdinarySet ordinaryCaseTwoB = new OrdinarySet("University of Utah", "Utah State University",
				"Weber State University", "Westminster University");
		sb.append(caseHeader("Set Case 2: Disjoint sets"));
		sb.append(ordinarySetReport(ordinaryCaseTwoA, ordinaryCaseTwoB)).append(NL);

		// Case 3
		OrdinarySet ordinaryCaseThreeA = universe();
		OrdinarySet ordinaryCaseThreeB = new OrdinarySet();
		sb.append(caseHeader("Set Case 3: Universal set and empty set"));
		sb.append(ordinarySetReport(ordinaryCaseThreeA, ordinaryCaseThreeB));

		return sb.toString();
	}

	/**
	 * Returns Part 2: three multiset test cases, each showing A, B, and the results
	 * of every multiset operation.
	 * <ol>
	 * <li>Overlapping multisets: includes a common element where A's count is
	 * larger, one where B's is larger, one where they are equal, and elements in
	 * only A or only B.</li>
	 * <li>Identical multisets: union and intersection equal A, A − B is empty, and
	 * A + B doubles every count.</li>
	 * <li>B's count is at least the count of A for every element: A − B is empty
	 * because every subtraction reaches 0.</li>
	 * </ol>
	 *
	 * @return formatted Part 2 section
	 */
	private static String multiSetCases() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("Part 2 - Multiset operations"));

		// Case 1
		MultiSet multiSetCaseOneA = new MultiSet("Brigham Young University", "Salt Lake Community College",
				"Salt Lake Community College", "Salt Lake Community College", "Salt Lake Community College",
				"Snow College", "Snow College", "Utah Valley University", "Utah Valley University");
		MultiSet multiSetCaseOneB = new MultiSet("Brigham Young University", "Brigham Young University",
				"Brigham Young University", "Salt Lake Community College", "Snow College", "Snow College",
				"Weber State University", "Weber State University");
		sb.append(caseHeader("Multiset Case 1: Overlapping multisets"));
		sb.append(multiSetReport(multiSetCaseOneA, multiSetCaseOneB)).append(NL);

		// Case 2
		MultiSet multiSetCaseTwoA = new MultiSet("Brigham Young University", "Salt Lake Community College",
				"Salt Lake Community College", "Salt Lake Community College", "Snow College", "Snow College");
		MultiSet multiSetCaseTwoB = new MultiSet("Brigham Young University", "Salt Lake Community College",
				"Salt Lake Community College", "Salt Lake Community College", "Snow College", "Snow College");
		sb.append(caseHeader("Multiset Case 2: Identical multisets"));
		sb.append(multiSetReport(multiSetCaseTwoA, multiSetCaseTwoB)).append(NL);

		// Case 3
		MultiSet multiSetCaseThreeA = new MultiSet("Brigham Young University", "Brigham Young University",
				"Snow College", "Snow College");
		MultiSet multiSetCaseThreeB = new MultiSet("Brigham Young University", "Brigham Young University",
				"Brigham Young University", "Snow College", "Snow College", "Westminster University");
		sb.append(caseHeader("Multiset Case 3: B >= A for every element"));
		sb.append(multiSetReport(multiSetCaseThreeA, multiSetCaseThreeB));

		return sb.toString();
	}

	// -------------------------------------------------------------------------
	// Operation reports
	// -------------------------------------------------------------------------

	/**
	 * Applies every ordinary set operation to {@code a} and {@code b} and returns
	 * the results as labeled text.
	 * <p>
	 * Each set is shown on two lines, with its bit string followed by element-name
	 * listing. A and B are listed first, followed by NOT(A), A ∪ B, A ∩ B, A − B,
	 * and A ⊕ B, in that order.
	 *
	 * @param a the first operand; also the operand of the complement
	 * @param b the second operand
	 * @return the formatted operands and results
	 */
	private static String ordinarySetReport(OrdinarySet a, OrdinarySet b) {
		StringBuilder sb = new StringBuilder();

		Map<String, OrdinarySet> results = new LinkedHashMap<>();
		results.put("NOT(A)", a.complement());
		results.put("A ∪ B", a.union(b));
		results.put("A ∩ B", a.intersection(b));
		results.put("A − B", a.difference(b));
		results.put("A ⊕ B", a.symmetricDifference(b));

		sb.append(formatOrdinarySet("A", a));
		sb.append(formatOrdinarySet("B", b)).append(NL);

		for (Map.Entry<String, OrdinarySet> r : results.entrySet()) {
			sb.append(formatOrdinarySet(r.getKey(), r.getValue()));
		}

		return sb.toString();
	}

	/**
	 * Formats one labeled ordinary set as two lines: the label and the set's bit
	 * string, then the set's element-name listing under it.
	 *
	 * @param label the name shown for this set, such as {@code "A"} or
	 *              {@code "A ∪ B"}
	 * @param set   the set to format
	 * @return two formatted lines
	 */
	private static String formatOrdinarySet(String label, OrdinarySet set) {
		return String.format("%-10sbits: %s%n%-10s set: %s%n", label, set.toBitString(), "", set);
	}

	/**
	 * Applies every multiset operation to {@code a} and {@code b} and returns the
	 * results as labeled text.
	 * <p>
	 * Each multiset is shown on two lines: its count string followed by its
	 * element-name listing. A and B are listed first, followed by A ∪ B, A ∩ B, A +
	 * B, and A − B, in that order.
	 *
	 * @param a the first operand
	 * @param b the second operand
	 * @return formatted operands and results
	 */
	private static String multiSetReport(MultiSet a, MultiSet b) {
		StringBuilder sb = new StringBuilder();

		Map<String, MultiSet> results = new LinkedHashMap<>();
		results.put("A ∪ B", a.union(b));
		results.put("A ∩ B", a.intersection(b));
		results.put("A + B", a.sum(b));
		results.put("A − B", a.difference(b));

		sb.append(formatMultiSet("A", a));
		sb.append(formatMultiSet("B", b)).append(NL);

		for (Map.Entry<String, MultiSet> r : results.entrySet()) {
			sb.append(formatMultiSet(r.getKey(), r.getValue()));
		}

		return sb.toString();
	}

	/**
	 * Formats one labeled multiset as two lines: the label and the multiset's count
	 * array, then its element-name listing with counts under it.
	 *
	 * @param label the name shown for this multiset, such as {@code "A"} or
	 *              {@code "A + B"}
	 * @param set   the multiset to format
	 * @return two formatted lines
	 */
	private static String formatMultiSet(String label, MultiSet set) {
		return String.format("%-10scount: %s%n%-10s  bag: %s%n", label, set.toCountString(), "", set);
	}

	// -------------------------------------------------------------------------
	// Helpers
	// -------------------------------------------------------------------------

	/**
	 * Formats a section title between two divider lines, followed by a blank line.
	 *
	 * @param title the section title
	 * @return formatted section header
	 */
	private static String sectionHeader(String title) {
		return String.format("%s%n%s%n%s%n%n", DIVIDER, title, DIVIDER);
	}

	/**
	 * Formats a test case title as {@code --- title ---}, followed by a blank line.
	 *
	 * @param title the test case title
	 * @return formatted case header
	 */
	private static String caseHeader(String title) {
		return String.format("--- %s ---%n%n", title);
	}

	/**
	 * Builds the full universal set from {@code UniversalSet}, so the test data
	 * does not need to list every element by name.
	 *
	 * @return an ordinary set containing the universal set
	 */
	private static OrdinarySet universe() {
		String[] names = new String[UniversalSet.size()];

		for (int i = 0; i < names.length; i++) {
			names[i] = UniversalSet.elementAt(i);
		}

		return new OrdinarySet(names);
	}

	// -------------------------------------------------------------------------
	// Output
	// -------------------------------------------------------------------------

	/**
	 * Writes the full results to {@code OUTPUT_PATH}, creating the output folder if
	 * it does not exist. Overwrites any existing file.
	 *
	 * @param results the text to write
	 */
	private static void writeResults(CharSequence results) {
		try {
			Files.createDirectories(OUTPUT_PATH.getParent());
			Files.writeString(OUTPUT_PATH, results);

			System.out.printf("%n...%n%nResults written to %s%n", OUTPUT_PATH.toAbsolutePath());
		} catch (IOException e) {
			System.err.println("Could not write results: " + e.getMessage());
		}
	}

}