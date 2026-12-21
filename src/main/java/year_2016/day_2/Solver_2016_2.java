package year_2016.day_2;

import shared.Solver;

import java.util.List;

public class Solver_2016_2 implements Solver {

    private static final char NO_KEY = (char) -1;
    private static final char[][] KEYPAD_1 = {{'1', '2', '3'}, {'4', '5', '6'}, {'7', '8', '9'}};
    private final static char[][] KEYPAD_2 = {
            {NO_KEY, NO_KEY, '1', NO_KEY, NO_KEY},
            {NO_KEY, '2', '3', '4', NO_KEY},
            {'5', '6', '7', '8', '9'},
            {NO_KEY, 'A', 'B', 'C', NO_KEY},
            {NO_KEY, NO_KEY, 'D', NO_KEY, NO_KEY}};


    private final List<String> commands;

    public Solver_2016_2(List<String> input) {
        this.commands = input;
    }

    private boolean isInKeyboard(int[] position,
                                 char[][] keypad) {

        return position[0] >= 0 && position[0] < keypad.length &&
                position[1] >= 0 && position[1] < keypad[position[0]].length &&
                keypad[position[0]][position[1]] != NO_KEY;
    }

    private int[] findKeyPosition(char keyValue,
                                  char[][] keypad) {
        for (int r = 0; r < keypad.length; r++) {
            for (int c = 0; c < keypad[r].length; c++) {
                if (keypad[r][c] == keyValue) {
                    return new int[]{r, c};
                }
            }
        }
        throw new IllegalStateException("%c not found in the keypad %s".formatted(keyValue, keypad));
    }

    private String findPassword(char[][] keypad) {

        StringBuilder result = new StringBuilder();
        int[] keypadPosition = findKeyPosition('5', keypad);

        for (String cmd : this.commands) {
            for (char move : cmd.toCharArray()) {
                int[] vector = switch (move) {
                    case 'U' -> new int[]{-1, 0};
                    case 'L' -> new int[]{0, -1};
                    case 'D' -> new int[]{1, 0};
                    case 'R' -> new int[]{0, 1};
                    default -> throw new IllegalArgumentException("Unknown vector for command: " + move);
                };
                int[] newKeypadPosition = {keypadPosition[0] + vector[0], keypadPosition[1] + vector[1]};
                if (isInKeyboard(newKeypadPosition, keypad)) {
                    keypadPosition = newKeypadPosition;
                }
            }
            result.append(keypad[keypadPosition[0]][keypadPosition[1]]);
        }
        return result.toString();
    }

    @Override
    public String part1() {
        return findPassword(KEYPAD_1);
    }

    @Override
    public String part2() {
        return findPassword(KEYPAD_2);
    }
}
