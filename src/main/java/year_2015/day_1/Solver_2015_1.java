package year_2015.day_1;

import shared.Solver;

public class Solver_2015_1 implements Solver {

    private final static char DOWN = ')';
    private final static char UP = '(';
    private final String instructions;

    Solver_2015_1(String instructions) {
        this.instructions = instructions;
    }

    @Override
    public String part1() {
        int result = countFinalFloorPosition();
        return String.valueOf(result);
    }

    @Override
    public String part2() {
        int result = countStepsToFirstBasementVisit();
        return result == -1? "Basement unreachable": String.valueOf(result);
    }

    private int countFinalFloorPosition() {

        int floor = 0;
        for (char c : this.instructions.toCharArray()) {
            switch (c) {
                case UP -> floor++;
                case DOWN -> floor--;
                default -> throw new IllegalArgumentException("Unexpected instruction: " + c);
            }
        }

        return floor;
    }

    private int countStepsToFirstBasementVisit() {

        int floor = 0;
        for (int i = 0; i < this.instructions.length(); i++) {

            char instruction = this.instructions.charAt(i);
            switch (instruction) {
                case UP -> floor++;
                case DOWN -> floor--;
                default -> throw new IllegalArgumentException("Unexpected instruction: " + instruction);
            }
            if (floor < 0) {
                return i + 1;
            }
        }

        return -1;
    }
}
