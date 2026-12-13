package common;

public interface Solver {

     String part1();

     String part2();

    default  void printSolution() {
        long start = System.nanoTime();
        String result1 = part1();
        long elapsedMillis = Math.round((System.nanoTime() - start) / 1_000_000.);
        System.out.println("Part 1: " + result1 + " (elapsed: " + elapsedMillis + " ms)");
        start = System.nanoTime();
        String result2 = part2();
        elapsedMillis = Math.round((System.nanoTime() - start) / 1_000_000.);
        System.out.println("Part 2: " + result2 + " (elapsed: " + elapsedMillis + " ms)");
    }


}
