# Project 3 — Optimal Selection

CS 2430: Discrete Structures — Programming Project 3, Summer 2026

Implements three greedy strategies (highest rating first, lightest first, and
best rating-to-weight ratio first) and a brute-force exhaustive search for
selecting space shuttle payloads. Each strategy builds a payload from twelve
hard-coded experiments without exceeding the 700 kg capacity; the brute-force
search generates all 4,096 possible subsets and ranks the valid ones by
rating, giving the true optimal payload for comparison. The extra-credit
dynamic programming solution is not implemented.

## Requirements

- Java 16 or newer (the code uses records, introduced in Java 16)
- No external dependencies for building and running the program

## Build and Run

From `/project3`:

	javac -d out src/main/Main.java src/main/knapsack/*.java
	java -cp out main.Main

No command-line arguments; the experiment catalog and capacity are hard-coded.

The program prints a labeled report to the console — the experiment catalog,
Part 1 (the three greedy strategies), Part 2 (brute-force search with the
three highest-rated valid subsets), and Part 3 (a comparison summary) — and
writes the same text to `output/results.txt`.

To capture the console output:

	java -cp out main.Main > output/console.txt

In Eclipse: right-click `Main.java` -> Run As -> Java Application.

## Tests

JUnit 5 tests live in `src/test`:
- `knapsack/ExperimentTest`
- `knapsack/ExperimentCatalogTest`
- `knapsack/PayloadTest`
- `knapsack/GreedySolverTest`
- `knapsack/BruteForceSolverTest`

The suite runs from Eclipse: import the repository as an existing Eclipse
project, then right-click a test class or `src/test` -> Run As -> JUnit Test.
Building and running the program itself does not require JUnit.

## Files

	src/main/Main.java                        entry point; formats and writes the results
	src/main/knapsack/Experiment.java         one experiment: number, name, weight, rating
	src/main/knapsack/ExperimentCatalog.java  the 12 experiments and the 700 kg capacity
	src/main/knapsack/Payload.java            a selection of experiments; rejects invalid totals
	src/main/knapsack/GreedySolver.java       the three greedy strategies
	src/main/knapsack/BruteForceSolver.java   exhaustive search; ranks every valid payload
	src/test/...                              JUnit 5 test suite
	output/results.txt                        labeled results from the latest run
