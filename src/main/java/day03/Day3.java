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

        for (int r = 0; r < INPUT_NUM_LINES - 1; r++) {
            for (int c = 0; c < INPUT_NUM_LINES - 1; c++) {
                for (int i = 1; r + i < INPUT_NUM_LINES || c + i < INPUT_NUM_LINES; i++) {
                    if (foundASquare_GridLocked(r, c, i, INPUT)) count++;
                }
            }
        }

        return count;
    }

    public int part2() {

        int count = 0;

        for (int r = 0; r < INPUT_NUM_LINES - 1; r++) {
            for (int c = 0; c < INPUT_NUM_LINES - 1; c++) {
                for (int i = 1; r + i < INPUT_NUM_LINES || c + i < INPUT_NUM_LINES; i++) {
                    if (foundASquare_Rotatable(r, c, i, INPUT)) count++;
                }
            }
        }

        return count;
    }

    // SideLength here has to be at least 1 and no more than arr.length (arr's dimensions are always equal, luckily)
    public boolean foundASquare_GridLocked(int r, int c, int sideLength, char[][] arr) {

        if (r + sideLength >= arr.length)
            return false;

        if (c + sideLength >= arr.length)
            return false;

        if (arr[r][c] == '#'
                && arr[r][c+sideLength] == '#'
                && arr[r+sideLength][c] == '#'
                && arr[r+sideLength][c+sideLength] == '#')
            return true;

        return false;
    }

    public boolean foundASquare_Rotatable(int r, int c, int sideLength, char[][] arr) {

        if (r + sideLength >= arr.length)
            return false;

        if (c + sideLength >= arr.length)
            return false;

        if (arr[r][c] == '#'
                && arr[r][c+sideLength] == '#'
                && arr[r+sideLength][c] == '#'
                && arr[r+sideLength][c+sideLength] == '#')
            return true;

        // Well now we need ANOTHER loop!
        // To measure degree of rotation!
        // fufk. well how do we measure rotation. if our current position is c,r we need to check:
        // hmm i might just rotate the map instead of rotating the squares in the map.
        // anyway goodnight until later on



        return false;
    }
}
