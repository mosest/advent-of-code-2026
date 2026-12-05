package days;

import day03.Day3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class Day3Tests {

    public static final boolean USING_PRACTICE_INPUT = true;
    public static final boolean USING_PUZZLE_INPUT = false;

    @Test
    public void Day3_Part1_Practice01() {
        int actual = new Day3(5, "day03-part1-practice01-squares1.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part1_Practice02() {
        int actual = new Day3(5, "day03-part1-practice02-squares1.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part1_Practice03() {
        int actual = new Day3(5, "day03-part1-practice03-squares1.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part1_Practice04() {
        int actual = new Day3(5, "day03-part1-practice04-squares1.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part1_Practice05() {
        int actual = new Day3(4, "day03-part1-practice05-squares2.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(2, actual);
    }

    @Test
    public void Day3_Part1_Practice06() {
        int actual = new Day3(5, "day03-part1-practice06-squares2.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(2, actual);
    }

    @Test
    public void Day3_Part1_Practice07() {
        int actual = new Day3(7, "day03-part1-practice07-squares2.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(2, actual);
    }

    @Test
    public void Day3_Part1_Practice08() {
        int actual = new Day3(5, "day03-part1-practice08-squares2.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(2, actual);
    }

    @Test
    public void Day3_Part1_Practice09() {
        int actual = new Day3(5, "day03-part1-practice09-squares5.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(5, actual);
    }

    @Test
    public void Day3_Part1_Practice10() {
        int actual = new Day3(5, "day03-part1-practice10-squares30.txt", USING_PRACTICE_INPUT)
                .part1();

        assertEquals(30, actual);
    }

    @Test
    public void Day3_Part1_Puzzle() {
        int actual = new Day3(USING_PUZZLE_INPUT)
                .part1();

        assertEquals(355, actual);
    }

    @Test
    public void Day3_Part2_Practice01() {
        int actual = new Day3(5, "day03-part2-practice01-squares1.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part2_Practice02() {
        int actual = new Day3(5, "day03-part2-practice02-squares1.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part2_Practice03() {
        int actual = new Day3(5, "day03-part2-practice03-squares1.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part2_Practice04() {
        int actual = new Day3(7, "day03-part2-practice04-squares1.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part2_Practice05() {
        int actual = new Day3(7, "day03-part2-practice05-squares6.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(6, actual);
    }

    @Test
    public void Day3_Part2_Practice06() {
        int actual = new Day3(7, "day03-part2-practice06-squares6.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(6, actual);
    }

    @Test
    public void Day3_Part2_Practice07() {
        int actual = new Day3(5, "day03-part2-practice07-squares5.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(5, actual);
    }

    @Test
    public void Day3_Part2_Practice08() {
        int actual = new Day3(7, "day03-part2-practice08-squares196.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(196, actual);
    }

    @Test
    public void Day3_Part2_Practice09() {
        int actual = new Day3(8, "day03-part2-practice09-squares1.txt", USING_PRACTICE_INPUT)
                .part2();

        assertEquals(1, actual);
    }

    @Test
    public void Day3_Part2_Puzzle() {
        int actual = new Day3(USING_PUZZLE_INPUT)
                .part2();

        assertNotEquals(1899, actual, "Too high!");
        assertNotEquals(1551, actual, "Too low!");
        assertEquals(1573, actual);
    }
}