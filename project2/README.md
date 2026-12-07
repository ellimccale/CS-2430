# Project 2 — Sets and Multisets

CS 2430: Discrete Structures — Programming Project 2, Summer 2026

Implements ordinary sets and multisets over a universal set of twelve Utah
colleges and universities and applies every operation to hard-coded test cases.
Ordinary sets are stored as boolean arrays; multisets are stored as arrays of
element counts. The program prints a labeled report of ordinary set operations
(complement, union, intersection, difference, symmetric difference) and
multiset operations (union, intersection, sum, difference) to the console and
writes the same report to `output/results.txt`.

## Requirements

- Java 11 or newer
- No external dependencies for building and running the program

## Build and Run

From `/project2`:

	javac -d out src/main/Main.java src/main/sets/*.java
	java -cp out main.Main

No command-line arguments; test data is hard-coded.

The program prints a report to the console — the universal set legend, Part 1
(ordinary set operations, three cases), and Part 2 (multiset operations, three
cases) — and writes the same text to `output/results.txt`.

To capture the console output:

	java -cp out main.Main > output/console.txt

In Eclipse: right-click `Main.java` -> Run As -> Java Application.

## Tests

JUnit 5 tests live in `src/test`:
- `sets/UniversalSetTest`
- `sets/OrdinarySetTest`
- `sets/MultiSetTest`

The suite runs from Eclipse: import the repository as an existing Eclipse
project, then right-click a test class or `src/test` -> Run As -> JUnit Test.
Building and running the program itself does not require JUnit.

## Files

	src/main/Main.java                 entry point
	src/main/sets/UniversalSet.java    the universal set
	src/main/sets/OrdinarySet.java     boolean-array set; complement, union, intersection, difference, symmetric difference
	src/main/sets/MultiSet.java        count-array multiset; union, intersection, sum, difference
	src/test/...                       JUnit 5 test suite
	output/results.txt                 labeled results from the latest run