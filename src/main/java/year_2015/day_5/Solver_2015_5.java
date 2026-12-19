package year_2015.day_5;

import common.Solver;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Solver_2015_5 implements Solver {

    private final List<String> strings;

    private final static Set<Character> VOWELS = Set.of('a', 'e', 'i', 'o', 'u');
    private final static Set<String> EXCLUDED = Set.of("ab", "cd", "pq", "xy");


    Solver_2015_5(List<String> input) {
        this.strings = input;
    }

    @Override
    public String part1() {
        long result = this.strings.stream()
                .filter(this::isNice)
                .collect(Collectors.counting());

        return String.valueOf(result);
    }

    @Override
    public String part2() {

        long result = this.strings.stream()
                .filter(this::isNiceForPartTwo)
                .collect(Collectors.counting());

        return String.valueOf(result);

    }

    private boolean isNice(String s) {

        int vowelCnt = VOWELS.contains(s.charAt(0)) ? 1 : 0;
        int doublesCnt = 0;

        for (int i = 1; i < s.length(); i++) {

            if (EXCLUDED.contains(s.substring(i - 1, i + 1))) {
                return false;
            }
            if (VOWELS.contains(s.charAt(i))) {
                vowelCnt++;
            }
            if (s.charAt(i - 1) == s.charAt(i)) {
                doublesCnt++;
            }
        }

        return vowelCnt >= 3 && doublesCnt > 0;
    }

    private boolean isNiceForPartTwo(String s) {

        boolean firstConditionMet = false;
        boolean secondConditionMet = false;

        for (int i = 0; i < s.length() - 1; i++) {
            String pair = s.substring(i, i + 2);
            if (s.substring(i + 2).contains(pair)) {
                firstConditionMet = true;
            }
            if (i < s.length() - 2) {
                if (s.charAt(i) == s.charAt(i + 2) && s.charAt(i) != s.charAt(i + 1)) {
                    secondConditionMet = true;
                }
            }
        }

        return firstConditionMet && secondConditionMet;
    }
}
