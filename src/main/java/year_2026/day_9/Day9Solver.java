package year_2026.day_9;

import shared.Solver;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day9Solver implements Solver {

    enum Direction {

        ABOVE(-1, 0),
        BELOW(1, 0),
        LEFT(0, -1),
        RIGHT(0, 1);

        private final int dRow;
        private final int dCol;

        Direction(int dRow,
                  int dCol) {
            this.dRow = dRow;
            this.dCol = dCol;
        }


    }

    private final char[][] board;

    private static final char VERTICAL = '|';
    private static final char HORIZONTAL = '-';
    private static final char DOWN_RIGHT = 'F';
    private static final char DOWN_LEFT = '7';
    private static final char UP_RIGHT = 'L';
    private static final char UP_LEFT = 'J';

    private static final char DAMAGED = '.';
    private static final char OBSTRUCTION = '#';

    private static final Map<Direction, Set<Character>> connectionPossiblitiesMap = Map.of(
            Direction.ABOVE, Set.of(VERTICAL, DOWN_LEFT, DOWN_RIGHT),
            Direction.BELOW, Set.of(VERTICAL, UP_LEFT, UP_RIGHT),
            Direction.LEFT, Set.of(HORIZONTAL, DOWN_RIGHT, UP_RIGHT),
            Direction.RIGHT, Set.of(HORIZONTAL, DOWN_LEFT, UP_LEFT)
    );


    public Day9Solver(List<String> data) {
        this.board = data.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    public Day9Solver(String data) {
        this(data.lines().toList());
    }


    @Override
    public String part1() {
        final int rows = this.board.length;
        final int cols = this.board[0].length;
        boolean changed;

        do {
            changed = false;
            boolean repairSuccessful;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    char current = this.board[r][c];
                    if (current == DAMAGED) {
                        repairSuccessful = repair(r, c);
                        if (!changed && repairSuccessful) {
                            changed = true;
                        }
                    }
                }
            }
        }
        while (changed);

        return String.valueOf(countPrintTime());

    }

    @Override
    public String part2() {
        return "";
    }

    private long countPrintTime() {
        final Map<Character, Integer> basePrintTimeMap = Map.of(
                VERTICAL, 2,
                HORIZONTAL, 3,
                DOWN_RIGHT, 5,
                DOWN_LEFT, 7,
                UP_RIGHT, 11,
                UP_LEFT, 13
        );
        final int rows = this.board.length;
        final int cols = this.board[0].length;
        long totalTime = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char current = this.board[r][c];
                if (basePrintTimeMap.containsKey(current)) {
                    int basePrintTime = basePrintTimeMap.get(current);
                    long positionFactor = 1 + r + 1000L * c;
                    totalTime += basePrintTime * positionFactor;
                }
            }
        }

        return totalTime;
    }

    private boolean repair(int row,
                           int col) {
        var connections = getExistingConnections(row, col);
        var spaces = getFreeSpacesAround(row, col);

        switch (connections.size()) {
            case 2 -> {
                this.board[row][col] = replacement(connections);
                return true;
            }
            case 1 -> {
                if (spaces.size() == 1) {
                    Set<Direction> possibleConn = new HashSet<>(connections);
                    possibleConn.addAll(spaces);
                    this.board[row][col] = replacement(possibleConn);
                    return true;
                }
            }
            case 0 -> {
                if (spaces.size() == 2) {
                    this.board[row][col] = replacement(spaces);
                    return true;
                }
            }
        }
        return false;
    }

    private char replacement(Set<Direction> connections) {

        if (connections.size() != 2) {
            throw new IllegalArgumentException("Possible only 2 connections, found %d" + connections.size());
        }

        if (connections.contains(Direction.ABOVE) && connections.contains(Direction.BELOW)) {
            return VERTICAL;
        }
        if (connections.contains(Direction.ABOVE) && connections.contains(Direction.LEFT)) {
            return UP_LEFT;
        }
        if (connections.contains(Direction.ABOVE) && connections.contains(Direction.RIGHT)) {
            return UP_RIGHT;
        }
        if (connections.contains(Direction.BELOW) && connections.contains(Direction.LEFT)) {
            return DOWN_LEFT;
        }
        if (connections.contains(Direction.BELOW) && connections.contains(Direction.RIGHT)) {
            return DOWN_RIGHT;
        }
        if (connections.contains(Direction.LEFT) && connections.contains(Direction.RIGHT)) {
            return HORIZONTAL;
        }

        throw new IllegalStateException("No replacement found for connections: " + connections);
    }

    private Set<Direction> getExistingConnections(int row,
                                                  int col) {
        final int MAX_ROW = this.board.length;
        final int MAX_COL = this.board[0].length;
        Set<Direction> connections = new HashSet<>(2);

        for (var direction : Direction.values()) {
            int nextRow = row + direction.dRow;
            int nextCol = col + direction.dCol;
            if (nextRow >= 0 && nextRow < MAX_ROW && nextCol >= 0 && nextCol < MAX_COL) {
                char next = this.board[nextRow][nextCol];
                if (connectionPossiblitiesMap.get(direction).contains(next)) {
                    connections.add(direction);
                }
            }
            if (connections.size() > 2) {
                throw new IllegalStateException("For row = %d. col = %d found more than 2 connections. Check data!".formatted(
                        row,
                        col));
            }
        }
        return connections;
    }

    private Set<Direction> getFreeSpacesAround(int row,
                                               int col) {
        final int MAX_ROW = this.board.length;
        final int MAX_COL = this.board[0].length;
        Set<Direction> freeSpaces = new HashSet<>(4);

        for (var direction : Direction.values()) {
            int nextRow = row + direction.dRow;
            int nextCol = col + direction.dCol;
            if (nextRow >= 0 && nextRow < MAX_ROW && nextCol >= 0 && nextCol < MAX_COL) {
                char next = this.board[nextRow][nextCol];
                if (next == DAMAGED) {
                    freeSpaces.add(direction);
                }
            }
        }
        return freeSpaces;
    }

    private void visualiseBoard() {
        final int rows = this.board.length;
        final int cols = this.board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.print(this.board[r][c]);
            }
            System.out.println();
        }
        System.out.println();
    }


}
