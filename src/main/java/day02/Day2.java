package day02;

import models.Day;
import util.FileHelper;

public class Day2 extends Day {

    private final String INPUT;

    public Day2(boolean practice) {
        super(2, 1, 1, practice);
        INPUT = FileHelper.readIntoString(INPUT_FILE_NAME);
    }

    public int part1() {
        return heart(INPUT);
    }

    public int part2() {

        return -1;
    }

    public int heart(String str) {

        int sum = 0;

        // I want these all to be right next to each other in their ASCII values
        str = str.replace('r','a');
        str = str.replace('b','e');
        str = str.replace('o','b');
        str = str.replace('y','c');
        str = str.replace('g','d');
        str = str.replace('v','f');

        char prevChar = 'a'; // always start at red (?)

        for (char c : str.toCharArray()) {

            // If we're going forward in the sequence
            int distance = (int) c - (int) prevChar;

            // If we ended up wrapping around the sequence once
            if (distance <= 0)
                distance = 6 - Math.abs(distance);

            sum += distance;

            prevChar = c;
        }

        return sum;
    }
}
