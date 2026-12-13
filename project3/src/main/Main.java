/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        Main.java
 * Description: Runs each payload selection strategy on the assignment's
 *              experiments, prints the formatted results to the console, and
 *              writes the same results to the output file.
 */
package main;

import static main.knapsack.ExperimentCatalog.EXPERIMENTS;
import static main.knapsack.ExperimentCatalog.MAX_WEIGHT;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import main.knapsack.BruteForceSolver;
import main.knapsack.Experiment;
import main.knapsack.GreedySolver;
import main.knapsack.Payload;

/**
 * Entry point for Programming Project 3. Runs the greedy and brute-force
 * strategies on the 12 shuttle experiments and produces a plain-text report of
 * the results, formatted for copying into the written report.
 */
public class Main {

	private static final int OUTPUT_LINE_WIDTH = 72;
	private static final String HEADER_DIVIDER = "=".repeat(OUTPUT_LINE_WIDTH);
	private static final String ROW_DIVIDER = "-".repeat(OUTPUT_LINE_WIDTH);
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
		results.append(NL).append(threeGreedyStrategies());
		results.append(NL).append(bruteForceSearch());
		results.append(NL).append(comparisonSummary());

		System.out.print(results);
		writeResults(results);
	}

	// -------------------------------------------------------------------------
	// Report sections
	// -------------------------------------------------------------------------

	/**
	 * Formats the report title and a table of all available experiments.
	 *
	 * @return the formatted title and experiment table
	 */
	private static String titleAndLegend() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("CS-2430 - Programming Project 3: Optimal Selection"));
		sb.append(payloadHeader("All experiments"));
		sb.append(String.format("Capacity: %d kg%n%n", MAX_WEIGHT));
		sb.append(formatTable(EXPERIMENTS));

		return sb.toString();
	}

	/**
	 * Runs the three greedy strategies (highest rating first, lightest first, and
	 * best ratio first) and formats each resulting payload with its totals.
	 *
	 * @return the formatted Part 1 section
	 */
	private static String threeGreedyStrategies() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("Part 1 - Three greedy strategies"));

		Payload highestRating = GreedySolver.highestRatingFirst(EXPERIMENTS, MAX_WEIGHT);
		sb.append(formatPayload("\"Highest\" rating", highestRating));

		Payload lowestWeight = GreedySolver.lightestFirst(EXPERIMENTS, MAX_WEIGHT);
		sb.append(NL).append(formatPayload("\"Lowest\" weight", lowestWeight));

		Payload bestRatio = GreedySolver.bestRatioFirst(EXPERIMENTS, MAX_WEIGHT);
		sb.append(NL).append(formatPayload("\"Best\" ratio", bestRatio));

		return sb.toString();
	}

	/**
	 * Runs the brute-force search and formats the three highest-rated valid
	 * payloads, marking the optimal one.
	 *
	 * @return the formatted Part 2 section
	 */
	private static String bruteForceSearch() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("Part 2 - Brute force search"));

		List<Payload> results = BruteForceSolver.validPayloads(EXPERIMENTS, MAX_WEIGHT);
		sb.append(String.format("Searched %.0f subsets, found %d valid payloads (<= %d kg)%n%n",
				Math.pow(2, EXPERIMENTS.size()), results.size(), MAX_WEIGHT));
		sb.append(formatPayload("Optimal selection", results.get(0)));
		sb.append(NL).append(formatPayload("Second-best selection", results.get(1)));
		sb.append(NL).append(formatPayload("Third-best selection", results.get(2)));
		sb.append(NL).append(formatPayload("Tie: Third-best selection", results.get(3)));

		return sb.toString();
	}

	/**
	 *
	 * @return
	 */
	private static String comparisonSummary() {
		StringBuilder sb = new StringBuilder();

		sb.append(sectionHeader("Part 3 - Comparison summary"));
		sb.append(wrap("Results of greedy strategies...")).append(NL);
		sb.append(wrap("Result of brute force strategy...")).append(NL);
		sb.append(wrap("Summary of which strategies found the optimal payload...")).append(NL);

		return sb.toString();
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
		return String.format("%s%n%s%n%s%n%n", HEADER_DIVIDER, title, HEADER_DIVIDER);
	}

	/**
	 * Formats experiments as a table with columns for number, name, weight, rating,
	 * and rating-to-weight ratio.
	 *
	 * @param experiments the experiments to list, in display order
	 * @return the formatted table, including the column header row
	 */
	private static String formatTable(List<Experiment> experiments) {
		StringBuilder sb = new StringBuilder();

		String numberCell = "%4s";
		String nameCell = "%-38s";
		String weightCell = "%13s";
		String ratingCell = "%9s";

		sb.append(String.format(numberCell, "#"));
		sb.append(String.format(nameCell, "   Experiment"));
		sb.append(String.format(weightCell, "Weight (kg)"));
		sb.append(String.format(ratingCell, "Rating"));
		sb.append(String.format("%8s", "Ratio"));
		sb.append(NL).append(ROW_DIVIDER).append(NL);

		for (Experiment experiment : experiments) {
			sb.append(String.format(numberCell, experiment.number()));
			sb.append(String.format(nameCell, "   " + experiment.name()));
			sb.append(String.format(weightCell, experiment.weight()));
			sb.append(String.format(ratingCell, experiment.rating()));
			sb.append(String.format("%8.3f", experiment.ratio()));
			sb.append(NL);
		}

		return sb.toString();
	}

	/**
	 * Formats one payload: a header, its totals, and a table of its experiments.
	 *
	 * @param title   the payload title
	 * @param payload the payload to format
	 * @return the formatted payload
	 */
	private static String formatPayload(String title, Payload payload) {
		StringBuilder sb = new StringBuilder();

		sb.append(payloadHeader(title));
		sb.append(String.format("Total weight: %d kg / %d kg%nTotal rating: %d%n%n", payload.totalWeight(),
				payload.capacity(), payload.totalRating()));
		sb.append(formatTable(payload.experiments()));

		return sb.toString();
	}

	/**
	 * Formats a payload title centered within a line, followed by a blank line.
	 *
	 * @param title the payload title; must be shorter than the output width
	 * @return the formatted payload header
	 */
	private static String payloadHeader(String title) {
		int lineWidth = (OUTPUT_LINE_WIDTH - title.length()) / 2;
		int offset = title.length() % 2 == 0 ? 2 : 1;
		return String.format("%s %s %s%n%n", "-".repeat(lineWidth - offset), title, "-".repeat(lineWidth));
	}

	/**
	 * Wraps text so no line is longer than the given width, breaking at spaces.
	 *
	 * @param text  the text to wrap; should not contain line breaks
	 * @param width the maximum line length, in characters
	 * @return the wrapped text
	 */
	private static String wrap(String text) {
		StringBuilder sb = new StringBuilder();
		int lineLength = 0;

		for (String word : text.split(" ")) {
			if (lineLength > 0 && lineLength + 1 + word.length() > OUTPUT_LINE_WIDTH) {
				// The word won't fit on this line, so start a new one
				sb.append(NL);
				lineLength = 0;
			} else if (lineLength > 0) {
				// The word fits, so separate it from the previous word
				sb.append(' ');
				lineLength++;
			}

			sb.append(word);
			lineLength += word.length();
		}

		return sb.toString();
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
