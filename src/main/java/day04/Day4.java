package day04;

import models.Day;
import util.FileHelper;

import java.util.Arrays;

public class Day4 extends Day {

    private final String[] PART_1_INPUT;
    private final String PART_2_INPUT;

    public Day4(boolean practice) {
        super(4, 3985, 6, practice);
        PART_1_INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
        PART_2_INPUT = FileHelper.readIntoString(INPUT_FILE_NAME);
    }

    // Constructor for tests
    public Day4(int givenNumLines, String givenFileName) {
        super(givenNumLines, givenFileName);
        PART_1_INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
        PART_2_INPUT = FileHelper.readIntoString(INPUT_FILE_NAME);
    }

    public int part1() {
        return Arrays.stream(PART_1_INPUT).map(Day4::trimEndQuestionMarks).mapToInt(Day4::evaluateBarcode).sum();
    }

    public int part2() {
        return someUnknowns_NoRecursion(PART_2_INPUT);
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

    // The key to this puzzle is: since recursion takes a super duper long time, do your best to remove how deeply it needs to recurse.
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

    public static int someUnknowns_NoRecursion(String barcode) {

        barcode = trimEndQuestionMarks(barcode);

        for (int i = 1; i < barcode.length(); i++) {

            String topStr = barcode.substring(0, i);
            String bottomStr = barcode; // i don't want to besmirch the barcode and have it carry over into the next for-iteration

            int bottomIndex = 0;
            for (; bottomIndex < barcode.length(); bottomIndex++) {

                // Stack the topStr on top of the bottomStr, and let gravity take its course.
                // If one char is a ? and one is a non-?, the non-? squashes the ? and updates topStr and bottomStr both
                // If topStr lands on top of bottomStr and there's literally no character there, that's fine. Don't update anything

                char topChar = topStr.charAt(bottomIndex % i);
                char bottomChar = bottomStr.charAt(bottomIndex);

                if (topChar != '?' && bottomChar == '?')
                    bottomStr = replaceAtIndex(bottomStr, bottomIndex, topChar);

                if (topChar == '?' && bottomChar != '?')
                    topStr = replaceAtIndex(topStr, bottomIndex % i, bottomChar);

                // Break conditions:
                // Top and bottom char are non-? and don't agree

                if (topChar != '?' && bottomChar != '?' && topChar != bottomChar) {
                    break; // Just increment i, this length of i won't fucking work
                }
            }

            // (At this point, bottomIndex is how far we got in the string)

            // Win cons:
            // TopStr gets to the end of bottomStr. As in, bottomIndex is bigger than barcode.length. Return i in that case

            if (bottomIndex >= barcode.length()) return i;
        }

        return barcode.length();
    }

    public static String replaceAtIndex(String strToUpdate, int index, char toInsert) {
        return strToUpdate.substring(0, index) + toInsert + strToUpdate.substring(index + 1);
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
