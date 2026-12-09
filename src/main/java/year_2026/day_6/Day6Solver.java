package year_2026.day_6;

import common.Solver;

import java.util.*;

public class Day6Solver implements Solver<Integer, String> {


    private final Map<Integer, List<Integer>> lightsMap;

    public Day6Solver(List<String> data) {
        this.lightsMap = new HashMap<>();
        for (String line : data) {
            updateLightConnectionsMap(line);
        }
            }

    @Override
    public Integer part1() {
        int [][]grid = createGrid(getCorners()[0],true);
        int n = grid.length / 2;
        return grid[n][n];
    }

    @Override
    public String part2() {

        int[][][] grids = createAllPossibleGrids();
        int[] sampleLight1 = {47, 30};
        int[] sampleLight2 = {29, 59};
        int[] sampleLight3 = {56, 35};
        int[] sampleVector12 = getVector(sampleLight1, sampleLight2);
        int[] sampleVector13 = getVector(sampleLight1, sampleLight3);
        int[] sampleVector23 = getVector(sampleLight2, sampleLight3);

        for (int[][] grid : grids) {
            int[] light1 = getCoordinates(grid, 1);
            int[] light2 = getCoordinates(grid, 2);
            int[] light3 = getCoordinates(grid, 3);
            assert light1 != null;
            assert light2 != null;
            assert light3 != null;
            int[] vector12 = getVector(light1, light2);
            int[] vector13 = getVector(light1, light3);
            int[] vector23 = getVector(light2, light3);

            if (
                    Arrays.equals(vector12, sampleVector12) &&
                            Arrays.equals(vector13, sampleVector13) &&
                            Arrays.equals(vector23, sampleVector23)
            ) {
                int[] offsetVector = getVector(light1, sampleLight1);
                int[] light2026 = getCoordinates(grid, 2026);
                assert light2026 != null;
                int[] moved2026 = {(light2026[0] + offsetVector[0]), (light2026[1] + offsetVector[1])};

                return Arrays.toString(moved2026);
            }
        }

        return null;
    }

    private int[] getVector(int[] from,
                            int[] to) {
        return new int[]{to[0] - from[0], to[1] - from[1]};
    }

    private int[] getCoordinates(int[][] grid,
                                 int number) {
        int n = grid.length;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == number) {
                    return new int[]{r, c};
                }
            }
        }
        return null;
    }


    private void updateLightConnectionsMap(String dataLine) {
        String[] split = dataLine.split("-");
        int key = Integer.parseInt(split[0]);
        Integer[] values = Arrays.stream(split[1].split(","))
                .map(Integer::parseInt)
                .toArray(Integer[]::new);

        // přidej mapování key values do mapy
        this.lightsMap
                .computeIfAbsent(key, k -> new ArrayList<>())
                .addAll(Arrays.asList(values));
        //pro každou value přidat mapování na klíč
        for (int v : values) {
            this.lightsMap
                    .computeIfAbsent(v, k -> new ArrayList<>())
                    .add(key);
        }
    }


    private int[][] createGrid(int startCorner,
                               boolean rotated) {

        int lightsCnt = this.lightsMap.size();
        int side = (int) Math.sqrt(lightsCnt);
        int[][] grid = new int[side][side];
        Set<Integer> used = new HashSet<>();
        int cornerNeighbour = this.lightsMap.get(startCorner).get(rotated ? 0 : 1);

        for (int r = 0; r < side; r++) {
            for (int c = 0; c < side; c++) {
                if (r == 0) {
                    if (c == 0) {
                        grid[r][c] = startCorner;
                        used.add(startCorner);
                    } else if (c == 1) {
                        grid[r][c] = cornerNeighbour;
                        used.add(cornerNeighbour);
                    } else {
                        for (int n : this.lightsMap.get(grid[r][c - 1])) {
                            if (this.lightsMap.get(n).size() < 4 && !used.contains(n)) {
                                grid[r][c] = n;
                                used.add(n);
                                break;
                            }
                        }
                    }
                } else {
                    for (int n : this.lightsMap.get(grid[r - 1][c])) {
                        if (!used.contains(n)) {
                            grid[r][c] = n;
                            used.add(n);
                            break;
                        }
                    }
                }
            }
        }
        return grid;
    }

    private int[][][] createAllPossibleGrids() {
        int[] corners = getCorners();
        int[][][] grids = new int[2 * corners.length][][];
        int idx = 0;
        for (boolean b : new boolean[]{true, false}) {
            for (int corner : corners) {
                grids[idx++] = createGrid(corner, b);
            }
        }
        return grids;
    }

    public int[] getCorners() {
        return this.lightsMap.entrySet().stream()
                .filter(e -> e.getValue().size() == 2)
                .mapToInt(Map.Entry::getKey)
                .toArray();
    }
}
