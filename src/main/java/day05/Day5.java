package day05;

import models.Day;
import util.FileHelper;

public class Day5 extends Day {

    private final String[] INPUT;

    public Day5(boolean practice) {
        super(5, 4099, 10, practice);
        INPUT = FileHelper.readIntoArray_String(INPUT_FILE_NAME, INPUT_NUM_LINES);
    }

    public int part1() {

        return 1;
    }

    public int part2() {

        return 13;
    }
}
