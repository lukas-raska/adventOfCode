package year_2015.day_1;

import shared.Solver;
import shared.utils.InputLoader;

public class Main_2015_1 {

    public static void main(String[] args) {

        Solver solver = new Solver_2015_1(InputLoader.loadString(2015,1));
        solver.printSolution();
    }
}
