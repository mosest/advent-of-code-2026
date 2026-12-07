package day04;

import models.Day;
import util.FileHelper;

import java.util.Arrays;

public class Day4 extends Day {

    private final String[] INPUT;

    public Day4(boolean practice) {
        super(4, 3985, 6, practice);
        INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {
        return Arrays.stream(INPUT).map(Day4::trimEndQuestionMarks).mapToInt(Day4::evaluateBarcode).sum();
    }

    public int part2() {
        return 13;
    }

    public static String trimEndQuestionMarks(String str) {

        int finalRealCharIndex = 0;

        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('r'));
        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('o'));
        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('y'));
        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('g'));
        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('b'));
        finalRealCharIndex = Math.max(finalRealCharIndex, str.lastIndexOf('v'));

        return str.substring(0, finalRealCharIndex + 1);
    }

    public static int evaluateBarcode(String barcode) {

        // Case 0: empty string (should never happen but I screwed myself on one of my tests so now it's here)
        if (barcode.isEmpty()) return 1;

        // Case 1: Oops all ?s
        if (barcode.matches("^[?]+$")) return 1;

        // Case 2: Mix of ?s and actual characters
        if (barcode.contains("?")) return someUnknowns(barcode);

        // Case 3: No ?s, all actual characters
        return noUnknowns(barcode);
    }

    // Recursive function to replace a ? with any of the 6 options, then see if that barcode gives us a smaller minChar length

    // The key to this puzzle is: since recursion takes a super duper long time, do your best to remove how often it needs to recurse.
    // My tricks were:
    //
    // (1) Trim End ?s
    //      Trim away all the end ?s - if the last non-? character in the string is at position 6, the worst case scenario
    //      is that the string is 7 characters long and that 7-character sequence just repeats
    //
    // (2) Ignore New Characters
    //      Only replace ?s with characters that are already in the string. You will never make a better length by adding
    //      a brand-new character into the mix; we're trying to take advantage of repeating sequences!

    public static int someUnknowns(String barcode) {

        // base case first
        if (barcode.length() <= 1) return 1;
        if (barcode.contains("?") == false) return noUnknowns(barcode);

        // recursive case
        int smallestLength = barcode.length();
        for (int i = 0; i < barcode.length() - 1; i++) {

            if (barcode.charAt(i) == '?') {

                if (barcode.contains("r"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'r' + barcode.substring(i + 1)));

                if (barcode.contains("o"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'o' + barcode.substring(i + 1)));

                if (barcode.contains("y"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'y' + barcode.substring(i + 1)));

                if (barcode.contains("g"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'g' + barcode.substring(i + 1)));

                if (barcode.contains("b"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'b' + barcode.substring(i + 1)));

                if (barcode.contains("v"))
                    smallestLength = Math.min(smallestLength, someUnknowns(barcode.substring(0, i) + 'v' + barcode.substring(i + 1)));
            }
        }

        return smallestLength;
    }

    public static int noUnknowns(String barcode) {

        // Get the first little substring of this barcode, and make it i characters long
        // Then, check if that substring repeats over and over until the end
        // (If the string ends in like, only part of the repeated substring, check for that too)

        for (int i = 1; i <= barcode.length(); i++) {

            String subStr = barcode.substring(0, i);
            int division = barcode.length() / i;

            if (barcode.length() % i == 0) {
                if (barcode.matches("^(" + subStr + ")+$"))
                    return i;

            } else {

                String barcodeWithEndTrimmedOff = barcode.substring(0, i * division);
                String barcodeEnd = barcode.substring(i * division);

                if (barcodeWithEndTrimmedOff.matches("^(" + subStr + ")+$")
                        && subStr.startsWith(barcodeEnd))
                    return i;
            }
        }

        return barcode.length();
    }
}
