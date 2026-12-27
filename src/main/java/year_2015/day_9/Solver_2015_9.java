package year_2015.day_9;

import shared.Solver;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Solver_2015_9 implements Solver {

    private final static String CITY_REGEX = "[A-Z]{1}[a-zA-Z]+";
    private final static String NUMBER_REGEX = "\\d+";
    private final static Pattern INPUT_PATTERN = Pattern.compile("(%1$s) to (%1$s) = (%2$s)".formatted(
            CITY_REGEX,
            NUMBER_REGEX));
    private final Map<String, Map<String, Integer>> distancesMap;

    Solver_2015_9(List<String> input) {
        this.distancesMap = parseInput(input);
    }

    @Override
    public String part1() {

        int minRoute = Integer.MAX_VALUE;
        List<Integer> results = new ArrayList<>();

        for (String startingCity : this.distancesMap.keySet()) {

            searchRoute(startingCity, 0, new ArrayList<>(List.of(startingCity)), results);
            minRoute = results.stream().min(Comparator.naturalOrder()).orElseThrow();
        }

        return String.valueOf(minRoute);
    }


    @Override
    public String part2() {
        int maxRoute = Integer.MIN_VALUE;
        List<Integer> results = new ArrayList<>();

        for (String startingCity : this.distancesMap.keySet()) {

            searchRoute(startingCity, 0, new ArrayList<>(List.of(startingCity)), results);
            maxRoute = results.stream().max(Comparator.naturalOrder()).orElseThrow();
        }

        return String.valueOf(maxRoute);
    }

    private void searchRoute(String start,
                             int traveled,
                             List<String> visitedCities,
                             List<Integer> results) {


        if (visitedCities.size() == this.distancesMap.size()) { // all cities visitedCities
            results.add(traveled);
            return;
        }

        Map<String, Integer> newTargetsMap = this.distancesMap.get(start).entrySet().stream()
                .filter(entry -> !visitedCities.contains(entry.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        for (String target : newTargetsMap.keySet()) {

            int distance = newTargetsMap.get(target);
            visitedCities.add(target);
            traveled += distance;
            searchRoute(target, traveled, visitedCities, results);
            visitedCities.remove(target);
            traveled -= distance;
        }
    }

    private Map<String, Map<String, Integer>> parseInput(List<String> data) {

        Map<String, Map<String, Integer>> map = new HashMap<>();

        for (String line : data) {
            Matcher matcher = INPUT_PATTERN.matcher(line);
            if (matcher.matches()) {
                String city1 = matcher.group(1);
                String city2 = matcher.group(2);
                int distance = Integer.parseInt(matcher.group(3));

                map.putIfAbsent(city1, new HashMap<>());
                map.putIfAbsent(city2, new HashMap<>());

                map.get(city1).put(city2, distance);
                map.get(city2).put(city1, distance);
            }
        }

        return map;
    }
}
