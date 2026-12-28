package year_2015.day_14;

import shared.Solver;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_14 implements Solver {

    record Reindeer(String name, int speed, int flyTime, int restTime) {

        private static final Pattern PARSING_PATTERN = Pattern.compile(
                "([A-Z]{1}[a-z]+) can fly (\\d+) km/s for (\\d+) seconds, but then must rest for (\\d+) seconds.");

        static Reindeer parse(String data) {
            Matcher matcher = PARSING_PATTERN.matcher(data);
            if (matcher.matches()) {

                return new Reindeer(
                        matcher.group(1),
                        Integer.parseInt(matcher.group(2)),
                        Integer.parseInt(matcher.group(3)),
                        Integer.parseInt(matcher.group(4)));
            }

            throw new IllegalArgumentException("Cannot parse by given parsing pattern: " + data);
        }
    }

    private final List<Reindeer> reindeerList;
    private final static int RACE_TIME = 2503;

    Solver_2015_14(List<String> input) {
        this.reindeerList = input.stream()
                .map(Reindeer::parse)
                .toList();
    }

    @Override
    public String part1() {
        int maxDistance = 0;
        for (Reindeer reindeer : this.reindeerList) {
            maxDistance = Math.max(maxDistance, distance(reindeer, RACE_TIME));
        }
        return String.valueOf(maxDistance);
    }

    @Override
    public String part2() {

        int numberOfReindeer = this.reindeerList.size();
        int[] distances = new int[numberOfReindeer];
        int[] score = new int[numberOfReindeer];

        int maxDistance = 0;
        for (int i = 1; i <= RACE_TIME; i++) {

            for (int j = 0; j < numberOfReindeer; j++) {
                distances[j] = distance(this.reindeerList.get(j), i);
                maxDistance = Math.max(maxDistance, distances[j]);
            }
            for (int j = 0; j < numberOfReindeer; j++) {
                if (distances[j] == maxDistance) {
                    score[j]++;
                }
            }
        }

        int maxScore = 0;
        for (int s : score) {
            maxScore = Math.max(maxScore, s);
        }

        return String.valueOf(maxScore);
    }

    private static int distance(Reindeer reindeer,
                                int time) {

        int cycleTime = reindeer.flyTime() + reindeer.restTime();
        int totalCycles = time / cycleTime;
        int remainingTime = time % cycleTime;

        return reindeer.speed * (reindeer.flyTime() * totalCycles + Math.min(reindeer.flyTime(), remainingTime));
    }


}
