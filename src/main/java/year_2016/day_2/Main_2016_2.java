package year_2016.day_2;

import common.Solver;
import common.utils.InputLoader;

public class Main_2016_2 {

    public static void main(String[] args) {

        String testData = """
                ULL
                RRDDD
                LURDL
                UUUUD""";

        Solver testSolver = new Solver_2016_2(testData.lines().toList());
        testSolver.printSolution();

        Solver solver = new Solver_2016_2(InputLoader.load(2016,2));
        solver.printSolution();
    }
}
