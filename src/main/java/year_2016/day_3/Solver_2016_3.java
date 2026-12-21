package year_2016.day_3;

import shared.Solver;

import java.util.*;

public class Solver_2016_3 implements Solver {

    private final int[][] sides;

    Solver_2016_3(List<String> input) {
        this.sides = input.stream()
                .map(Solver_2016_3::parse)
                .toArray(int[][]::new);
    }


    private static int[] parse(String data) {

        return Arrays.stream(data.split(" "))
                .filter(s -> !s.isBlank())
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    private boolean shouldBeTriangleSides(int[] sides) {

        int max = Integer.MIN_VALUE;
        int sum = 0;

        for (int side : sides) {
            if (side > max) {
                max = side;
            }
            sum += side;
        }

        return sum - max > max;
    }

    @Override
    public String part1() {

        long cnt = Arrays.stream(this.sides)
                .filter(this::shouldBeTriangleSides)
                .count();
        return String.valueOf(cnt);
    }

    @Override
    public String part2() {

        if (this.sides.length % 3 != 0) {
            throw new IllegalArgumentException("Cannot process in batch of three rows. Data length not divisible by 3");
        }

        int cnt = 0;

        for (int i = 0; i < this.sides.length; i += 3) {

            for (int j = 0; j < 3; j++) {
                int[] currentColumn = new int[]{this.sides[i][j], this.sides[i + 1][j], this.sides[i + 2][j]};
                if (shouldBeTriangleSides(currentColumn)) {
                    cnt++;
                }
            }
        }

        return String.valueOf(cnt);
    }
}
