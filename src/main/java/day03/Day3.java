package day03;

import models.Day;
import util.FileHelper;

public class Day3 extends Day {

    private final char[][] INPUT;

    public Day3(boolean practice) {
        super(3, 141, -1, practice);
        INPUT = FileHelper.readIntoArray_Char_2D(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    // A useful constructor for all the freaking test cases they gave me, which all use their own input file!
    public Day3(int numLines, String inputFileName, boolean practice) {
        super(numLines, inputFileName, practice);
        INPUT = FileHelper.readIntoArray_Char_2D(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {

        int count = 0;

        // Traverse the array and count squares! ... somehow!
        // I think my plan is to check if current is the top-left square at all

        // sideLength starts at 2 here because the smallest square we can have is:
        // . # #
        // . # #
        // . . .

        for (int sideLength = 2; sideLength <= INPUT_NUM_LINES; sideLength++) {
            for (int r = 0; r + sideLength - 1 < INPUT_NUM_LINES; r++) {
                for (int c = 0; c + sideLength - 1 < INPUT_NUM_LINES; c++) {
                    if (foundASquare_GridLocked(r, c, sideLength, INPUT)) count++;
                }
            }
        }

        return count;
    }

    public int part2() {

        int count = 0;

        // distanceToNextTree starts at 1 here because the smallest rotate-ABLE (but not actually rotated!) square we can have is:
        // . # #
        // . # #
        // . . .
        //
        // The smallest actually rotated square we can have is distanceToNextTree = 2:
        // . # .
        // . # #
        // . . #
        // and this requires 2 steps to get from the first square (top-left) to the next one (top-right)
        // (One step to the right, one step down)

        for (int distanceToNextTree = 1; distanceToNextTree <= INPUT_NUM_LINES * 2; distanceToNextTree++) {

            // The r and c checks here are not as strict as part1().
            // Because the square's top-left tree could be almost at the very right of the map,
            // and there could still be a valid huge-ass square that's just rotated to hell

            for (int r = 0; r < INPUT_NUM_LINES - 1; r++) {
                for (int c = 0; c < INPUT_NUM_LINES - 1; c++) {
                    count += foundSquares_Rotatable(r, c, distanceToNextTree, INPUT);
                }
            }
        }

        return count;
    }

    public boolean foundASquare_GridLocked(int r, int c, int sideLength, char[][] arr) {

        int s = sideLength - 1; // The spot at [r][c] counts as the "1" we subtract here

        if (r + s >= arr.length)
            return false;

        if (c + s >= arr.length)
            return false;

        if (arr[r][c] == '#'
                && arr[r][c + s] == '#'
                && arr[r + s][c] == '#'
                && arr[r + s][c + s] == '#')
            return true;

        return false;
    }

    public int foundSquares_Rotatable(int r, int c, int distanceToNextTree, char[][] arr) {

        if (arr[r][c] != '#') return 0;

        int count = 0;

        // distanceToNextTree is similar to sideLength, except
        // distanceToNextTree is how many movements we take to actually get to the next corner

        // ex. Here, distanceToNextTree = 4
        // . # . . .
        // . . . . #
        // . . . . .
        // # . . . .
        // . . . # .

        for (int i = 0; i < distanceToNextTree; i++) {

            // No need to check if the [r] coordinate goes below 0
            // because we assume [r][c] is the top-left of the square and only rotate a quarter-turn clockwise from there
            // (in other words, r only increases)

            if (r + distanceToNextTree >= arr.length) continue;
            if (c + distanceToNextTree - i >= arr.length) continue;
            if (c - i < 0) continue;

            // This is not dark magic below; only math
            // I got these indexes from doing a system of equations on a sticky note:

            // Defining the 4 corners r1,c1; r2,c2; r3,c3; r4,c4
            // I put r1,c1 in terms of r,c
            // I put r2,c2 in terms of r1,c1
            // I put r3,c3 in terms of r2,c2
            // and put r4,c4 in terms of r3,c3

            // Then substituted until I got each of them in terms of r,c. EZPZ

            if (arr[r + i][c + distanceToNextTree - i] == '#'
                    && arr[r + distanceToNextTree - i][c - i] == '#'
                    && arr[r + distanceToNextTree][c + distanceToNextTree - 2*i] == '#')
                count++;
        }

        return count;
    }
}
