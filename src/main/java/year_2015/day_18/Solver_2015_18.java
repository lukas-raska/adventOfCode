package year_2015.day_18;

import shared.Solver;

import java.util.List;

public class Solver_2015_18 implements Solver {

    private final static char ON = '#';
    private final static char OFF = '.';

    private final char[][] initialState;
    private final char[][] lights;

    Solver_2015_18(List<String> input) {
        this.initialState = input.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
        this.lights = input.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);;
    }

    private boolean isCorner(int r,
                             int c) {

        boolean rowEdge = r == 0 || r == this.lights.length - 1;
        boolean colEdge = c == 0 || c == this.lights[r].length - 1;

        return rowEdge && colEdge;
    }

    private void toggle(int r,
                        int c,
                        int partNo) {

        if (this.lights[r][c] == ON) {
            switch (partNo) {
                case 1 -> this.lights[r][c] = OFF;
                case 2 -> {
                    if (!isCorner(r, c)) {
                        this.lights[r][c] = OFF;
                    }
                }
                default -> throw new IllegalArgumentException("Unexpected partNo: " + partNo);
            }

        } else if (this.lights[r][c] == OFF) {
            this.lights[r][c] = ON;
        } else {
            throw new IllegalStateException("Unexpected state [%c] on row=%d, col=%d".formatted(
                    this.lights[r][c],
                    r,
                    c));
        }
    }

    private void resetLights() {
        for (int r = 0; r < this.lights.length; r++) {
            System.arraycopy(this.initialState[r], 0, this.lights[r], 0, this.lights[r].length);
        }
    }

    private int countNeighboursSwitchedOn(int r,
                                          int c) {
        final int fromRow = Math.max(0, r - 1);
        final int toRow = Math.min(r + 1, this.lights.length - 1);
        final int fromCol = Math.max(0, c - 1);
        final int toCol = Math.min(c + 1, this.lights[0].length - 1);

        int count = 0;

        for (int row = fromRow; row <= toRow; row++) {
            for (int col = fromCol; col <= toCol; col++) {

                if (row == r && col == c) {
                    continue;
                }
                if (this.lights[row][col] == ON) {
                    count++;
                }
            }
        }
        return count;
    }

    private void processStep(int partNo) {

        final int rows = this.lights.length;
        final int cols = this.lights[0].length;
        boolean[][] shouldBeSwitched = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int neighboursOn = countNeighboursSwitchedOn(r, c);
                if (this.lights[r][c] == ON) {
                    shouldBeSwitched[r][c] = neighboursOn != 2 && neighboursOn != 3;
                }
                if (this.lights[r][c] == OFF) {
                    shouldBeSwitched[r][c] = neighboursOn == 3;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (shouldBeSwitched[r][c]) {
                    toggle(r, c,partNo);
                }
            }
        }
    }

    private int countLightsOn() {

        int count = 0;

        for (char[] light : this.lights) {
            for (char value : light) {
                if (value == ON) {
                    count++;
                }
            }
        }

        return count;
    }

    @Override
    public String part1() {

        final int stepsNeeded = 100;

        for (int i = 0; i < stepsNeeded; i++) {
            processStep(1);
        }

        int lightsOn = countLightsOn();

        return String.valueOf(lightsOn);
    }

    @Override
    public String part2() {

        resetLights();
        this.lights[0][0]=ON;
        this.lights[0][this.lights[0].length-1] = ON;
        this.lights[this.lights.length-1][0]= ON;
        this.lights[this.lights.length-1][this.lights[0].length-1]=ON;

        final int stepsNeeded = 100;

        for (int i = 0; i < stepsNeeded; i++) {
            processStep(2);
        }

        int lightsOn = countLightsOn();

        return String.valueOf(lightsOn);
    }
}
