package days;

import day04.Day4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class Day4Tests {

    public static final boolean USING_PRACTICE_INPUT = true;
    public static final boolean USING_PUZZLE_INPUT = false;

    @Test
    public void Day4_Part1_Example_RGB() {
        int actual = Day4.evaluateBarcode("rgbrgbrg");
        assertEquals(3, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_RGB() {
        int actual = Day4.evaluateBarcode("r?brgbrg");
        assertEquals(3, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_RV() {
        int actual = Day4.evaluateBarcode("?rv");
        assertEquals(2, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_OVY() {
        int actual = Day4.evaluateBarcode("o??v???y?");
        assertEquals(5, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_BGV() {
        int actual = Day4.evaluateBarcode("??bg?v????");
        assertEquals(4, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_OnlyB() {
        int actual = Day4.evaluateBarcode("??b");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_BRB() {
        int actual = Day4.evaluateBarcode("??b?brb??");
        assertEquals(2, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_OnlyB_2() {
        int actual = Day4.evaluateBarcode("??bb?b????");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part1_Example_Mix_OnlyB_3() {
        int actual = Day4.evaluateBarcode("??b?b??");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part1_Example_AllQuestionMarks() {
        int actual = Day4.evaluateBarcode("??????");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part1_Practice() {
        int actual = new Day4(6, "day04-part1-practice.txt")
                .part1();

        assertEquals(16, actual);
    }

    @Test
    public void Day4_Part1_Puzzle() {
        int actual = new Day4(USING_PUZZLE_INPUT)
                .part1();

        assertNotEquals(6680, actual, "Too low!");
        assertEquals(7835, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_RGB() {
        int actual = Day4.someUnknowns_NoRecursion("r?brgbrg");
        assertEquals(3, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_RV() {
        int actual = Day4.someUnknowns_NoRecursion("?rv");
        assertEquals(2, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_OVY() {
        int actual = Day4.someUnknowns_NoRecursion("o??v???y?");
        assertEquals(5, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_BGV() {
        int actual = Day4.someUnknowns_NoRecursion("??bg?v????");
        assertEquals(4, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_OnlyB() {
        int actual = Day4.someUnknowns_NoRecursion("??b");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_BRB() {
        int actual = Day4.someUnknowns_NoRecursion("??b?brb??");
        assertEquals(2, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_OnlyB_2() {
        int actual = Day4.someUnknowns_NoRecursion("??bb?b????");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part2_Example_Mix_OnlyB_3() {
        int actual = Day4.someUnknowns_NoRecursion("??b?b??");
        assertEquals(1, actual);
    }

    @Test
    public void Day4_Part2_Practice() {
        int actual = new Day4(14, "day04-part2-practice.txt")
                .part2();

        assertEquals(16, actual);
    }

    @Test
    public void Day4_Part2_Puzzle() {
        int actual = new Day4(USING_PUZZLE_INPUT)
                .part2();

        assertNotEquals(7835, actual, "Too high!");
        assertEquals(-1, actual);
    }
}