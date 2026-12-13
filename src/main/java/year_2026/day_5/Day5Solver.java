package year_2026.day_5;

import common.Solver;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@FunctionalInterface
interface ButtonHandler {
    String execute(String currentDisplay,
                   int... args);
}

enum ButtonType {
    ADD("\\[(\\d+)\\]",
            1,
            (currentDisplay, args) -> currentDisplay.concat(String.valueOf(args[0]))
    ),

    MULTIPLY("\\[\\*(\\d+)\\]",
            1,
            (currentDisplay, args) -> String.valueOf(Integer.parseInt(currentDisplay) * args[0])
    ),

    DIVIDE("\\[/(\\d+)\\]",
            1,
            (currentDisplay, args) -> String.valueOf(Integer.parseInt(currentDisplay) / args[0])
    ),

    BKSP("\\[bksp\\]",
            0,
            (currentDisplay, args) -> (currentDisplay.length() == 1) ? "0" : currentDisplay.substring(0,
                    currentDisplay.length() - 1)
    ),

    OCT("\\[oct\\]",
            0,
            ((currentDisplay, args) -> Integer.toOctalString(Integer.parseInt(currentDisplay)))
    ),

    REPLACE("\\[(\\d+)->(\\d+)\\]",
            2,
            (currentDisplay, args) -> currentDisplay.replaceAll(String.valueOf(args[0]), String.valueOf(args[1]))
    ),

    EMPTY("empty",
            0,
            ((currentDisplay, args) -> currentDisplay));

    ButtonType(String pattern,
               int allowedArgs,
               ButtonHandler handler) {
        this.pattern = Pattern.compile(pattern);
        this.allowedArgs = allowedArgs;
        this.handler = handler;
    }

    private final Pattern pattern;

    private final int allowedArgs;

    private final ButtonHandler handler;

    public Pattern getPattern() {
        return pattern;
    }

    public int getAllowedArgs() {
        return allowedArgs;
    }

    public ButtonHandler getHandler() {
        return handler;
    }


}

record Button(ButtonType type, int... args) {

    Button {
        if (type.getAllowedArgs() != args.length) {
            throw new IllegalArgumentException("Expected [%d] argument(s) for operation [%s], passed [%d]".formatted(
                    this.type().getAllowedArgs(),
                    this.type().name(),
                    args.length
            ));
        }
    }

    static Button parse(String data) {
        for (var type : ButtonType.values()) {
            Matcher matcher = type.getPattern().matcher(data.trim());
            if (matcher.matches()) {
                int cnt = matcher.groupCount();
                int[] args = IntStream.rangeClosed(1, cnt)
                        .map(i -> Integer.parseInt(matcher.group(i)))
                        .toArray();
                return new Button(type, args);
            }
        }
        throw new IllegalArgumentException("No matched button type for data: " + data);
    }

    String handle(String displayed) {
        if (displayed.isBlank()) {
            System.err.println("Displayed: " + displayed);
            System.err.println("Type: " + this.type());
            System.err.println("Args: " + Arrays.toString(this.args()));
        }
        return this.type().getHandler()
                .execute(displayed, this.args);
    }
}


public class Day5Solver implements Solver {
    private final List<Button> buttons;

    public Day5Solver(String data) {
        this.buttons = Arrays.stream(data.split(" "))
                .map(String::trim)
                .map(Button::parse)
                .collect(Collectors.toList());
        buttons.add(new Button(ButtonType.EMPTY));
        buttons.add(new Button(ButtonType.EMPTY));
    }


    @Override
    public String part1() {

        Set<Integer> results = new HashSet<>();
        int n = buttons.size();

        for (int i = 0; i < n; i++) {
            Button first = buttons.get(i);
            for (int j = 0; j < n; j++) {
                Button second = buttons.get(j);
                for (int k = 0; k < n; k++) {
                    Button third = buttons.get(k);
                    results.add(handleButtonCombination(first, second, third));
                }
            }
        }

        int result = results.stream()
                .reduce(0, Integer::sum);

        return String.valueOf(result);
    }


    private int handleButtonCombination(Button... buttons) {

        String display = "0";
        for (Button btn : buttons) {
            display = btn.handle(display);
        }

        return Integer.parseInt(display);
    }


    @Override
    public String part2() {

        String displayed;
        Set<String> numbers = new HashSet<>(Set.of("0"));
        LinkedList<String> queue = new LinkedList<>(List.of("0"));

        while (!queue.isEmpty()) {
            displayed = queue.removeFirst();
            for (Button btn : buttons) {
                String newDisplay = btn.handle(displayed);
                if (newDisplay.length() < 5 && !numbers.contains(newDisplay)) {
                    numbers.add(newDisplay);
                    queue.add(newDisplay);
                }
            }
        }

        int result = numbers.stream()
                .mapToInt(Integer::parseInt)
                .reduce(0, Integer::sum);

        return String.valueOf(result);
    }
}
