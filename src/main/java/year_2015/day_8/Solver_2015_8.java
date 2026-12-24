package year_2015.day_8;

import shared.Solver;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_8 implements Solver {

    private final List<String> lines;

    private static final String ESCAPED_DOUBLE_BACKSLASH = "\\\\\\\\";
    private static final String ESCAPED_QUOTE = "\\\\\"";
    private static final String ESCAPED_HEXADECIMAL = "\\\\[xX][a-fA-F0-9]{2}";

    private static final Pattern ESCAPED_PATTERN = Pattern.compile("(%s|%s|%s)".formatted(
            ESCAPED_DOUBLE_BACKSLASH,
            ESCAPED_HEXADECIMAL,
            ESCAPED_QUOTE)
    );


    Solver_2015_8(List<String> data) {
        this.lines = data;
    }

    private int stringLengthWithoutEscaping(String line) {

        int length = line.length();
        int catchedGroupsCnt = 0;

        Matcher matcher = ESCAPED_PATTERN.matcher(line);
        while (matcher.find()) {
            String group = matcher.group();
            catchedGroupsCnt++;
            length -= group.length();
        }

        return length - 2 + catchedGroupsCnt;
    }

    private int getLengthWithAddedEscaping(String line) {

        int openingAndClosingQuotesLength = 4;
        int escapingCnt = 0;

        for (int i = 1; i < line.length() - 1; i++) {
            char c = line.charAt(i);
            if (c == '"' || c == '\\') {
                escapingCnt++;
            }
        }

        return line.length() + escapingCnt + openingAndClosingQuotesLength;

    }

    @Override
    public String part1() {

        int total = 0;
        for (String line : lines) {
            int codeLength = line.length();
            int stringLength = stringLengthWithoutEscaping(line);
            int diff = codeLength - stringLength;
            total += diff;
        }
        return String.valueOf(total);
    }

    @Override
    public String part2() {

        int origLength = this.lines.stream()
                .mapToInt(String::length)
                .sum();

        int lengthWithEscapes = this.lines.stream()
                .mapToInt(this::getLengthWithAddedEscaping)
                .sum();

        return String.valueOf(lengthWithEscapes - origLength);
    }
}
