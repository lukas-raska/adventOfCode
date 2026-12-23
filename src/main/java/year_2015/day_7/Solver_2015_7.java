package year_2015.day_7;

import shared.Solver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Solver_2015_7 implements Solver {

    record Command(String input1, String input2, String output, String operator, String shift) {

        private static List<Pattern> VALID_PATTERNS = List.of(
                Pattern.compile("(\\d++|[a-z]+) -> ([a-z]+)"),
                Pattern.compile("([a-z]+|\\d+) (AND|OR) ([a-z]+|\\d+) -> ([a-z]+)"),
                Pattern.compile("([a-z]+|\\d+) (LSHIFT|RSHIFT) (\\d+) -> ([a-z]+)"),
                Pattern.compile("(NOT) ([a-z]+|\\d+) -> ([a-z]+)")
        );

        static Command parse(String data) {
            for (Pattern pattern : VALID_PATTERNS) {
                Matcher matcher = pattern.matcher(data);
                if (matcher.matches()) {
                    int size = matcher.groupCount();
                    return switch (size) {
                        case 2 -> parseAssignCommand(matcher);
                        case 3 -> parseNotCommand(matcher);
                        case 4 -> switch (matcher.group(2)) {
                            case "AND", "OR" -> parseAndOrCommand(matcher);
                            case "LSHIFT", "RSHIFT" -> parseShiftCommand(matcher);
                            default -> throw new IllegalArgumentException("Unexpected data: " + data);
                        };
                        default -> throw new IllegalArgumentException("Unexpected data: " + data);
                    };
                }
            }
            throw new IllegalStateException("No valid pattern found for data: " + data);
        }

        private static Command parseAssignCommand(Matcher matcher) {
            return new Command(
                    matcher.group(1),
                    null,
                    matcher.group(2),
                    "ASSIGN",
                    null);
        }

        private static Command parseNotCommand(Matcher matcher) {
            return new Command(
                    matcher.group(2),
                    null,
                    matcher.group(3),
                    matcher.group(1),
                    null);
        }

        private static Command parseAndOrCommand(Matcher matcher) {
            return new Command(
                    matcher.group(1),
                    matcher.group(3),
                    matcher.group(4),
                    matcher.group(2),
                    null
            );
        }

        private static Command parseShiftCommand(Matcher matcher) {
            return new Command(
                    matcher.group(1),
                    null,
                    matcher.group(4),
                    matcher.group(2),
                    matcher.group(3)
            );
        }
    }

    private final Map<String, Integer> wiresMap;
    private final List<Command> commands;

    Solver_2015_7(List<String> input) {
        this.wiresMap = new HashMap<>();
        this.commands = input.stream()
                .map(Command::parse)
                .collect(Collectors.toList());
    }

    @Override
    public String part1() {

        String search = "a";
        while (this.wiresMap.get(search) == null) {
            this.commands.stream().forEach(this::processCommand);
        }
        int result = this.wiresMap.get(search);

        return String.valueOf(result);
    }

    @Override
    public String part2() {

        int aSignal = this.wiresMap.get("a");
        this.wiresMap.clear();
        Command assigningBCommand = this.commands.stream()
                .filter(command -> command.output().equals("b") && command.operator().equals("ASSIGN"))
                .findFirst().orElseThrow();

        this.commands.remove(assigningBCommand);
        this.commands.add(new Command(String.valueOf(aSignal), null, "b", "ASSIGN", null));

        String search = "a";
        while (this.wiresMap.get(search) == null) {
            this.commands.stream().forEach(this::processCommand);
        }
        int result = this.wiresMap.get(search);

        return String.valueOf(result);

    }



    private void processAndCommand(String input1,
                                   String input2,
                                   String output) {

        Optional<Integer> inputSignal1 = getInputSignal(input1);
        Optional<Integer> inputSignal2 = getInputSignal(input2);

        if (inputSignal1.isPresent() && inputSignal2.isPresent()) {
            Integer outputSignal = BitwiseUtils.and(inputSignal1.get(), inputSignal2.get());
            this.wiresMap.put(output, outputSignal);
        }
    }

    private void processOrCommand(String input1,
                                  String input2,
                                  String output) {

        Optional<Integer> inputSignal1 = getInputSignal(input1);
        Optional<Integer> inputSignal2 = getInputSignal(input2);

        if (inputSignal1.isPresent() && inputSignal2.isPresent()) {
            Integer outputSignal = BitwiseUtils.or(inputSignal1.get(), inputSignal2.get());
            this.wiresMap.put(output, outputSignal);
        }
    }

    private void processNotCommand(String input,
                                   String output) {

        Optional<Integer> inputSignal = getInputSignal(input);

        if (inputSignal.isPresent()) {
            Integer outputSignal = BitwiseUtils.not(inputSignal.get());
            this.wiresMap.put(output, outputSignal);
        }
    }

    private void processShiftCommand(String input,
                                     String output,
                                     int shiftLevel,
                                     String shiftDirection) {

        Optional<Integer> inputSignal = getInputSignal(input);

        if (inputSignal.isPresent()) {
            Integer outputSignal = switch (shiftDirection.toLowerCase()) {
                case "left" -> BitwiseUtils.leftShift(inputSignal.get(), shiftLevel);
                case "right" -> BitwiseUtils.rightShift(inputSignal.get(), shiftLevel);
                default -> throw new IllegalArgumentException("Unexpected shiftDirection: " + shiftDirection);
            };
            this.wiresMap.put(output, outputSignal);
        }
    }

    private void processLeftShiftCommand(String input,
                                         String output,
                                         int shiftLevel) {
        processShiftCommand(input, output, shiftLevel, "left");
    }

    private void processRightShiftCommand(String input,
                                          String output,
                                          int shiftLevel) {
        processShiftCommand(input, output, shiftLevel, "right");
    }

    private void processAssignCommand(String input,
                                      String output) {
        getInputSignal(input)
                .ifPresent(outputSignal -> this.wiresMap.put(output, outputSignal));

    }

    private Optional<Integer> getInputSignal(String input) {
        return Optional.ofNullable(input.matches("\\d+") ? Integer.valueOf(input) : this.wiresMap.get(input));
    }

    private void processCommand(Command cmd) {

        switch (cmd.operator()) {
            case "AND" -> processAndCommand(cmd.input1(), cmd.input2(), cmd.output());
            case "OR" -> processOrCommand(cmd.input1(), cmd.input2(), cmd.output());
            case "NOT" -> processNotCommand(cmd.input1(), cmd.output());
            case "LSHIFT" -> processLeftShiftCommand(cmd.input1(), cmd.output(), Integer.parseInt(cmd.shift()));
            case "RSHIFT" -> processRightShiftCommand(cmd.input1(), cmd.output(), Integer.parseInt(cmd.shift()));
            default -> processAssignCommand(cmd.input1(), cmd.output());
        }
    }
}
