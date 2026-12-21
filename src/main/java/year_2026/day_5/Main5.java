package year_2026.day_5;

import shared.utils.InputLoader;

public class Main5 {

    public static void main(String[] args) {

        Day5Solver solver = new Day5Solver(InputLoader.load(2026, 5).getFirst());
        solver.printSolution(); //26481 too high
    }
}
