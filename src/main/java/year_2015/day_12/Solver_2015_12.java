package year_2015.day_12;

import shared.Solver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Solver_2015_12 implements Solver {

    private final String content;

    Solver_2015_12(String input) {
        this.content = input;
    }

    @Override
    public String part1() {
        int result = getNumbersSum(this.content, null);
        return String.valueOf(result);
    }

    @Override
    public String part2() {
        int result = getNumbersSum(this.content, "red");
        return String.valueOf(result);
    }


    private static int getNumbersSum(String content,
                                     String excludedProperty) {

        int sum = 0;

        if (isObjectNode(content)) {

            String[] nodeValues = Arrays.stream(getElements(content))
                    .map(node -> node.split(":", 2)[1])
                    .toArray(String[]::new);

            if (!containsValue(nodeValues, excludedProperty)) {
                for (String value : nodeValues) {
                    sum += getNumbersSum(value, excludedProperty);
                }
            }
        }

        if (isArrayNode(content)) {
            String[] nodes = getElements(content);
            for (String node : nodes) {
                sum += getNumbersSum(node, excludedProperty);
            }
        }
        if (isNumberNode(content)) {
            sum += Integer.parseInt(content);
        }

        return sum;
    }

    private static boolean containsValue(String[] nodeValues,
                                         String searchValue) {

        return Arrays.stream(nodeValues)
                .anyMatch(value -> value.equals("\"" + searchValue + "\""));

    }

    private static boolean isArrayNode(String content) {
        return content.startsWith("[") && content.endsWith("]");
    }

    private static boolean isObjectNode(String content) {
        return content.startsWith("{") && content.endsWith("}");
    }

    private static boolean isNumberNode(String content) {
        return content.matches("-?\\d+");
    }

    private static String[] getElements(String content) {
        content = content.substring(1, content.length() - 1);
        List<String> nodes = new ArrayList<>();
        StringBuilder currentNode = new StringBuilder();
        int depth = 0;

        for (char c : content.toCharArray()) {

            if (c == '[' || c == '{') {
                depth++;
            }
            if (c == ']' || c == '}') {
                depth--;
            }

            if (c == ',' && depth == 0) {
                nodes.add(currentNode.toString());
                currentNode.setLength(0);
                continue;
            }

            currentNode.append(c);
        }

        nodes.add(currentNode.toString());

        return nodes.stream().toArray(String[]::new);
    }
}
