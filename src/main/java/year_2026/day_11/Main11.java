package year_2026.day_11;

import common.utils.InputLoader;

public class Main11 {

    public static void main(String[] args) {


        String testData = """
                acc = acc + 48 if acc < 460
                acc = 1538 - acc
                acc = 2109 - acc if acc > 1055
                acc = acc + 513
                acc = acc + -8 if acc > 1554
                acc = 3937 - acc
                acc = 4773 - acc if acc > 2385
                acc = acc + 1 if acc > 2380
                acc = 4765 - acc if acc < 2382
                acc = acc + -1 if acc < 2384
                acc = 4769 - acc if acc < 2385
                acc = acc + -359""";

//        Day10Solver testSolver = new Day10Solver(2026, testData.lines().toList());
//        testSolver.printSolution();



                Day11Solver solver = new Day11Solver(2026, InputLoader.load(2026,11));
                solver.printSolution(); //4197096330 too low
    }

}
