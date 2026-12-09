package year_2026.day_6;

import common.utils.InputLoader;

public class Main6 {

    public static void main(String[] args) {

        Day6Solver solver = new Day6Solver(InputLoader.load(2026,6));
        solver.printSolution();

        String testData = """
                7-8
                6-9,8
                1-4,6
                5-7,6,2
                9-2,4
                3-1
                8-3""";

//        Day6Solver testSolver = new Day6Solver(Arrays.stream(testData.split("\n")).toList());
//        testSolver.printSolution();
    }
}
