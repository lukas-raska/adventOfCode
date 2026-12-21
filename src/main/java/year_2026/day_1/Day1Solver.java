package year_2026.day_1;

import shared.Solver;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1Solver implements Solver {

    private final List<Integer> idList;

    Day1Solver(List<String> data) {
        this.idList = data.stream()
                .map(Integer::parseInt)
                .toList();
    }

    @Override
    public String part1() {

        int result = this.idList.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        return String.valueOf(result);
    }

    @Override
    public String part2() {
        int result = this.idList.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);

        return String.valueOf(result);
    }
}
