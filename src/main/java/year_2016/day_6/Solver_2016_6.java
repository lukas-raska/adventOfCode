package year_2016.day_6;

import shared.Solver;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;

public class Solver_2016_6 implements Solver {

    final List<String> messages;

    public Solver_2016_6(List<String> input) {
        this.messages = input;
    }

    @Override
    public String part1() {
        return correctMessage(this::findByMostFrequentCharacter);
    }

    @Override
    public String part2() {
        return correctMessage(this::findByLeastFrequentCharacter);
    }

    private char findByMostFrequentCharacter(int[] frequencies) {

        return searchInFrequencies(
                frequencies,
                (frq, maxFrq) -> frq > maxFrq,
                -1);
    }

    private char findByLeastFrequentCharacter(int[] frequencies) {

        return searchInFrequencies(
                frequencies,
                (frq, minFrq) -> frq != 0 && frq < minFrq,
                Integer.MAX_VALUE);

    }

    private char searchInFrequencies(int[] frequencies,
                                     BiPredicate<Integer, Integer> updatingCondition,
                                     int startFrequency) {

        int searchedFrequency = startFrequency;
        int searchedIndex = -1;

        for (int k = 0; k < frequencies.length; k++) {
            int frq = frequencies[k];
            if (updatingCondition.test(frq, searchedFrequency)) {
                searchedFrequency = frq;
                searchedIndex = k;
            }
        }

        return (char) ('a' + searchedIndex);
    }

    private String correctMessage(Function<int[], Character> correctingFunction) {

        int messageLength = this.messages.getFirst().length();

        StringBuilder correctedMessage = new StringBuilder(messageLength);

        for (int i = 0; i < messageLength; i++) {
            int[] frequencies = new int['z' - 'a' + 1];
            for (String message : this.messages) {
                char current = message.charAt(i);
                frequencies[current - 'a']++;
            }
            char correctedLetter = correctingFunction.apply(frequencies);

            correctedMessage.append(correctedLetter);
        }

        return correctedMessage.toString();
    }
}
