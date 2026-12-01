package day01;

import models.Day;
import util.FileHelper;

import javax.print.attribute.IntegerSyntax;
import java.util.HashMap;

public class Day1 extends Day {

    private final int[] INPUT;

    public Day1(boolean practice) {
        super(1, 1999, 21, practice);
        INPUT = FileHelper.readIntoArray_Int(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {

        int result = 1;

        // [1, 5, 6, 5, 5, 5] turns into { (1, 1) (5, 4) (6, 1) }
        HashMap<Integer, Integer> dictionary = convertInputToHashMap();

        // Now traverse the dictionary's keyset and figure out which ones have the biggest value
        int howManyNumbersToFind = 3;

        for (int i = 0; i < howManyNumbersToFind; i++) {

            // Traverse the dictionary's keyset and save the biggest pair

            int keyWithLargestValue = INPUT[0];
            int largestValue = dictionary.get(INPUT[0]);

            for (int key : dictionary.keySet()) {
                int value = dictionary.get(key);
                if (value >= largestValue) {
                    keyWithLargestValue = key;
                    largestValue = value;
                }
            }

            // Neutralize the threat by setting the key with largest value to have a value of -1
            dictionary.put(keyWithLargestValue, -1);

            // Now multiply
            if (largestValue < 0) System.out.println("Uh-oh spaghettio");
            else result *= keyWithLargestValue;
        }

        return result;
    }

    /*
     *
     */
    public int part2() {

        int result = 1;

        // [1, 5, 6, 5, 5, 5] turns into { (1, 1) (5, 4) (6, 1) }
        HashMap<Integer, Integer> dictionary = convertInputToHashMap();

        // Now traverse the dictionary's keyset and figure out which ones have the smallest value
        int howManyNumbersToFind = 3;

        for (int i = 0; i < howManyNumbersToFind; i++) {

            // Traverse the dictionary's keyset and save the smallest pair

            int keyWithSmallestValue = INPUT[0];
            int smallestValue = dictionary.get(INPUT[0]); // I need a number so big that it won't occur naturally in the set

            for (int key : dictionary.keySet()) {
                int value = dictionary.get(key);
                if (value <= smallestValue) {
                    keyWithSmallestValue = key;
                    smallestValue = value;
                }
            }

            // Neutralize the threat by setting the key with largest value to have a value of -1
            dictionary.put(keyWithSmallestValue, INPUT.length + 5);

            // Now multiply
            if (smallestValue < 0) System.out.println("Uh-oh spaghettio");
            else result *= keyWithSmallestValue;
        }

        return result;
    }

    public HashMap<Integer, Integer> convertInputToHashMap() {
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int n : INPUT) {
            if (hashMap.containsKey(n) == false) {
                hashMap.put(n, 1);
            } else {
                hashMap.put(n, hashMap.get(n) + 1);
            }
        }
        return hashMap;
    }
}
