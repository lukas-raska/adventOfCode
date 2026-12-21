package year_2016.day_1;

import shared.Solver;

import java.util.HashSet;
import java.util.Set;

enum Compass {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0);

    int dx;
    int dy;

    Compass(int dx,
            int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    static Compass change(Compass current,
                          char direction) {

        int newOrdinal = switch (direction) {
            case 'L' -> current.ordinal() - 1;
            case 'R' -> current.ordinal() + 1;
            default -> throw new IllegalArgumentException("Unexpected direction: " + direction);
        };
        if (newOrdinal < 0) {
            newOrdinal = Compass.values().length - 1;
        }

        if (newOrdinal >= Compass.values().length) {
            newOrdinal = 0;
        }

        return Compass.values()[newOrdinal];
    }
}

class Location {
    int x;
    int y;

    public Location(int x,
                    int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Location location)) {
            return false;
        }

        return x == location.x && y == location.y;
    }

    @Override
    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        return result;
    }
}

public class Solver_2016_1 implements Solver {

    private final String[] commands;


    Solver_2016_1(String input) {
        this.commands = input.split(", ");
    }

    @Override
    public String part1() {

        Location current = new Location(0, 0);
        Compass course = Compass.NORTH;
        for (String cmd : this.commands) {
            course = Compass.change(course, cmd.charAt(0));
            int steps = Integer.parseInt(cmd.substring(1).trim());
            current.x += steps * course.dx;
            current.y += steps * course.dy;
        }

        int result = Math.abs(current.x) + Math.abs(current.y);

        return String.valueOf(result);
    }

    @Override
    public String part2() {

        Location current = new Location(0, 0);
        Compass course = Compass.NORTH;
        Set<Location> visited = new HashSet<>(Set.of(current));
        boolean found = false;

        for (String cmd : this.commands) {

            course = Compass.change(course, cmd.charAt(0));
            int steps = Integer.parseInt(cmd.substring(1).trim());

            for (int step = 0; step < steps; step++) {
                current.x += course.dx;
                current.y += course.dy;
                if (visited.contains(current)) {
                    found = true;
                    break;
                }
                visited.add(new Location(current.x, current.y));
            }
            if (found) {
                break;
            }
        }

        int result = Math.abs(current.x + Math.abs(current.y));

        return String.valueOf(result);
    }
}
