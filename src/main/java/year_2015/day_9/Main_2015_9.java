package year_2015.day_9;

import shared.Solver;
import shared.utils.InputLoader;

public class Main_2015_9 {

    public static void main(String[] args) {

        String testData = """
                London to Dublin = 464
                London to Belfast = 518
                Dublin to Belfast = 141""";
        Solver testSolver = new Solver_2015_9(testData.lines().toList());
        testSolver.printSolution();

        Solver solver = new Solver_2015_9(InputLoader.load(2015,9));
        solver.printSolution();


    }
}
