package year_2015.day_17;

import shared.Solver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Solver_2015_17 implements Solver {

    private final int eggnogAmount;
    private final int[] containers;

    Solver_2015_17(int eggnogAmount,
                   List<String> input) {
        this.eggnogAmount = eggnogAmount;
        this.containers = input.stream()
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    @Override
    public String part1() {
        int totalCombinations = getContainersCombinations().length;
        return String.valueOf(totalCombinations);
    }

    @Override
    public String part2() {

        int minCombinationLength =
                Arrays.stream(getContainersCombinations())
                        .mapToInt(combination -> combination.length)
                        .min().orElseThrow();

        long combinationsWithMinLength = Arrays.stream(getContainersCombinations())
                .filter(combination-> combination.length == minCombinationLength)
                .count();

        return String.valueOf(combinationsWithMinLength);
    }

    private int[][] getContainersCombinations() {

        List<boolean[]> combinations = new ArrayList<>();
        generateContainerCombinations(new boolean[this.containers.length], combinations, this.eggnogAmount, 0);

        return combinations.stream()
                .map(
                        combination -> IntStream.range(0, this.containers.length)
                                .filter(i -> combination[i])
                                .map(i -> this.containers[i])
                                .toArray()
                )
                .toArray(int[][]::new);
    }

    private void generateContainerCombinations(boolean[] usedContainers,
                                               List<boolean[]> combinations,
                                               int remaining,
                                               int availableContainerIndex) {

        if (remaining == 0) {
            combinations.add(Arrays.copyOf(usedContainers, usedContainers.length));
        }

        for (int i = availableContainerIndex; i < this.containers.length; i++) {

            if (!usedContainers[i] && remaining >= this.containers[i]) {
                usedContainers[i] = true;
                generateContainerCombinations(usedContainers, combinations, remaining - this.containers[i], i + 1);
                usedContainers[i] = false;
            }
        }

    }
}
