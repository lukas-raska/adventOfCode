package year_2026.day_7;

import common.Solver;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7Solver implements Solver<String, String> {

    private final static Pattern IS_AT = Pattern.compile("([A-Z]+) is at (\\d+),(\\d+)");
    private final static Pattern IS_FROM = Pattern.compile("([A-Z]+) is ([+-]\\d+),([+-]\\d+) from ([A-Z]+)");
    private final static Pattern IS_BETWEEN = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");

    private final List<String> instructions;
    private final boolean[] processed;
    private final Map<String, int[]> coordinatesMap;

    public Day7Solver(List<String> input) {
        this.instructions = input;
        this.processed = new boolean[this.instructions.size()];
        coordinatesMap = new HashMap<>(this.instructions.size());
    }

    public String part1() {
        return Arrays.toString(findCoordinates("SHOVEL"));
    }

    public String part2() {
       return null;
    }

    private int[] findCoordinates(String search) {
        int i = 0;
        int cnt = 0;
        while (!coordinatesMap.containsKey(search)) {
            cnt++;
            if (!processed[i]) {
                processed[i] = processInstruction(this.instructions.get(i));
                if (processed[i]) {
                    cnt = 0;
                }
            }
            i++;
            if (i == this.instructions.size()) {
                i = 0;
            }
            if (cnt > this.instructions.size()) {
                throw new IllegalStateException("Prošly se všechny instrukce, aniž by se našel další krok.");
            }
        }

        return this.coordinatesMap.get(search);
    }

    private boolean processInstruction(String instruction) {

        Matcher isAtMatcher = IS_AT.matcher(instruction);
        Matcher isFromMatcher = IS_FROM.matcher(instruction);
        Matcher isBetweenMatcher = IS_BETWEEN.matcher(instruction);

        //pattern (A is at x,y)
        if (isAtMatcher.find()) {
            String A = isAtMatcher.group(1);
            String x = isAtMatcher.group(2);
            String y = isAtMatcher.group(3);
            this.coordinatesMap.put(A, new int[]{Integer.parseInt(x), Integer.parseInt(y)});
            return true;
        }

        //pattern (A is dx,dy from B)
        else if (isFromMatcher.find()) {

            String A = isFromMatcher.group(1);
            String dx = isFromMatcher.group(2);
            String dy = isFromMatcher.group(3);
            String B = isFromMatcher.group(4);

            //znám B, dopočítám pozici A
            if (this.coordinatesMap.containsKey(B)) {
                int[] B_Coord = coordinatesMap.get(B);
                int A_x = B_Coord[0] + Integer.parseInt(dx);
                int A_y = B_Coord[1] + Integer.parseInt(dy);
                this.coordinatesMap.put(A, new int[]{A_x, A_y});
                return true;
                //znám A, dopočítám pozici B
            } else if (this.coordinatesMap.containsKey(A)) {
                int[] A_coord = coordinatesMap.get(A);
                int B_x = A_coord[0] - Integer.parseInt(dx);
                int B_y = A_coord[1] - Integer.parseInt(dy);
                this.coordinatesMap.put(B, new int[]{B_x, B_y});
                return true;
            } else {
                return false;
            }
        }

        //pattern: (A is between B and C)
        else if (isBetweenMatcher.find()) {
            String A = isBetweenMatcher.group(1);
            String B = isBetweenMatcher.group(2);
            String C = isBetweenMatcher.group(3);

            //znám B a C, zjistím A
            if (this.coordinatesMap.containsKey(B) && this.coordinatesMap.containsKey(C)) {
                int[] B_coord = this.coordinatesMap.get(B);
                int[] C_coord = this.coordinatesMap.get(C);
                int A_x = (B_coord[0] + C_coord[0]) / 2;
                int A_y = (B_coord[1] + C_coord[1]) / 2;
                this.coordinatesMap.put(A, new int[]{A_x, A_y});
                return true;
            }

            // znám A a B, zjistím C
            else if (this.coordinatesMap.containsKey(A) && this.coordinatesMap.containsKey(B)) {
                int[] A_coord = this.coordinatesMap.get(A);
                int[] B_coord = this.coordinatesMap.get(B);
                int C_x = 2 * A_coord[0] - B_coord[0];
                int C_y = 2 * A_coord[1] - B_coord[1];
                this.coordinatesMap.put(C, new int[]{C_x, C_y});
                return true;
            }

            // znám A a C, zjistím B
            else if (this.coordinatesMap.containsKey(A) && this.coordinatesMap.containsKey(C)) {
                int[] A_coord = coordinatesMap.get(A);
                int[] C_coord = coordinatesMap.get(C);
                int B_x = 2 * A_coord[0] - C_coord[0];
                int B_y = 2 * A_coord[1] - C_coord[1];
                this.coordinatesMap.put(C, new int[]{B_x, B_y});
                return true;
            } else {
                return false;
            }

        } else {
            throw new IllegalStateException("No pattern found for instruction: " + instruction);
        }
    }
}
