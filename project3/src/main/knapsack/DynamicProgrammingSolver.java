/*
 * Name:        Elli Steck
 * Course:      CS-2430, Section 501
 * Project:     Programming Project 3 – Summer 2026
 * File:        DynamicProgrammingSolver.java
 * Description: Pseudocode for a dynamic programming approach to selecting
 *              the highest-rated shuttle payload within the weight limit.
 */
package main.knapsack;

public class DynamicProgrammingSolver {

	// DynamicProgrammingSolver(experiments, capacity)
	// experiments: the n available experiments, each carrying a weight and a rating
	// capacity:    the shuttle's weight limit, in kilograms
	// Returns:     the valid payload with the highest total rating

	// 1. Build the cache
	//    Each row of the cache represents one payload under consideration
	//    and tracks three things about it:
	//      - bits:   which experiments are added; bit i is set when
	//                experiment i has been added
	//      - rating: the payload's total rating
	//      - weight: the payload's total weight
	//    The cache begins with a single empty payload: no bits set, and both
	//    totals at zero.

	// cache = [ (bits 0, rating 0, weight 0) ]
	// RETURN best row of addToCache(cache, 0)   (see step 2)

	// recursive addToCache(cache, i)
	//   Base case: once every experiment has been considered, the
	//   cache holds every valid payload, so the recursion ends.
	//   IF i == n
	//     RETURN cache

	//   Build a copy of every cached row with experiment i added to it. Each
	//   copy inherits the totals of the row it came from, so extending a
	//   payload costs one addition rather than totaling it from scratch.
	//   newRows = empty list
	//   FOR EACH row IN cache
	//     newWeight = row.weight + experiments[i].weight

	//     Reject any copy whose new total weight would exceed the
	//     capacity. Adding experiments never removes weight, so a payload
	//     over the limit is immediately invalid; everything built from it would
	//     be invalid too.
	//     IF newWeight <= capacity
	//       ADD (row.bits with bit i set,
	//            row.rating + experiments[i].rating,
	//            newWeight) TO newRows

	//   APPEND newRows TO cache

	//   RETURN addToCache(cache, i + 1)

	// 2. Choose the best payload
	//    addToCache guarantees every row in the finished cache is valid, so the
	//    only decision left is which row rates highest. A row's bits already
	//    record which experiments it carries, so the winner needs no
	//    reconstruction.
	//    best = the cache row with the highest rating
	//    RETURN Payload(experiments whose bits are set in best.bits, capacity)

}
