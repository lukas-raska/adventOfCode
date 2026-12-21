package year_2016.day_5;

import shared.Solver;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Solver_2016_5 implements Solver {

    private final String doorId;

    public Solver_2016_5(String input) {
        this.doorId = input;
    }

    @Override
    public String part1() {

        final int EXPECTED_PASSWORD_LENGTH = 8;
        final String EXPECTED_HASH_PREFIX = "00000";
        final int FIRST_VALID_INDEX = EXPECTED_HASH_PREFIX.length();
        final StringBuilder password = new StringBuilder(EXPECTED_PASSWORD_LENGTH);

        for (int i = 0; i < Integer.MAX_VALUE; i++) {

            String hash = md5Hash(doorId + i);
            if (hash.startsWith(EXPECTED_HASH_PREFIX)) {
                password.append(hash.charAt(FIRST_VALID_INDEX));
            }
            if (password.length() == EXPECTED_PASSWORD_LENGTH) {
                return password.toString();
            }
        }
        throw new IllegalStateException("Password not found");
    }

    @Override
    public String part2() {

        final int EXPECTED_PASSWORD_LENGTH = 8;
        final String EXPECTED_HASH_PREFIX = "00000";
        final int POSITION_INDEX = EXPECTED_HASH_PREFIX.length();
        final int FIRST_VALID_INDEX = POSITION_INDEX + 1;
        final char EMPTY_CHAR = '-';
        final StringBuilder password = new StringBuilder(String.valueOf(EMPTY_CHAR).repeat(EXPECTED_PASSWORD_LENGTH));
        int lettersFound = 0;

        for (int i = 0; i < Integer.MAX_VALUE; i++) {
            String hash = md5Hash(doorId + i);
            if (hash.startsWith(EXPECTED_HASH_PREFIX)) {
                char positionLetter = hash.charAt(POSITION_INDEX);
                char passwordLetter = hash.charAt(FIRST_VALID_INDEX);
                if (Character.isDigit(positionLetter)) {
                    int position = Character.getNumericValue(positionLetter);
                    if (position >= 0 && position < EXPECTED_PASSWORD_LENGTH && password.charAt(position) == EMPTY_CHAR) {
                        password.setCharAt(position, passwordLetter);
                        lettersFound++;
                        if (lettersFound == EXPECTED_PASSWORD_LENGTH) {
                            return password.toString();
                        }
                    }
                }
            }
        }

        throw new IllegalStateException("Password not found.");
    }

    private String md5Hash(String input) {
        try {
            byte[] hash = MessageDigest.getInstance("MD5")
                    .digest(input.getBytes());
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
