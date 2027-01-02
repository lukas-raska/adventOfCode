package year_2015.day_19;

import shared.Solver;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Solver_2015_19 implements Solver {

    private final Map<String, Set<String>> possibleReplacements;

    private final Map<String, Set<String>> reversedReplacements;

    private String molecule;

    Solver_2015_19(List<String> input) {
        this.possibleReplacements = new HashMap<>();
        for (String line : input) {
            if (line.contains(" => ")) {
                String[] split = line.split(" => ");
                this.possibleReplacements.putIfAbsent(split[0], new HashSet<>());
                this.possibleReplacements.get(split[0]).add(split[1]);
            }
        }
        this.molecule = input.getLast();

        this.reversedReplacements = new HashMap<>();
        for (var key : this.possibleReplacements.keySet()) {
            for (var value : this.possibleReplacements.get(key)) {
                this.reversedReplacements.putIfAbsent(value, new HashSet<>());
                this.reversedReplacements.get(value).add(key);
            }
        }
    }

    @Override
    public String part1() {

        Set<String> replacedMolecules = new HashSet<>();

        for (var element : possibleReplacements.keySet()) {
            Matcher matcher = Pattern.compile(element).matcher(this.molecule);
            while (matcher.find()) {
                for (String replacement : this.possibleReplacements.get(element)) {
                    replacedMolecules.add(
                            new StringBuilder(this.molecule)
                                    .replace(matcher.start(), matcher.end(), replacement)
                                    .toString());
                }
            }

        }

        return String.valueOf(replacedMolecules.size());
    }

    @Override
    public String part2() {

        int[] minFound = {Integer.MAX_VALUE};
        Map<String, Integer> traversedCache = new HashMap<>();
        //traverse(new StringBuilder(this.molecule), minFound, traversedCache, 0);
        // průchod pomocí DFS nalezne platnou cestu, ale neprojde všechny větve
        // count steps - hack vycházející z pravidel zadání schovaných v této úloze
        int result = countSteps();

        return String.valueOf(result);
    }


    private int countSteps() {

        int totalElements = 0;
        int countOf_Y = 0;
        int countOf_Ar = 0;
        int countOf_Rn = 0;

        for (int i = 0; i < this.molecule.length(); i++) {
            char curr = this.molecule.charAt(i);
            char next = i < this.molecule.length() - 1 ? this.molecule.charAt(i + 1) : '-';
            if (Character.isUpperCase(curr)) {
                totalElements++;
            }
            if (curr == 'R' && next == 'n') {
                countOf_Rn++;
            }
            if (curr == 'A' && next == 'r') {
                countOf_Ar++;
            }
            if (curr == 'Y') {
                countOf_Y++;
            }
        }

        return totalElements - countOf_Ar - countOf_Rn - 2 * countOf_Y - 1;
    }


    private void traverse(StringBuilder current,
                          int[] minFound,
                          Map<String, Integer> traversedMap,
                          int steps) {

        if (steps >= minFound[0]) {
            return;
        }

        if (current.toString().contains("e")) {
            if (current.length() == 1) {
                System.out.print("Current: " + current);
                System.out.println(" Steps: " + steps);
                minFound[0] = steps;
            } else {
                return;
            }
        }

        if (!traversedMap.containsKey(current.toString())) {
            traversedMap.put(current.toString(), steps);
        } else {
            int storedSteps = traversedMap.get(current.toString());
            if (steps < storedSteps) {
                traversedMap.replace(current.toString(), storedSteps, steps);
            } else {
                return;
            }
        }

        for (String element : getPossibleSortedByNumberOfElements(current.toString())) {

            for (String replacement : this.reversedReplacements.get(element)) {
                Matcher matcher = Pattern.compile(element).matcher(current.toString());
                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    String before = current.toString();
                    current.replace(start, end, replacement);
                    String after = current.toString();
                    //                        System.out.printf("Current %s --> %s (replacing %s --> %s at index %d to %d%n", before, after,
                    //                                element
                    //                                , replacement, start, end);

                    traverse(current, minFound, traversedMap, steps + 1);
                    current = new StringBuilder(before);
                }
            }

        }
    }

    private List<String> getPossibleSortedByNumberOfElements(String current) {
        return this.reversedReplacements.keySet().stream()
                .filter(current::contains)
                .sorted((s1, s2) -> Integer.compare(countNumberOfElements(s2), countNumberOfElements(s1)))
                .toList();
    }

    private int countNumberOfElements(String formula) {
        int cnt = 0;
        for (char c : formula.toCharArray()) {
            if (Character.isUpperCase(c)) {
                cnt++;
            }
        }
        return cnt;
    }


}
