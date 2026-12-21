package year_2016.day_4;

import common.Solver;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

record Room(String encryptedName, int sectorId, String checkSum) {

    final static Pattern roomPattern = Pattern.compile("([a-z-]+)(\\d+)\\[([a-z]+)]");

    static Room parse(String data) {
        Matcher matcher = roomPattern.matcher(data);
        if (matcher.find() && matcher.groupCount() == 3) {
            String encryptedName = matcher.group(1);
            String sectorId = matcher.group(2);
            String checkSum = matcher.group(3);
            return new Room(
                    encryptedName.substring(0, encryptedName.length() - 1),
                    Integer.parseInt(sectorId),
                    checkSum
            );
        }
        throw new IllegalArgumentException("Cannot parse data: " + data);
    }
}

public class Solver_2016_4 implements Solver {

    private final List<Room> rooms;

    Solver_2016_4(List<String> rooms) {
        this.rooms = rooms.stream()
                .map(Room::parse)
                .toList();
    }

    @Override
    public String part1() {

        int sum = this.rooms.stream()
                .filter(this::isReal)
                .mapToInt(Room::sectorId)
                .sum();

        return String.valueOf(sum);
    }

    @Override
    public String part2() {

        final String search = "north";

        int id = this.rooms.stream()
                .filter(room -> decrypt(room).contains(search))
                .findFirst()
                .orElseThrow()
                .sectorId();

        return String.valueOf(id);
    }

    private Map<Character, Integer> letterFrequencyMap(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                map.merge(c, 1, Integer::sum);
            }
        }
        return map;
    }

    private boolean isReal(Room room) {

        var mapped = letterFrequencyMap(room.encryptedName())
                .entrySet().stream()
                .sorted(
                        Map.Entry.<Character, Integer>comparingByValue(Comparator.reverseOrder())
                                .thenComparing(Map.Entry.comparingByKey()))
                .limit(room.checkSum().length())
                .map(Map.Entry::getKey)
                .collect(StringBuilder::new,
                        StringBuilder::append,
                        StringBuilder::append);

        return room.checkSum().contentEquals(mapped);
    }

    String decrypt(Room room) {

        int alphabetLength = 'z' - 'a' + 1;
        int shift = room.sectorId() % alphabetLength;
        StringBuilder decryptedResult = new StringBuilder();

        for (char encrypted : room.encryptedName().toCharArray()) {
            char decrypted = (encrypted == '-') ? ' ' : (char) ('a' + (encrypted - 'a' + shift) % alphabetLength);
            decryptedResult.append(decrypted);
        }

        return decryptedResult.toString();
    }
}
