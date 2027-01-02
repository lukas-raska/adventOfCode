package year_2015.day_20;

import shared.Solver;

import java.util.ArrayList;
import java.util.List;

public class Solver_2015_20 implements Solver {

    private final int presentsTarget;

    Solver_2015_20(String input) {
        this.presentsTarget = Integer.parseInt(input);
    }

    @Override
    public String part1() {

        int giftedHouse = 1;
        int presents;

        do {
            presents = 0;
            for (int elf : visitingElves(giftedHouse)) {
                presents += 10 * elf;
            }
            giftedHouse++;
        }
        while (presents < presentsTarget);


        return String.valueOf(giftedHouse - 1);

    }

    @Override
    public String part2() {

        List<Integer> elvesGiftCounter = new ArrayList<>(List.of(0));

        int giftedHouse = 1;
        int presents;

        do {
            presents = 0;
            elvesGiftCounter.add(0);
            for (int elf : visitingElves(giftedHouse)) {
                if (elvesGiftCounter.get(elf) < 50) {
                    presents += 11 * elf;
                    elvesGiftCounter.set(elf, elvesGiftCounter.get(elf) + 1);
                }

            }
            giftedHouse++;
        }
        while (presents < presentsTarget);

        return String.valueOf(giftedHouse - 1);
    }

    private List<Integer> visitingElves(int houseNo) {

        List<Integer> elves = new ArrayList<>();

        for (int i = houseNo; i > 0; i--) {
            if (houseNo % i == 0) {
                elves.add(i);
            }
        }
        return elves;
    }
}
