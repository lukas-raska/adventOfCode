package year_2015.day_10;

import shared.Solver;

public class Solver_2015_10 implements Solver {

    private final String input;

    Solver_2015_10(String input) {
        this.input = input;
    }

    @Override
    public String part1() {

        int result = getSequenceLengthAfterPlayingLookAndSay(this.input, 40);

        return String.valueOf(result);
    }

    @Override
    public String part2() {

        int result = getSequenceLengthAfterPlayingLookAndSay(this.input, 50);

        return String.valueOf(result);
    }

    private int getSequenceLengthAfterPlayingLookAndSay(String sequence,
                                                        int rounds) {

        for (int i = 0; i < rounds; i++) {
            sequence = lookAndSay(sequence);
        }

        return sequence.length();
    }

    private String lookAndSay(String sequence) {

        if (sequence.isEmpty()) {
            return "";
        }

        StringBuilder newSequence = new StringBuilder();

        char digit = sequence.charAt(0);
        int digitsCount = 1;
        for (int i = 1; i < sequence.length(); i++) {

            char next = sequence.charAt(i);

            if (next == digit) {
                digitsCount++;
            } else {
                newSequence.append(digitsCount).append(digit);
                digit = next;
                digitsCount = 1;
            }
        }

        newSequence.append(digitsCount).append(digit);

        return newSequence.toString();
    }


}
