package main;

import java.util.List;

import main.knapsack.Experiment;
import main.knapsack.Payload;

public class Main {

	public static void main(String[] args) {
		Payload payload = new Payload(List.of(
			new Experiment(3, "Test Experiment C", 30, 5),
			new Experiment(2, "Test Experiment B", 20, 1),
			new Experiment(1, "Test Experiment A", 10, 2)
		), 100);
		System.out.println(payload.experiments());
	}

}
