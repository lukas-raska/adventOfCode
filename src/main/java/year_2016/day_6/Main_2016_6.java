package year_2016.day_6;

import shared.Solver;
import shared.utils.InputLoader;

public class Main_2016_6 {

    public static void main(String[] args) {

        String testData = """
                eedadn
                drvtee
                eandsr
                raavrd
                atevrs
                tsrnev
                sdttsa
                rasrtv
                nssdts
                ntnada
                svetve
                tesnvt
                vntsnd
                vrdear
                dvrsen
                enarar""";

        Solver testSolver = new Solver_2016_6(testData.lines().toList());
        testSolver.printSolution();

        Solver solver = new Solver_2016_6(InputLoader.load(2016,6));
        solver.printSolution();
    }
}
