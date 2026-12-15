package year_2015.day_4;

import common.Solver;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Solver_2015_4 implements Solver {

    private final String secretKey;

    Solver_2015_4(String input) {
        this.secretKey = input;
    }

    @Override
    public String part1() {

        for (int i = 1; i < Integer.MAX_VALUE; i++) {
            if (md5Hash(secretKey + i).startsWith("00000")) {
                return String.valueOf(i);
            }
        }
        throw new IllegalStateException("No result found");
    }

    @Override
    public String part2() {
        for (int i = 1; i < Integer.MAX_VALUE; i++) {
            if (md5Hash(secretKey + i).startsWith("000000")) {
                return String.valueOf(i);
            }
        }
        throw new IllegalStateException("No result found");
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