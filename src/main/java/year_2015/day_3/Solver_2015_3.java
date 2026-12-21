package year_2015.day_3;

import shared.Solver;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Solver_2015_3 implements Solver {

    private final static char NORTH = '^';
    private final static char SOUTH = 'v';
    private final static char EAST = '>';
    private final static char WEST = '<';

    private static Map<Character, int[]> moveMapping = Map.of(
            NORTH, new int[]{0, 1},
            SOUTH, new int[]{0, -1},
            EAST, new int[]{1, 0},
            WEST, new int[]{-1, 0}
    );
    private final char[] instructions;


    Solver_2015_3(String input) {
        this.instructions = input.toCharArray();
    }

    @Override
    public String part1() {
        return String.valueOf(countVisitedHouses(1));
    }

    @Override
    public String part2() {
        return String.valueOf(countVisitedHouses(2));
    }


    private int countVisitedHouses(int numberOfSantas) {

        int[] start = new int[]{0, 0};
        int[][] santasPosition = new int[numberOfSantas][2];
        Arrays.fill(santasPosition, start);

        Set<int[]> visitedLocations = new HashSet<>();
        visitedLocations.add(start);
        int visitedHouses = 1;
        int santaIdx = 0;

        for (char move : this.instructions) {

            int[] santaPosition = santasPosition[santaIdx];
            int[] offset = moveMapping.get(move);
            int[] newPosition = new int[]{santaPosition[0] + offset[0], santaPosition[1] + offset[1]};

            if (!wasVisited(newPosition, visitedLocations)) {
                visitedHouses++;
                visitedLocations.add(newPosition);
            }
            santasPosition[santaIdx] = newPosition;
            santaIdx = (santaIdx + 1) % numberOfSantas;
        }

        return visitedHouses;
    }

    private boolean wasVisited(int[] checkedLocation,
                               Set<int[]> visitedLocations) {
        for (int[] location : visitedLocations) {
            if (Arrays.equals(location, checkedLocation)) {
                return true;
            }
        }
        return false;
    }


}



