package days;

import day02.Day2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class Day2Tests {

    public static final boolean USING_PRACTICE_INPUT = true;
    public static final boolean USING_PUZZLE_INPUT = false;

    @Test
    public void Day2_Part1_Example1() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart1("obbvb");

        assertEquals(16, actual);
    }

    @Test
    public void Day2_Part1_Example2() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart1("roygbv");

        assertEquals(11, actual);
    }

    @Test
    public void Day2_Part1_Example3() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart1("vbgyor");

        assertEquals(30, actual);
    }

    @Test
    public void Day2_Part1_Example4() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart1("vvvvvv");

        assertEquals(35, actual);
    }

    @Test
    public void Day2_Part1_Puzzle() {
        int actual = new Day2(USING_PUZZLE_INPUT)
                .part1();

        assertEquals(3681, actual);
    }

    @Test
    public void Day2_Part2_Example1() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart2("rybryb");

        assertEquals(32, actual);
    }

    @Test
    public void Day2_Part2_Example2() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart2("vrvbvg");

        assertEquals(33, actual);
    }

    @Test
    public void Day2_Part2_Example3() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart2("groovyyoyo");

        assertEquals(55, actual);
    }

    @Test
    public void Day2_Part2_Example4() {
        int actual = new Day2(USING_PRACTICE_INPUT)
                .heart2("roygbvroygbvroygbv");

        assertEquals(103, actual);
    }

    @Test
    public void Day2_Part2_Puzzle() {
        int actual = new Day2(USING_PUZZLE_INPUT)
                .part2();

        assertNotEquals(302342992, actual, "Too high!");
        assertEquals(5935, actual);
    }
}