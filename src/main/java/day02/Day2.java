package day02;

import models.Day;
import util.FileHelper;

import java.util.HashMap;

public class Day2 extends Day {

    private final String INPUT;

    public Day2(boolean practice) {
        super(2, 1, 1, practice);
        INPUT = FileHelper.readIntoString(INPUT_FILE_NAME);
    }

    public int part1() {
        return heart1(INPUT);
    }
    public int part2() { return heart2(INPUT); }

    public int getDistanceByAsciiValues(char start, char end) {

        // If we're going forward in the sequence
        int distanceToNextLetter = (int) end - (int) start;

        // If we ended up wrapping around the sequence once
        if (distanceToNextLetter <= 0)
            return 6 + distanceToNextLetter;

        return distanceToNextLetter;
    }

    public int heart1(String str) {

        int sum = 0;

        // I want these all to be right next to each other in their ASCII values
        str = str.replace('r','a');
        str = str.replace('b','e');
        str = str.replace('o','b');
        str = str.replace('y','c');
        str = str.replace('g','d');
        str = str.replace('v','f');

        char prevChar = 'a'; // always start at red

        for (char c : str.toCharArray()) {
            sum += getDistanceByAsciiValues(prevChar, c);
            prevChar = c;
        }

        return sum;
    }

    public int heart2(String str) {

        int sum = 0;

        // I want these all to be right next to each other in their ASCII values
        str = str.replace('r','a');
        str = str.replace('b','e');
        str = str.replace('o','b');
        str = str.replace('y','c');
        str = str.replace('g','d');
        str = str.replace('v','f');

        // Traverse string and fill out HashMap of letter -> occurrenceInt
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : str.toCharArray()) {
            if (map.containsKey(c) == false)
                map.put(c, 1);
            else
                map.put(c, map.get(c) + 1);
        }

        // Now use map and a while loop I guess. or a for loop, for however many letters you've done so far
        int letterCount = 0;
        char prevChar = 'a'; // Always start at 'r' per instructions, and remember we converted R to A for ascii purposes

        while (letterCount != str.length()) {

            // Get next letter, by basically subtracting from ascii value (woohoo!)
            int tries = 0;
            char nextChar;
            do {

                nextChar = (char) ((int) prevChar - tries);

                if ((int) nextChar < (int) ('a'))
                    nextChar = (char) ((int) nextChar + 6);

                tries++;

            } while (map.containsKey(nextChar) == false || map.get(nextChar) <= 0);

            int numOfLoops = map.get(nextChar);
            letterCount += map.get(nextChar);

            if (prevChar == nextChar)
                sum += 6 * numOfLoops;
            else {
                sum += getDistanceByAsciiValues(prevChar, nextChar);
                sum += 6 * (numOfLoops - 1);
            }

            // Reset
            map.put(nextChar, 0);
            prevChar = nextChar;
        }

        return sum;
    }
}
