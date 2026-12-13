package year_2026.day_4;

import common.Solver;

import java.util.List;

public class Day4Solver implements Solver {

    private final List<String> barcodes;

    public Day4Solver(List<String> data) {
        this.barcodes = data;
    }

    @Override
    public String part1() {

        int result = barcodes.stream()
                .mapToInt(this::getMinRepairCost)
                .sum();

        return String.valueOf(result);
    }

    @Override
    public String part2() {

        String joinedBarcodes = this.barcodes.stream()
                .reduce("", String::concat);
        int result = getMinRepairCost(joinedBarcodes);

        return String.valueOf(result);
    }

    public int getMinRepairCost(String barcode) {

        for (int i = 1; i <= barcode.length(); i++) {

            boolean foundUnmatchedParts = false;

            String[] parts = splitByLength(barcode, i);
            for (int j = 0; j < parts.length - 1; j++) {
                String part1 = parts[j];
                for (int k = 1; k < parts.length; k++) {
                    String part2 = parts[k];
                    if (!matches(part1, part2)) {
                        foundUnmatchedParts = true;
                        break;
                    }
                }
                if (foundUnmatchedParts) {
                    break;
                }
            }

            if (!foundUnmatchedParts) {
                return i;
            }
        }
        return barcode.length();
    }

    String[] splitByLength(String barcode,
                           int instructionLength) {

        int partsCnt = (int) Math.ceil((double) barcode.length() / instructionLength);
        String[] parts = new String[partsCnt];

        for (int i = 0; i < partsCnt; i++) {
            int start = i * instructionLength;
            int end = Math.min(start + instructionLength, barcode.length());
            String currentpart = barcode.substring(start, end);
            if (currentpart.length() < instructionLength) {
                currentpart += "?".repeat(instructionLength - currentpart.length());
            }
            parts[i] = currentpart;
        }

        return parts;
    }

    private boolean matches(String part1,
                            String part2) {
        if (part1.length() != part2.length()) {
            throw new IllegalArgumentException("Lengths of parts must be equal: %s, %s ".formatted(part1, part2));
        }
        boolean matches = false;
        for (int i = 0; i < part1.length(); i++) {
            char c1 = part1.charAt(i);
            char c2 = part2.charAt(i);
            matches = c1 == c2 || c1 == '?' || c2 == '?';

            if (!matches) {
                break;
            }
        }
        return matches;
    }
}
