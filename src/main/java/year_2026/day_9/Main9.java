package year_2026.day_9;

import common.utils.InputLoader;

public class Main9 {

    public static void main(String[] args) {

        String testData = """
                ...#..
                ......
                F...F.
                L..7..
                ......
                ...#..""";

        Day9Solver testSolver = new Day9Solver(testData);
        testSolver.printSolution();

        Day9Solver solver = new Day9Solver(InputLoader.load(2026,9));
        solver.printSolution();
    }
}
