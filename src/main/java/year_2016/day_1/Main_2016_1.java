package year_2016.day_1;

import shared.Solver;
import shared.utils.InputLoader;

public class Main_2016_1 {

    public static void main(String[] args) {

        Solver solver = new Solver_2016_1(InputLoader.loadString(2016, 1));
        solver.printSolution();
    }
}
