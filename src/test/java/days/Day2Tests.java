package days;

import day02.Day2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day2Tests {

    public static final boolean USING_PRACTICE_INPUT = true;
    public static final boolean USING_PUZZLE_INPUT = false;

    @Test
    public void Day2_Part1_Example1() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart("obbvb");

        assertEquals(16, actual);
    }

    @Test
    public void Day2_Part1_Example2() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart("roygbv");

        assertEquals(11, actual);
    }

    @Test
    public void Day2_Part1_Example3() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart("vbgyor");

        assertEquals(30, actual);
    }

    @Test
    public void Day2_Part1_Example4() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart("vvvvvv");

        assertEquals(35, actual);
    }

    @Test
    public void Day2_Part1_Puzzle() {
        int actual = new Day2(USING_PUZZLE_INPUT)
                .part1();

        assertEquals(3681, actual);
    }

    @Test
    public void Day2_Part2_Practice() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .part2();

        assertEquals(193050, actual);
    }

    @Test
    public void Day2_Part2_Puzzle() {
        int actual = new Day2(USING_PUZZLE_INPUT)
                .part2();

        assertEquals(302342992, actual);
    }
}