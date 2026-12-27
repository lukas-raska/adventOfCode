package year_2015.day_11;

import shared.Solver;

import java.util.HashSet;
import java.util.Set;

public class Solver_2015_11 implements Solver {

    private final String password;

    Solver_2015_11(String input) {
        this.password = input;
    }

    @Override
    public String part1() {
        return generateValidPassword(this.password);
    }

    @Override
    public String part2() {
        String previousResult = generateValidPassword(this.password);
        return generateValidPassword(previousResult);
    }

    private String generateValidPassword(String oldPassword) {

        String updatedPassword = oldPassword;
        do {
            updatedPassword = increment(updatedPassword);
        }
        while (!isValid(updatedPassword));

        return updatedPassword;
    }

    private boolean isValid(String password) {

        return hasValidLength(password) &&
                usedPermittedChars(password) &&
                containsStraightOfThree(password) &&
                containsTwoDoubledChars(password);
    }

    private boolean hasValidLength(String password) {
        final int MIN_LENGTH = 8;
        return password.length() >= MIN_LENGTH;
    }

    private boolean usedPermittedChars(String password) {
        char[] excluded = {'i', 'o', 'l'};
        for (char c : password.toCharArray()) {
            for (char excl : excluded) {
                if (c == excl) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean containsStraightOfThree(String password) {

        for (int i = 0; i < password.length() - 2; i++) {
            char first = password.charAt(i);
            char second = password.charAt(i + 1);
            char third = password.charAt(i + 2);
            if (third - second == 1 && second - first == 1) {
                return true;
            }
        }
        return false;
    }

    private boolean containsTwoDoubledChars(String password) {

        Set<Character> pairedCharactersSet = new HashSet<>();

        for (int i = 0; i < password.length() - 1; i++) {

            char first = password.charAt(i);
            char second = password.charAt(i + 1);

            if (first == second) {
                pairedCharactersSet.add(first);
                i++;
            }
        }
        return pairedCharactersSet.size() > 1;
    }

    private String increment(String password) {

        char[] passwordArray = password.toCharArray();
        int idx = passwordArray.length - 1;

        boolean overlapped;
        do {
            overlapped = false;
            passwordArray[idx]++;
            if (passwordArray[idx] > 'z') {
                passwordArray[idx] = 'a';
                overlapped = true;
                idx--;
                if (idx < 0) {
                    passwordArray = extendPasswordArray(passwordArray);
                    idx = 0;
                }
            }
        }
        while (overlapped);

        return new String(passwordArray);
    }

    private char[] extendPasswordArray(char[] original) {

        char[] newArray = new char[original.length + 1];
        newArray[0] = 'a';
        System.arraycopy(original, 0, newArray, 1, newArray.length - 1);

        return newArray;
    }
}
