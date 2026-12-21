package year_2026.day_3;

import shared.Solver;

import java.util.List;

public class Day3Solver implements Solver {

    private final static char TREE = '#';
    private final char[][] grid;

    public Day3Solver(List<String> data) {
        this.grid = parseGrid(data);
    }

    @Override
    public String part1() {

        int rows = this.grid.length;
        int cols = this.grid[0].length;
        int squaresCnt = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int size = 1;
                while (r + size < rows && c + size < cols) {
                    if (checkSquare(r, c, size)) {
                        squaresCnt++;
                    }
                    size++;
                }
            }
        }

        return String.valueOf(squaresCnt);
    }

    @Override
    public String part2() {

        int rows = this.grid.length;
        int cols = this.grid[0].length;
        int squaresCnt = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int size = 1;
                while (r + size < rows && c + size < cols) {
                    int rotationLevel = 0;
                    while (rotationLevel < size) {
                        rotationLevel++;
                        if (checkRotatedSquare(r, c, size, rotationLevel)) {
                            squaresCnt++;
                        }
                    }
                    size++;
                }
            }
        }

        return String.valueOf(squaresCnt);
    }

    private char[][] parseGrid(List<String> data) {

        int rows = data.size();
        int cols = data.getFirst().length();
        char[][] converted = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            converted[r] = data.get(r).toCharArray();
        }
        return converted;
    }

    private boolean checkSquare(int startRow,
                                int startCol,
                                int size) {
        return this.grid[startRow][startCol] == TREE &&
                this.grid[startRow][startCol + size] == TREE &&
                this.grid[startRow + size][startCol] == TREE &&
                this.grid[startRow + size][startCol + size] == TREE;
    }

    private boolean checkRotatedSquare(int startRow,
                                       int startCol,
                                       int size,
                                       int rotationLevel) {
        try {
            char leftUpperCorner = this.grid[startRow][startCol + rotationLevel];
            char rightUpperCorner = this.grid[startRow + rotationLevel][startCol + size];
            char leftBottomCorner = this.grid[startRow + size - rotationLevel][startCol];
            char rightBottomCorner = this.grid[startRow + size][startCol + size - rotationLevel];

            return leftUpperCorner == TREE &&
                    rightUpperCorner == TREE &&
                    leftBottomCorner == TREE &&
                    rightBottomCorner == TREE;

        } catch (ArrayIndexOutOfBoundsException e) {
            //System.err.println(e.getMessage());
            return false;
        }
    }
}
