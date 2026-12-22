package year_2015.day_6;

import shared.Solver;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_6 implements Solver {

    record Command(int[] leftUpperCorner, int[] rightBottomCorner, String action) {

        private final static Pattern parsingPattern = Pattern.compile(
                "(turn off|toggle|turn on) (\\d+),(\\d+) through (\\d+),(\\d+)");
        private final static int EXPECTED_GROUP_COUNT = 5;

        static Command parse(String data) {

            Matcher matcher = parsingPattern.matcher(data);

            if (matcher.find() && matcher.groupCount() == EXPECTED_GROUP_COUNT) {

                String actionCommand = matcher.group(1);
                String leftUpperRow = matcher.group(2);
                String leftUpperCol = matcher.group(3);
                String rightBottomRow = matcher.group(4);
                String rightBottomCol = matcher.group(5);

                String action = switch (actionCommand) {
                    case "turn off", "turn on", "toggle" -> actionCommand;
                    default -> throw new IllegalArgumentException("Unexpected command action: " + actionCommand);
                };
                int[] leftUpperCorner = {Integer.parseInt(leftUpperRow), Integer.parseInt(leftUpperCol)};
                int[] rightBottomCorner = {Integer.parseInt(rightBottomRow), Integer.parseInt(rightBottomCol)};

                return new Command(leftUpperCorner, rightBottomCorner, action);
            }

            throw new IllegalArgumentException("Unexpected data: " + data);
        }
    }

    private final Integer[][] lights;
    private final Command[] commands;
    private final int ROWS = 1000;
    private final int COLS = 1000;
    private final static int LIGHT_ON = 1;

    Solver_2015_6(List<String> input) {
        this.lights = new Integer[ROWS][COLS];
        initializeLights();
        this.commands = input.stream()
                .map(Command::parse)
                .toArray(Command[]::new);
    }


    @Override
    public String part1() {

        Arrays.stream(this.commands)
                .forEach(cmd -> processCommand(cmd, 1));

        long totalLightsOn = Arrays.stream(this.lights)
                .flatMap(Arrays::stream)
                .filter(light -> light == LIGHT_ON)
                .count();

        return String.valueOf(totalLightsOn);
    }

    @Override
    public String part2() {

        initializeLights();
        Arrays.stream(this.commands)
                .forEach(cmd -> processCommand(cmd, 2));

        int totalBrightness = Arrays.stream(this.lights)
                .flatMap(Arrays::stream)
                .reduce(0,Integer::sum);

        return String.valueOf(totalBrightness);
    }

    private void processCommand(Command command,
                                int partNo) {

        int[] from = command.leftUpperCorner();
        int[] to = command.rightBottomCorner();

        BiConsumer<Integer, Integer> part1Action = switch (command.action()) {
            case "turn on" -> this::turnOn;
            case "turn off" -> this::turnOff;
            case "toggle" -> this::toggle;
            default -> throw new IllegalArgumentException("Invalid command action: " + command.action());
        };

        BiConsumer<Integer, Integer> part2Action = switch (command.action()) {
            case "turn on" -> this::increaseBrightnessBy1;
            case "turn off" -> this::decreaseBrightness;
            case "toggle" -> this::increaseBrightnessBy2;
            default -> throw new IllegalArgumentException("Invalid command action: " + command.action());
        };

        var action = switch (partNo) {
            case 1 -> part1Action;
            case 2 -> part2Action;
            default -> throw new IllegalArgumentException("Unexpected partNo value: " + partNo);
        };

        for (int r = from[0]; r <= to[0]; r++) {
            for (int c = from[1]; c <= to[1]; c++) {
                action.accept(r, c);
            }
        }
    }

    private void initializeLights() {

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                this.lights[r][c] = 0;
            }
        }
    }

    private void turnOn(int row,
                        int col) {
        this.lights[row][col] = 1;
    }

    private void turnOff(int row,
                         int col) {
        this.lights[row][col] = 0;
    }

    private void toggle(int row,
                        int col) {

        int lightStatus = this.lights[row][col];

        switch (lightStatus) {
            case 0 -> this.lights[row][col] = 1;
            case 1 -> this.lights[row][col] = 0;
            default -> throw new IllegalStateException(
                    "Unexpected light status [%d] on [%d,%d]".formatted(lightStatus, row, col));
        }
    }


    private void increaseBrightnessBy1(int row,
                                       int col) {
        this.lights[row][col]++;
    }

    private void increaseBrightnessBy2(int row,
                                       int col) {
        this.lights[row][col] += 2;
    }

    private void decreaseBrightness(int row,
                                    int col) {
        this.lights[row][col]--;
        if (this.lights[row][col] < 0) {
            this.lights[row][col] = 0;
        }
    }
}
