package year_2015.day_16;

import shared.Solver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;

public class Solver_2015_16 implements Solver {

    private final Map<String, Integer> giftCheckResultMap = Map.of(
            "children", 3,
            "cats", 7,
            "samoyeds", 2,
            "pomeranians", 3,
            "akitas", 0,
            "vizslas", 0,
            "goldfish", 5,
            "trees", 3,
            "cars", 2,
            "perfumes", 1
    );

    private final Map<String, Map<String, Integer>> auntSueMap;

    Solver_2015_16(List<String> input) {
        this.auntSueMap = initializeMap(input);
    }

    @Override
    public String part1() {
        return identifySue(1);
    }

    @Override
    public String part2() {
        return identifySue(2);
    }

    private Map<String, Map<String, Integer>> initializeMap(List<String> data) {

        final Map<String, Map<String, Integer>> map = new HashMap<>(data.size());

        for (String line : data) {
            int breakIndex = line.indexOf(":");
            String sueId = line.substring(4, breakIndex);
            String[] things = line.substring(breakIndex + 2).split(", ");
            map.put(sueId, new HashMap<>());
            var currentMap = map.get(sueId);
            for (String thing : things) {
                String[] split = thing.split(": ");
                currentMap.put(split[0], Integer.parseInt(split[1]));
            }
        }

        return map;
    }

    private String identifySue(int partNo) {

        var predicateMap = getPredicateMap(partNo);

        for (String sueId : this.auntSueMap.keySet()) {
            Map<String, Integer> currentSueThings = this.auntSueMap.get(sueId);
            boolean match = true;
            for (var entry : giftCheckResultMap.entrySet()) {
                String thing = entry.getKey();
                int value = entry.getValue();
                var predicate = predicateMap.get(thing);
                if (currentSueThings.containsKey(thing) && !predicate.test(value,currentSueThings.get(thing))) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return sueId;
            }
        }
        throw new IllegalStateException("No match found");
    }

    private Map<String, BiPredicate<Integer, Integer>> getPredicateMap(int partNo) {

        final BiPredicate<Integer, Integer> areEquals = Object::equals;
        final BiPredicate<Integer, Integer> giftClueGreaterThanCurrentSue =
                (giftClue, currentSueClue) -> giftClue > currentSueClue;
        final BiPredicate<Integer, Integer> giftClueSmallerThanCurrentSue =
                (giftClue, currentSueClue) -> giftClue < currentSueClue;

        Map<String, BiPredicate<Integer, Integer>> map = Map.of(
                "children", areEquals,
                "cats", switch (partNo) {
                    case 1 -> areEquals;
                    case 2 -> giftClueSmallerThanCurrentSue;
                    default -> throw new IllegalStateException("Unexpected value: " + partNo);
                },
                "samoyeds", areEquals,
                "pomeranians", switch (partNo) {
                    case 1 -> areEquals;
                    case 2 -> giftClueGreaterThanCurrentSue;
                    default -> throw new IllegalStateException("Unexpected value: " + partNo);
                },
                "akitas", areEquals,
                "vizslas", areEquals,
                "goldfish",switch (partNo){
                    case 1 -> areEquals;
                    case 2 -> giftClueGreaterThanCurrentSue;
                    default -> throw new IllegalStateException("Unexpected value: " + partNo);
                },
                "trees", switch (partNo) {
                    case 1 -> areEquals;
                    case 2 -> giftClueSmallerThanCurrentSue;
                    default -> throw new IllegalStateException("Unexpected value: " + partNo);
                },
                "cars", areEquals,
                "perfumes",areEquals
                );

        return map;
    }

}
