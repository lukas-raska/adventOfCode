package year_2026.day_10;

import common.Solver;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Day10Solver implements Solver<String, String> {

    private final static char PATH = '.';
    private final static char CRYSTAL = '#';
    private final static char ROBOT = '@';
    private final static char SHELTER = 'S';

    private final static Map<Character, int[]> directionMapping = Map.of(
            'U', new int[]{-1, 0},
            'R', new int[]{0, 1},
            'D', new int[]{1, 0},
            'L', new int[]{0, -1}
    );

    private final char[][][] regions;

    public Day10Solver(List<String> input) {
        this.regions = parseRegions(input);
    }

    @Override
    public String part1() {
        long result = 1L;
        for (char[][] region : this.regions) {
            int regionResult = solveRegion(region);
            result *= regionResult;
        }
        return "" + result;
    }

    @Override
    public String part2() {
        return "";
    }

    private int solveRegion(char[][] region) {
        int total = 0;
        int[][] robotsLocations = findRobots(region);

        for (int[] robot : robotsLocations) {
            total += stepsToShelter(robot, region);
        }

        return total;
    }


    private int stepsToShelter(int[] robot,
                               char[][] region) {
        final int DEFAULT_STEP_VALUE = -1;
        int[][] minSteps = initialize2DArray(region.length, region[0].length, DEFAULT_STEP_VALUE);
        List<int[]> queue = new LinkedList<>(List.of(robot));
        minSteps[robot[0]][robot[1]] = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.removeFirst();
            int row = current[0];
            int col = current[1];

            for (char direction : "URDL".toCharArray()) {
                int[] nextPoint = getNextPoint(current, direction);
                int nextRow = nextPoint[0];
                int nextCol = nextPoint[1];

                if (region[nextRow][nextCol] == PATH && minSteps[nextRow][nextCol] == DEFAULT_STEP_VALUE) {
                    queue.add(nextPoint);
                    minSteps[nextRow][nextCol] = minSteps[row][col] + 1;
                }
                if (region[nextRow][nextCol] == SHELTER) {
                    return minSteps[row][col] + 1;
                }
            }
        }
        throw new IllegalStateException("Shelter not found");

    }

    private int[][] initialize2DArray(int rows,
                                      int cols,
                                      int value) {
        int[][] array = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                array[r][c] = value;
            }
        }
        return array;
    }

    private int[] getNextPoint(int[] currentPoint,
                               char direction) {
        int[] directionShift = directionMapping.get(direction);
        return new int[]{currentPoint[0] + directionShift[0], currentPoint[1] + directionShift[1]};
    }


    private static char[][] parseSingleRegion(List<String> data) {
        return data.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    private static char[][][] parseRegions(List<String> data) {
        List<char[][]> regions = new ArrayList<>();
        List<String> current = new ArrayList<>();
        for (int i = 0; i < data.size(); i++) {
            String line = data.get(i);
            if (line.isBlank()) {
                regions.add(parseSingleRegion(current));
                current.clear();
                continue;
            }
            current.add(data.get(i));
            if (i == data.size() - 1) {
                regions.add(parseSingleRegion(current));
            }
        }
        return regions.toArray(char[][][]::new);
    }

    private int[][] findRobots(char[][] region) {
        int rows = region.length;
        int cols = region[0].length;
        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (region[r][c] == ROBOT) {
                    positions.add(new int[]{r, c});
                }
            }
        }
        return positions.toArray(int[][]::new);
    }
}
