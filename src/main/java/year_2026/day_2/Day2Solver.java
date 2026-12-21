package year_2026.day_2;

import shared.Solver;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day2Solver implements Solver {

    private final static String PATTERN = "roygbv";

    private final String program;

    public Day2Solver(List<String> input) {
        this.program = input.getFirst();
    }

    @Override
    public String part1() {
        long totalDistance = 0;
        int currentPosition = 0;
        for (char next : program.toCharArray()) {
            int nextPos = PATTERN.indexOf(next);
            if (nextPos == currentPosition) {
                totalDistance += PATTERN.length();
            } else if (nextPos > currentPosition) {
                totalDistance += (nextPos - currentPosition);
            } else {
                totalDistance += (PATTERN.length() - currentPosition + nextPos);
            }
            currentPosition = nextPos;
        }
        return String.valueOf(totalDistance);
    }

    @Override
    public String part2() {
        long totalDistance = 0;
        int roundDistance = PATTERN.length();

        Map<Character, Long> programCharCnt = program.chars()
                .mapToObj(n -> (char) n)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()));

        final String MODIFIED_PATTERN = "rvbgyo"; //seřazeno dle vzdáleností znaků od sebe v původním patternu

        int currentPos = 0;
        char current = 'r';
        for (char next : MODIFIED_PATTERN.toCharArray()) {

            if (programCharCnt.containsKey(next)) {
                long cnt = programCharCnt.get(next);
                if (next == current) {
                    totalDistance += roundDistance * cnt;
                } else {
                    int nextPos = PATTERN.indexOf(next);
                    int currentToNextDistance = nextPos - currentPos + ((nextPos > currentPos) ? 0 : roundDistance);
                    totalDistance += currentToNextDistance + (cnt - 1) * roundDistance;
                    current = next;
                    currentPos = PATTERN.indexOf(next);
                }
            }
        }

        return String.valueOf(totalDistance);
    }
}
