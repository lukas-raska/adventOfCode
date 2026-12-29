package year_2015.day_15;

import shared.Solver;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_15 implements Solver {

    private final static String NUMBER_REGEX = "-?\\d+";
    private final static Pattern PARSING_PATTERN = Pattern.compile(
            "([A-Z]{1}[a-z]+): capacity (%1$s), durability (%1$s), flavor (%1$s), texture (%1$s), calories (%1$s)".formatted(
                    NUMBER_REGEX));
    private final Map<String, Map<String, Integer>> ingredientsMap;

    Solver_2015_15(List<String> input) {
        this.ingredientsMap = parseInput(input);
    }

    @Override
    public String part1() {

        int bestScore = getTopCookieScore(false);
        return String.valueOf(bestScore);
    }

    @Override
    public String part2() {

        int bestScore = getTopCookieScore(true);
        return String.valueOf(bestScore);
    }

    private int getTopCookieScore(boolean part2) {

        final int TEASPOONS_LIMIT = 100;
        int maxScore = 0;
        for (int i = 1; i < 98; i++) { // sugar
            for (int j = 1; j < 98; j++) { //sprinkles
                for (int k = 1; k < 98; k++) { //candy
                    for (int l = 1; l < 98; l++) { //chocolate

                        if (i + j + k + l == TEASPOONS_LIMIT) {

                            int[] ratio = {i, j, k, l};

                            int totalCapacity = getTotalPropertyValue("capacity", ratio);
                            int totalDurability = getTotalPropertyValue("durability", ratio);
                            int totalFlavor = getTotalPropertyValue("flavor", ratio);
                            int totalTexture = getTotalPropertyValue("texture", ratio);

                            if (part2){
                                int totalCalories = getTotalPropertyValue("calories", ratio);
                                if (totalCalories != 500) {
                                    break;
                                }
                            }

                            maxScore = Math.max(maxScore, totalCapacity * totalDurability * totalFlavor * totalTexture);
                        }
                    }
                }
            }
        }
        return maxScore;

    }

    private int[] getAllIngredientsProperties(String propertyName) {
        return this.ingredientsMap.values().stream()
                .mapToInt(d -> d.get(propertyName))
                .toArray();
    }

    private int getTotalPropertyValue(String propertyName,
                                      int[] ingredientRatio) {
        int[] properties = getAllIngredientsProperties(propertyName);
        int total = 0;
        for (int i = 0; i < ingredientRatio.length; i++) {
            total += properties[i] * ingredientRatio[i];
        }

        return Math.max(total, 0);
    }

    private static Map<String, Map<String, Integer>> parseInput(List<String> data) {

        Map<String, Map<String, Integer>> map = new LinkedHashMap<>();

        for (String line : data) {
            Matcher matcher = PARSING_PATTERN.matcher(line);
            if (matcher.matches()) {
                map.put(
                        matcher.group(1),
                        new LinkedHashMap<>(Map.of(
                                "capacity", Integer.parseInt(matcher.group(2)),
                                "durability", Integer.parseInt(matcher.group(3)),
                                "flavor", Integer.parseInt(matcher.group(4)),
                                "texture", Integer.parseInt(matcher.group(5)),
                                "calories", Integer.parseInt(matcher.group(6))
                        )
                        ));
            } else {
                throw new IllegalArgumentException("Cannot parse by given pattern: " + line);
            }

        }
        return map;
    }
}
