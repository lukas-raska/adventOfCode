package year_2015.day_13;

import shared.Solver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_13 implements Solver {

    private final static String NAME_REGEX = "[A-Z]{1}[a-z]+";
    private final static Pattern LINE_PATTERN = Pattern.compile(
            "(%1$s) would (gain|lose) (\\d+) happiness units by sitting next to (%1$s).".formatted(NAME_REGEX));

    private final Map<String, Map<String, Integer>> happinessMap;

    Solver_2015_13(List<String> input) {
        this.happinessMap = parseInput(input);
    }

    @Override
    public String part1() {

        int maxHappiness = getAllPossibleArrangements().stream()
                .mapToInt(this::countHappiness)
                .max().orElseThrow();
        return String.valueOf(maxHappiness);
    }

    @Override
    public String part2() {

        this.happinessMap.put("Me",null);
        int maxHappiness = getAllPossibleArrangements().stream()
                .mapToInt(this::countHappiness)
                .max().orElseThrow();

        return String.valueOf(maxHappiness);
    }

    private Map<String, Map<String, Integer>> parseInput(List<String> input) {

        Map<String, Map<String, Integer>> map = new HashMap<>();
        input.stream().forEach(line -> parseInputLine(line, map));

        return map;
    }

    private List<List<String>> getAllPossibleArrangements() {

        List<List<String>> possible = new ArrayList<>();
        generatePossibleSeatingPlans(new ArrayList<>(), possible);

        return possible;
    }

    private void generatePossibleSeatingPlans(List<String> seated,
                                              List<List<String>> possibleArrangements) {

        if (seated.size() == this.happinessMap.size()) {
            possibleArrangements.add(new ArrayList<>(seated));
            return;
        }
        for (String person : this.happinessMap.keySet()) {
            if (!seated.contains(person)) {
                seated.add(person);
                generatePossibleSeatingPlans(seated, possibleArrangements);
                seated.remove(person);
            }
        }
    }

    private int countHappiness(List<String> arrangement) {

        int total = 0;
        int size = arrangement.size();
        for (int i = 0; i < size; i++) {
            String person = arrangement.get(i);
            Map<String, Integer> currentPersonMap = this.happinessMap.get(person);
            if (currentPersonMap != null) {
                String leftNeighbour = (i == 0) ? arrangement.getLast() : arrangement.get(i - 1);
                String rightNeighbour = (i == size - 1) ? arrangement.getFirst() : arrangement.get(i + 1);
                total += currentPersonMap.getOrDefault(leftNeighbour, 0);
                total += currentPersonMap.getOrDefault(rightNeighbour, 0);
            }
        }
        return total;
    }

    private void parseInputLine(String line,
                                Map<String, Map<String, Integer>> map) {
        Matcher matcher = LINE_PATTERN.matcher(line);
        if (matcher.matches()) {
            String name1 = matcher.group(1);
            String name2 = matcher.group(4);
            int sign = switch (matcher.group(2)) {
                case "gain" -> 1;
                case "lose" -> -1;
                default -> throw new IllegalArgumentException("Unexpected sign value: " + matcher.group(2));
            };
            int value = sign * Integer.parseInt(matcher.group(3));

            map.putIfAbsent(name1, new HashMap<>());
            map.get(name1).put(name2, value);
        } else {
            throw new IllegalArgumentException("Cannot parse by given pattern: " + line);
        }
    }
}
