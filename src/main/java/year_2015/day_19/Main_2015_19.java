package year_2015.day_19;

import shared.Solver;
import shared.utils.InputLoader;

public class Main_2015_19 {

    public static void main(String[] args) {

        String testData = """
                e => H
                e => O
                H => HO
                H => OH
                O => HH
                
                HOHOHO""";

//        Solver testSolver = new Solver_2015_19(testData.lines().toList());
//        testSolver.printSolution();



        Solver solver = new Solver_2015_19(InputLoader.load(2015,19));
        solver.printSolution();
    }
}
