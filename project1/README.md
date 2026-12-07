# Project 1 — Sorting Algorithm Comparison

CS 2430: Discrete Structures — Programming Project 1, Summer 2026

Implements and compares merge sort, quick sort, heap sort, and shaker sort by
counting element comparisons across input sizes n = 4, 6, and 8. Every
permutation of the integers 1..n is generated and sorted by each algorithm,
so the results table reports exact minimum, maximum, and average comparison
counts.

## Requirements

- Java 11 or newer
- No external dependencies for building and running the program

## Build and Run

From `/project1`:

	javac -d out src/main/Main.java src/main/sort/*.java src/main/permutations/*.java src/main/utils/*.java
	java -cp out main.Main

No command-line arguments; input sizes and data generation are hard-coded.

The program prints a min/max/avg summary table to the console and writes a
full per-run log (input, sorted output, and comparison count for every
permutation) to `output/results.txt`.

To capture the console output:

	java -cp out main.Main > output/console.txt

In Eclipse: right-click `Main.java` -> Run As -> Java Application.

## Tests

JUnit 5 tests live in `src/test`:
- `sort/SortTest`
- `permutations/PermutationsTest`
- `utils/ArrayUtilsTest`

The suite runs from Eclipse: import the repository as an existing Eclipse
project, then right-click a test class or `src/test` -> Run As -> JUnit Test.
Building and running the program itself does not
require JUnit.

## Files

	src/main/Main.java                        entry point
	src/main/sort/MergeSort.java              merge sort
	src/main/sort/QuickSort.java              quick sort
	src/main/sort/HeapSort.java               heap sort
	src/main/sort/ShakerSort.java             shaker (cocktail) sort
	src/main/sort/ComparisonCounter.java      counts every comparison
	src/main/permutations/Permutations.java   all permutations of 1..n
	src/main/utils/ArrayUtils.java            swap helper
	src/test/...                              JUnit 5 test suite
	output/results.txt                        full per-run log from the latest run
