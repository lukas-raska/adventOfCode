package year_2026.day_11;

import common.Solver;

import java.util.List;

public class Day11Solver implements Solver<String, String> {

    private long acc;
    private final List<long[]> commands;

    public Day11Solver(int itemToLocate,
                       List<String> commands) {
        this.acc = itemToLocate;
        this.commands = commands.stream()
                .map(Day11Solver::parse)
                .toList();
    }

    private static long[] parse(String cmd) {
        long[] parsed = new long[4];
        cmd = cmd.substring(cmd.indexOf("=") + 2);
        String[] parts = cmd.split("if");

        String[] functionParts = parts[0].trim().split(" ");
        String firstFuncMember = functionParts[0].trim();
        String secondFuncMember = functionParts[2].trim();
        char funcOperator = functionParts[1].trim().charAt(0);

        if (funcOperator == '+') {
            parsed[0] = 0;
            parsed[1] = Long.parseLong(secondFuncMember);
        } else {
            parsed[0] = 1;
            parsed[1] = Long.parseLong(firstFuncMember);
        }


        if (parts.length == 2) {

            String[] conditionParts = parts[1].trim().split(" ");
            char conditionOperator = conditionParts[1].trim().charAt(0);
            long conditionMember = Long.parseLong(conditionParts[2].trim());

            parsed[2] = (conditionOperator == '<') ? 0 : 1;
            parsed[3] = conditionMember;

            return parsed;

        }
        return new long[]{parsed[0], parsed[1]};
    }

    private long handle(long oldValue,
                        long[] cmd) {

        if (cmd.length != 4 || (cmd[2] == 0 ? oldValue < cmd[3] : oldValue > cmd[3])) {
            return cmd[0] == 0 ? oldValue + cmd[1] : cmd[1] - oldValue;
        }
       return oldValue;
    }


    public String part1() {
        long accum = this.acc;
        for (long[] cmd : this.commands) {
            accum = handle(accum,cmd);
        }
        return "" + accum;
    }


    public String part2() {

       return "";
    }


}
