package year_2015.day_2;

import shared.Solver;

import java.util.Arrays;
import java.util.List;

public class Solver_2015_2 implements Solver {

    private final int[][] giftDimensions;

    Solver_2015_2(List<String> instructions) {
        this.giftDimensions = parseInput(instructions);
    }

    @Override
    public String part1() {

        int totalPaperNeeded = Arrays.stream(this.giftDimensions)
                .mapToInt(this::requiredWrappingPaper)
                .sum();

        return String.valueOf(totalPaperNeeded);
    }

    @Override
    public String part2() {

        int totalRibbonNeeded = Arrays.stream(this.giftDimensions)
                .mapToInt(this::requiredRibbon)
                .sum();

        return String.valueOf(totalRibbonNeeded);
    }

    private int[][] parseInput(List<String> data) {

        int[][] dimensions = new int[data.size()][];

        for (int i = 0; i < data.size(); i++) {

            int[] currentGiftDimension = Arrays.stream(data.get(i).split("x"))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            if (currentGiftDimension.length != 3) {
                throw new IllegalArgumentException("Expected 3 dimension of present, found: " + currentGiftDimension.length);
            }

            dimensions[i] = currentGiftDimension;
        }
        return dimensions;
    }

    private int requiredWrappingPaper(int[] presentDimension) {

        int length = presentDimension[0];
        int width = presentDimension[1];
        int height = presentDimension[2];

        int[] areas = {length * width, length * height, width * height};

        Arrays.sort(areas);

        return 3 * areas[0] + 2 * areas[1] + 2 * areas[2];

    }

    private int requiredRibbon( int [] presentDimension){

        int length = presentDimension[0];
        int width = presentDimension[1];
        int height = presentDimension[2];

        int [] sortedDimensions = Arrays.stream(new int[] {length,width,height})
                .sorted()
                .toArray();

        int ribbonToBow = length * width * height;
        int ribbonToWrap = 2* (sortedDimensions[0] + sortedDimensions[1]) ;

        return ribbonToBow + ribbonToWrap;
    }


}
